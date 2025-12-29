package com.hospitalManagment.View;

import com.hospitalManagment.controller.HospitalController;


public class HospitalView {

    public static void main(String[] args) {

        HospitalController controller = new HospitalController();

        controller.addDoctor("Dr. Kumar", "Cardiology");
        controller.addPatient("Darling", 22);
        controller.addAppointment(1, 1, "2025-01-10");

        System.out.println("Hospital Data Inserted Successfully");
    }
}
