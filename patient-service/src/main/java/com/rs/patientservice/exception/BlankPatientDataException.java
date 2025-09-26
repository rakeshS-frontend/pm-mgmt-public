package com.rs.patientservice.exception;

public class BlankPatientDataException extends Throwable {
    public BlankPatientDataException(String message) {
        super("Can 't be blank");
    }
}
