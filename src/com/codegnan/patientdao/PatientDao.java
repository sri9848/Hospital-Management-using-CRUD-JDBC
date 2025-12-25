package com.codegnan.patientdao;

import java.util.List;

import com.codegnan.Exceptions.PatientNotFoundExceptions;
import com.codegnan.patient.Patient;

public interface PatientDao {

    public void save(Patient patient);  
    // This method is used to save/add a new patient into the system

    public List<Patient> findAll();    
    // This method returns a list of all patients stored in the hospital

    public Patient findById(int id) throws PatientNotFoundExceptions;    
    // This method finds a specific patient by ID
    // If patient not found, it throws PatientNotFoundExceptions

    public Patient update(Patient patient) throws PatientNotFoundExceptions;    
    // This method is used to update existing patient details
    // If patient id does not exist, it throws PatientNotFoundExceptions

    public void deleteById(int id) throws PatientNotFoundExceptions;    
    // This method deletes a patient using id
    // If id not found, exception will be thrown
}
