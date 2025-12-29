package com.hospitalManagment.DB;

import java.sql.*;

import com.hospitalManagment.DB.DBConnection;
import com.hospitalManagment.Model.Appointment;


public class AppointmentDAO {

    public void addAppointment(Appointment a) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO appointment(doctor_id, patient_id, appointment_date) VALUES (?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, a.getDoctorId());
            ps.setInt(2, a.getPatientId());
            ps.setString(3, a.getDate());
            ps.executeUpdate();

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
