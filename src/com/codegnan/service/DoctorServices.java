package com.codegnan.service;

import java.util.List;
import com.codegnan.doctor.Doctor;
import com.codegnan.doctorException.DoctorNotFoundException;

public interface DoctorServices {
    void addDoctor(Doctor doctor);//add the doctor
    List<Doctor> getAllDoctor();//get all data of the doctor
    Doctor getDoctorById(int id) throws DoctorNotFoundException;//get the data by id if exist else it given exception
  //update the data of the doctor using id if exist else it given exception
    Doctor updateDoctor(Doctor doctor) throws DoctorNotFoundException;
    
    //delete the doctor using id if exist else it given exception
    void deleteDoctor(int id) throws DoctorNotFoundException;
}
