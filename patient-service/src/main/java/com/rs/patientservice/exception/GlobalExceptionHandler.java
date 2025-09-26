package com.rs.patientservice.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {


    @ExceptionHandler(value = InValidDateFormateException.class)
    public ResponseEntity<String> handleError4(InValidDateFormateException invalidFormatException){
        return ResponseEntity.badRequest().body(invalidFormatException.getMessage());

    }

    @ExceptionHandler(value = EmailAlreadyExistsException.class)
    public ResponseEntity<Map<String, String>> hasErrors1(EmailAlreadyExistsException emailDataEx) {
        log.error("Email Error - {}",emailDataEx.getMessage());
        String message="Email";
        String defaultMessage = emailDataEx.getMessage();
        Map<String,String> errorMap = new HashMap<>();
        errorMap.put(message,defaultMessage);
        return ResponseEntity.badRequest().body(errorMap);
    }

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> hasErrors2(MethodArgumentNotValidException blankDataEx){
        Map<String,String> errorMap = new HashMap<>();
        List<FieldError> fieldErrors = blankDataEx.getBindingResult().getFieldErrors();
        for (FieldError error : fieldErrors){
            errorMap.put(error.getField(),error.getDefaultMessage());
        }
        return ResponseEntity.badRequest().body(errorMap);
    }
    @ExceptionHandler(value = PatietnNotFoundException.class)
    public ResponseEntity<String> hasErrors3(PatietnNotFoundException pnfe){
        log.error("Patient - {}",pnfe.getMessage());
        return ResponseEntity.badRequest().body(pnfe.getLocalizedMessage());
    }

}
