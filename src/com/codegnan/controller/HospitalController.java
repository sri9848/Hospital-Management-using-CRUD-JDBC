package com.codegnan.controller;

import java.util.List;
import java.util.Scanner;

import com.codegnan.doctor.Doctor;
import com.codegnan.patient.Patient;
import com.codegnan.service.DoctorServices;
import com.codegnan.service.DoctorServicesImpl;
import com.codegnan.service.PatientService;
import com.codegnan.service.PatientServicesImpl;
import com.codegnan.doctorException.DoctorNotFoundException;
import com.codegnan.Exceptions.PatientNotFoundExceptions;

public class HospitalController {

    public static void main(String[] args) {

        DoctorServices doctorService = new DoctorServicesImpl();
        PatientService patientService = new PatientServicesImpl();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Doctor");
            System.out.println("2. View All Doctors");
            System.out.println("3. Get Doctor By ID");
            System.out.println("4. Update Doctor");
            System.out.println("5. Delete Doctor");

            System.out.println("6. Add Patient");
            System.out.println("7. View All Patients");
            System.out.println("8. Get Patient By ID");
            System.out.println("9. Update Patient");
            System.out.println("10. Delete Patient");

            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            try {

                switch (choice) {

                // ================= DOCTOR =================

                case 1:
                    System.out.print("Enter Doctor ID: ");
                    int did = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Doctor Name: ");
                    String dname = sc.nextLine();
                    System.out.print("Enter Specialist: ");
                    String spec = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    long dphone = sc.nextLong();

                    doctorService.addDoctor(
                        new Doctor(did, dname, spec, dphone)
                    );
                    System.out.println("Doctor added successfully");
                    break;

                case 2:
                    List<Doctor> doctors = doctorService.getAllDoctor();
                    System.out.println("---- Doctor List ----");
                    for (Doctor d : doctors) {
                        System.out.println(d);
                    }
                    break;

                case 3:
                    System.out.print("Enter Doctor ID: ");
                    int did1 = sc.nextInt();
                    Doctor d = doctorService.getDoctorById(did1);
                    System.out.println(d);
                    break;

                case 4:
                    System.out.print("Enter Doctor ID to Update: ");
                    int did2 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String ndname = sc.nextLine();
                    System.out.print("Enter New Specialist: ");
                    String nspec = sc.nextLine();
                    System.out.print("Enter New Phone: ");
                    long ndphone = sc.nextLong();

                    doctorService.updateDoctor(
                        new Doctor(did2, ndname, nspec, ndphone)
                    );
                    System.out.println("Doctor updated successfully");
                    break;

                case 5:
                    System.out.print("Enter Doctor ID to Delete: ");
                    int did3 = sc.nextInt();
                    doctorService.deleteDoctor(did3);
                    System.out.println("Doctor deleted successfully");
                    break;

                // ================= PATIENT =================

                case 6:
                    System.out.print("Enter Patient ID: ");
                    int pid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Patient Name: ");
                    String pname = sc.nextLine();
                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    long pphone = sc.nextLong();

                    patientService.addPatient(
                        new Patient(pid, pname, disease, pphone)
                    );
                    System.out.println("Patient added successfully");
                    break;

                case 7:
                    List<Patient> patients = patientService.getAllPatient();
                    System.out.println("---- Patient List ----");
                    for (Patient p : patients) {
                        System.out.println(p);
                    }
                    break;

                case 8:
                    System.out.print("Enter Patient ID: ");
                    int pid1 = sc.nextInt();
                    Patient p = patientService.getPatientById(pid1);
                    System.out.println(p);
                    break;

                case 9:
                    System.out.print("Enter Patient ID to Update: ");
                    int pid2 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String npname = sc.nextLine();
                    System.out.print("Enter New Disease: ");
                    String ndisease = sc.nextLine();
                    System.out.print("Enter New Phone: ");
                    long npphone = sc.nextLong();

                    patientService.updatePatient(
                        new Patient(pid2, npname, ndisease, npphone)
                    );
                    System.out.println("Patient updated successfully");
                    break;

                case 10:
                    System.out.print("Enter Patient ID to Delete: ");
                    int pid3 = sc.nextInt();
                    patientService.deletePatient(pid3);
                    System.out.println("Patient deleted successfully");
                    break;

                case 0:
                    System.out.println("Thank you...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
                }

            } catch (DoctorNotFoundException | PatientNotFoundExceptions e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
