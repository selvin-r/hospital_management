package com.hospitalManagment.Operations;

import com.hospitalManagment.DB.DBConnection;
import com.hospitalManagment.Model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;


public class Patient {


    public Patient(int i, String name, int age) {
    }

    public Patient() {

    }

    public void AddPatient(User p) throws Exception {
        String query = "INSERT INTO patients (Name,Age,Gender)VALUES (?,?,?)";

        try (Connection db = DBConnection.getConnection();
             PreparedStatement ps = db.prepareStatement(query)) {


            ps.setString(1, p.getPname());
            ps.setInt(2, p.getAge());
            ps.setString(3, p.getGender());


            int affected = ps.executeUpdate(); // That Function My Qurry Executed

            if (affected > 0) {
                System.out.println("Patient Added Successfully");
            } else {
                System.out.println("Patient Added Failed");
            }


        } catch (Exception e) {

            e.printStackTrace();


        }

    }

    public String getName() {
        return getName();
    }

    public int getAge() {

        return getAge();
    }
}
