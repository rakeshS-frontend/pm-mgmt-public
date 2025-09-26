package com.rs.patientservice.controller;


import com.rs.patientservice.dto.PatientRequestDTO;
import com.rs.patientservice.dto.PatientResponseDTO;
import com.rs.patientservice.service.PatientService;
import com.rs.patientservice.validation.PatientCreateGroup;
import com.rs.patientservice.validation.PatientUpdateGroup;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1")
public class PatientController {
    private PatientService patientService;

    @GetMapping
    public ResponseEntity<List<PatientResponseDTO>> showAllPatients() {
        try {
            List<PatientResponseDTO> patientRecords = patientService.fetchAllPatientRecords();
            return ResponseEntity.ok(patientRecords);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable("id") String patientId) {
        try {
            patientService.deletePatientRecord(patientId);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientResponseDTO> updatePatient(@Validated(PatientUpdateGroup.class) @PathVariable("id") String id, @RequestBody PatientRequestDTO patientRequestDTO) {
        PatientResponseDTO patientResponseDTO = patientService.updatePatientRecord(id, patientRequestDTO);
        return ResponseEntity.accepted().body(patientResponseDTO);

    }

    @PostMapping
    public ResponseEntity<PatientResponseDTO> addPatient(@Validated(PatientCreateGroup.class) @RequestBody PatientRequestDTO patientRequestDTO) {
        PatientResponseDTO patientResponseDTO = patientService.addPatientRecord(patientRequestDTO);
        return ResponseEntity.ok(patientResponseDTO);
    }


}

