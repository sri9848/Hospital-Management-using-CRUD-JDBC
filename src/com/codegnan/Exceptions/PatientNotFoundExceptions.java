 package com.codegnan.Exceptions;

public class PatientNotFoundExceptions extends Exception { 
    // Creating a custom exception class by extending Exception class

    public PatientNotFoundExceptions(String msg) {
        super(msg); // Pass message to parent Exception class to display
    }
}
