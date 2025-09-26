package com.rs.patientservice.exception;

import java.text.ParseException;

public class InValidDateFormateException extends RuntimeException {
    public InValidDateFormateException(String e) {
        super(e);
    }
}
