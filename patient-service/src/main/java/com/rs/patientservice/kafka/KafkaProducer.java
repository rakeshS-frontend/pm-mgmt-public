package com.rs.patientservice.kafka;

import com.rs.patientservice.exception.PatientEventSendException;
import com.rs.patientservice.modal.Patient;
import lombok.AllArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import patient.events.Patient_Event;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

@Component
@AllArgsConstructor
public class KafkaProducer {
    private KafkaTemplate<String,byte[]> kafkaTemplate;

    public void sendPatientEvents(Patient patient){

        Patient_Event patientEvent = Patient_Event.newBuilder()
                .setPatientId(patient.getId().toString())
                .setName(patient.getName())
                .setEmail(patient.getEmail())
                .setEventType("PATIENT_CREATED")
                .build();

        try {

            kafkaTemplate.send("patient", patientEvent.toByteArray());

        } catch (Exception e) {
            throw new PatientEventSendException(e.getMessage());
        }

    }

}
