package com.rs.patientservice.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.rs.patientservice.validation.PatientCreateGroup;
import com.rs.patientservice.validation.PatientUpdateGroup;
import com.rs.patientservice.validation.ValidDateFormate;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PatientResponseDTO {
    private String name;
    private String address;
    @NotNull(groups = {PatientCreateGroup.class, PatientUpdateGroup.class})
    @JsonFormat(pattern = "dd-MM-yyyy",shape=JsonFormat.Shape.STRING)
    private String dateOfBirth;
    private String email;
    private String id;
}

