package com.rs.patientservice.modal;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.rs.patientservice.validation.PatientCreateGroup;
import com.rs.patientservice.validation.PatientUpdateGroup;
import com.rs.patientservice.validation.ValidDateFormate;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "patient")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @NotNull
    private String name;

    @NotNull
    private String address;

    @NotNull
    @ValidDateFormate(groups = {PatientCreateGroup.class, PatientUpdateGroup.class},message = "Unable to save dob")
    @PastOrPresent
    private LocalDate dateOfBirth;

    @PastOrPresent
    @NotNull
    @JsonIgnore
    @ValidDateFormate(groups = {PatientCreateGroup.class},message = "Unable to save register date")
    private LocalDate registeredDate;

    @Email(message = "Email is not valid. Choose other",groups = {PatientCreateGroup.class, PatientUpdateGroup.class})
    @Column(unique = true)
    private String email;
}


