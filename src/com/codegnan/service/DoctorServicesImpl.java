package com.codegnan.service;

import java.util.List;
import com.codegnan.doctor.Doctor;
import com.codegnan.doctorException.DoctorNotFoundException;
import com.codegnan.doctordao.DoctorDao;
import com.codegnan.doctordao.DoctorDaoImpl;

public class DoctorServicesImpl implements DoctorServices {
	//Object creation of doctor 
    DoctorDao dao = new DoctorDaoImpl();

    @Override
    public void addDoctor(Doctor doctor) {//add the doctor
        dao.saves(doctor);
    }

    @Override
    public List<Doctor> getAllDoctor() {//get all data
        return dao.findAll();
    }

    @Override
    public Doctor getDoctorById(int id) throws DoctorNotFoundException {
        return dao.findByIds(id);//get doctor by using id
    }

    @Override
    public Doctor updateDoctor(Doctor doctor) throws DoctorNotFoundException {
        return dao.updates(doctor);//update the doctor 
    }

    @Override
    public void deleteDoctor(int id) throws DoctorNotFoundException {
        dao.deleteByIds(id);//delete the data of doctor
    }
}
