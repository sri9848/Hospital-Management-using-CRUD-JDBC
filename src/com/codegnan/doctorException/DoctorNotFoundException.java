package com.codegnan.doctorException;

public class DoctorNotFoundException extends Exception { 
    // Custom exception class for doctor not found cases.
    // It extends Exception -> so it becomes a checked exception.

    public DoctorNotFoundException(String msg) {
        super(msg); // passes the message to parent Exception class for displaying
    }
}
