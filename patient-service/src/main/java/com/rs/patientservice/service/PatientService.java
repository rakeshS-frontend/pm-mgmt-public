package com.rs.patientservice.service;

import billing.BillingResponse;
import com.rs.patientservice.dao.PatientRepository;
import com.rs.patientservice.dto.PatientRequestDTO;
import com.rs.patientservice.dto.PatientResponseDTO;
import com.rs.patientservice.exception.EmailAlreadyExistsException;
import com.rs.patientservice.exception.InValidDateFormateException;
import com.rs.patientservice.exception.PatietnNotFoundException;
import com.rs.patientservice.grpc.BillingServiceGrpcClient;
import com.rs.patientservice.kafka.KafkaProducer;
import com.rs.patientservice.mapper.ObjectMapper;
import com.rs.patientservice.modal.Patient;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.UUID;


@Service
@AllArgsConstructor
@Slf4j
public class PatientService {

    private PatientRepository patientRepository;
    private BillingServiceGrpcClient billingClient;
    private KafkaProducer kafkaProducer;

    public PatientResponseDTO addPatientRecord(PatientRequestDTO patientRequestDTO) {
        String email = patientRequestDTO.getEmail();
        if (patientRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException(email+" is already in use. Please choose unique email.");
        }
        Patient newPatient = ObjectMapper.toEntity(patientRequestDTO);
        Patient savedPatient = patientRepository.save(newPatient);
        BillingResponse response = billingClient.invokeBillingProcedure(savedPatient);
        kafkaProducer.sendPatientEvents(savedPatient);
        log.info("Billing GRPC service response {}.",response);
        return ObjectMapper.toResponse(savedPatient);
    }

    @Transactional(propagation = Propagation.REQUIRED)
    public PatientResponseDTO updatePatientRecord(String id,PatientRequestDTO patientRequestDTO) {

        UUID uuid = UUID.fromString(id);
        Patient oldValue = patientRepository.findById(uuid)
                .orElseThrow(() -> new PatietnNotFoundException("No Patient exists with id - " + id));
        String email = patientRequestDTO.getEmail();
        if (!oldValue.getEmail().equals(email) && patientRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException(email +" has already been taken. Choose another one");
        }
        oldValue.setEmail(email);
        oldValue.setName(patientRequestDTO.getName());
        oldValue.setAddress(patientRequestDTO.getAddress());
        try {
            oldValue.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth(), DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        }catch (DateTimeParseException e) {
            throw new InValidDateFormateException("Incorrect date format "+e.getMessage()+". Expected dd-MM-yyyy");
        }
        oldValue=patientRepository.save(oldValue);
        return ObjectMapper.toResponse(oldValue);
    }
    public void deletePatientRecord(String id) {
        UUID uuid = UUID.fromString(id);
        if (!patientRepository.existsById(uuid)) {
            throw new PatietnNotFoundException("No Record found for the " + id);
        }
        patientRepository.deleteById(uuid);

    }
    public List<PatientResponseDTO> fetchAllPatientRecords() {
        return patientRepository.findAll().stream()
                .map(ObjectMapper::toResponse)
                .toList();
    }
    public PatientResponseDTO fetchPatientRecord(String id) {
        UUID uuid = UUID.fromString(id);
        Patient patient = patientRepository.findById(uuid).orElseThrow(() -> new PatietnNotFoundException("No Record found for the " + id));
        return ObjectMapper.toResponse(patient);
    }

}
