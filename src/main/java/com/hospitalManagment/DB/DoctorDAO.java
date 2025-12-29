package com.hospitalManagment.DB;

import com.hospitalManagment.Model.Doctor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DoctorDAO {

    public void addDoctor(Doctor doctor){

        try{
            Connection con = DBConnection.getConnection();
            String sql ="INSERT INTO Doctors(name,dept) VALUES(?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,doctor.getName());
            ps.setString(2, doctor.getDept());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
