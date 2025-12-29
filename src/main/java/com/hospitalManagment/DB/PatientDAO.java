package com.hospitalManagment.DB;

import com.hospitalManagment.Operations.Patient;

import java.sql.Connection;
import java.sql.PreparedStatement;


public class PatientDAO {


    public void addPatient(Patient p) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO patients(name, age) VALUES (?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.executeUpdate();

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

