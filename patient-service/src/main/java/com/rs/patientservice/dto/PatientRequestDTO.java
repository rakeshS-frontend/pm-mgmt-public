package com.rs.patientservice.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.rs.patientservice.validation.PatientCreateGroup;
import com.rs.patientservice.validation.PatientUpdateGroup;
import com.rs.patientservice.validation.ValidDateFormate;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PatientRequestDTO {

    @NotBlank(message = "Name is required", groups = {PatientCreateGroup.class, PatientUpdateGroup.class})
    private String name;

    @NotBlank(message = "Address is required", groups = {PatientCreateGroup.class, PatientUpdateGroup.class})
    private String address;

    @NotNull(message = "Date of Birth is required", groups = {PatientCreateGroup.class, PatientUpdateGroup.class})
    @ValidDateFormate(message = "Incorrect DOB. Expected dd-MM-yyyy", groups = {PatientCreateGroup.class, PatientUpdateGroup.class})
    private String dateOfBirth;

    @NotNull(message = "Register Date is required", groups = {PatientCreateGroup.class})
    @ValidDateFormate(message = "Incorrect Register Date. Expected dd-MM-yyyy", groups = {PatientCreateGroup.class})
    private String registeredDate;

    @NotBlank(message = "Unique Valid Email is required")
    @NotNull(message = "Unique Valid Email is required")
    @Email(message = "Valid Email is required",groups = {PatientCreateGroup.class, PatientUpdateGroup.class})
    private String email;
}

