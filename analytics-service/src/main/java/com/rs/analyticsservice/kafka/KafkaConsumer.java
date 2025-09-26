package com.rs.analyticsservice.kafka;

import com.google.protobuf.InvalidProtocolBufferException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import patient.events.Patient_Event;


@Component
public class KafkaConsumer {


    private static final Logger log = LoggerFactory.getLogger(KafkaConsumer.class);

    @KafkaListener(topics = "patient",groupId = "analytics-service")
    public void consumePatientEvent(byte[] patient){
        try {
            Patient_Event patientEvent = Patient_Event.parseFrom(patient);
            log.info("Analytics purpose created Patient has been received. Details are --{}",patientEvent.toString());
        } catch (InvalidProtocolBufferException e) {
            throw new RuntimeException(e);
        }


    }



}
