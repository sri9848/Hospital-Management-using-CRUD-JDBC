package com.codegnan.service;

import java.util.List;

import com.codegnan.Exceptions.PatientNotFoundExceptions;
import com.codegnan.patient.Patient;

public interface PatientService {
	public void addPatient(Patient patient);//add the patient
	public List<Patient> getAllPatient();//get all data of the patient
	//get the data of patient by id
	public Patient getPatientById(int id)throws PatientNotFoundExceptions;
	//update the data of patient
	public Patient updatePatient(Patient patient)throws PatientNotFoundExceptions;
	public void deletePatient(int id)throws PatientNotFoundExceptions;//delete or remove the patient
}
