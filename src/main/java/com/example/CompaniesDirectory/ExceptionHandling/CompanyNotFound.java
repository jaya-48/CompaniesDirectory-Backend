package com.example.CompaniesDirectory.ExceptionHandling;

public class CompanyNotFound extends RuntimeException {
    public CompanyNotFound(String message) {
        super(message);
    }
}
