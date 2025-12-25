package com.codegnan.doctordao;

import java.util.List; // list collection for storing doctor objects

import com.codegnan.doctor.Doctor; // Doctor class import
import com.codegnan.doctorException.DoctorNotFoundException; // custom exception import

public interface DoctorDao { // interface to define CRUD operations

    public void saves(Doctor doctor); 
    // Add a new doctor into the system

    public List<Doctor> findAll(); 
    // Return all doctors stored

    public Doctor findByIds(int id) throws DoctorNotFoundException;
    // Search doctor using ID | if not found, throw exception

    public Doctor updates(Doctor doctor) throws DoctorNotFoundException;
    // Update doctor details | if ID not found throw exception

    public void deleteByIds(int id) throws DoctorNotFoundException;
    // Delete doctor by ID | if ID not available throw exception
}
