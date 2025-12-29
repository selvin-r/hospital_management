package com.hospitalManagment.controller;


import com.hospitalManagment.DB.AppointmentDAO;
import com.hospitalManagment.DB.DoctorDAO;
import com.hospitalManagment.DB.PatientDAO;
import com.hospitalManagment.Model.Appointment;
import com.hospitalManagment.Model.Doctor;
import com.hospitalManagment.Operations.Patient;

public class HospitalController {

    DoctorDAO doctorDAO = new DoctorDAO();
    PatientDAO patientDAO = new PatientDAO();
    AppointmentDAO appointmentDAO = new AppointmentDAO();

    public void addDoctor(String name, String spec) {
        doctorDAO.addDoctor(new Doctor(0, name, spec));
    }

    public void addPatient(String name, int age) {
        patientDAO.addPatient(new Patient(0, name, age));
    }

    public void addAppointment(int docId, int patId, String date) {
        appointmentDAO.addAppointment(new Appointment(0, docId, patId, date));
    }
}
