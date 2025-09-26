package com.rs.patientservice.validation;

import com.rs.patientservice.exception.InValidDateFormateException;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class ValidDateFormateProcessor implements ConstraintValidator<ValidDateFormate,String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value== null || value.trim().isEmpty()) {
            return true;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy");
        simpleDateFormat.setLenient(false);

        try {
            simpleDateFormat.parse(value);
            return true;
        } catch (ParseException e) {
            throw new InValidDateFormateException(e.getMessage());

        }
    }
}
