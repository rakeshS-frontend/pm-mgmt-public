package com.rs.patientservice.mapper;

import com.rs.patientservice.dto.PatientRequestDTO;
import com.rs.patientservice.dto.PatientResponseDTO;
import com.rs.patientservice.exception.InValidDateFormateException;
import com.rs.patientservice.modal.Patient;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.zip.DataFormatException;

public class ObjectMapper {

   public static Patient toEntity(PatientRequestDTO patientRequestDTO){


       LocalDate dateOfBirth;
       LocalDate registeredDate;
       try {
           dateOfBirth = LocalDate.parse(patientRequestDTO.getDateOfBirth(), DateTimeFormatter.ofPattern("dd-MM-yyyy"));
           registeredDate = LocalDate.parse(patientRequestDTO.getRegisteredDate(), DateTimeFormatter.ofPattern("dd-MM-yyyy"));
           if (dateOfBirth.isAfter(registeredDate) || registeredDate.isBefore(dateOfBirth)) {
               throw new InValidDateFormateException("Admit Date must be after the DOB");
           }
       } catch (DateTimeParseException e) {
           throw new InValidDateFormateException("Incorrect date format "+e.getMessage()+". Expected dd-MM-yyyy");
       }
       return Patient.builder()
               .name(patientRequestDTO.getName())
               .address(patientRequestDTO.getAddress())
               .dateOfBirth(dateOfBirth)
               .registeredDate(registeredDate)
               .email(patientRequestDTO.getEmail())
               .build();
    }

   public static PatientResponseDTO toResponse(Patient patient){
        return PatientResponseDTO.builder()
                .name(patient.getName())
                .address(patient.getAddress())
                .email(patient.getEmail())
                .dateOfBirth(patient.getDateOfBirth().toString())
                .id(patient.getId().toString())
                .build();
   }
}
