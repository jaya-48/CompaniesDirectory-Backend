package com.example.CompaniesDirectory.Controller;

import com.example.CompaniesDirectory.ExceptionHandling.CompanyNotFound;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CompanyControllerAdvice {
    @ExceptionHandler(CompanyNotFound.class)
    public ResponseEntity<String> handleException(CompanyNotFound cnf){
        return new ResponseEntity<>(cnf.getMessage(), HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception e){
        return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }

}
