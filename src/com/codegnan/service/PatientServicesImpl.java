package com.codegnan.service;

import java.util.List;

import com.codegnan.Exceptions.PatientNotFoundExceptions;
import com.codegnan.patient.Patient;
import com.codegnan.patientdao.PatientDao;
import com.codegnan.patientdao.PatientDaoImpl;

public class PatientServicesImpl implements PatientService{
	PatientDao dao=new PatientDaoImpl();
	@Override
	public void addPatient(Patient patient) {
		dao.save(patient);//add patients
	}

	@Override
	public List<Patient> getAllPatient() {
		return dao.findAll();//get all patient records
	}

	@Override
	public Patient getPatientById(int id) throws PatientNotFoundExceptions {
		return dao.findById(id);//get patient data using his id
	}

	@Override
	public Patient updatePatient(Patient patient) throws PatientNotFoundExceptions {
		return dao.update(patient);//update patient
	}

	@Override
	public void deletePatient(int id) throws PatientNotFoundExceptions {
		dao.deleteById(id);//delete the patient
	}

}
