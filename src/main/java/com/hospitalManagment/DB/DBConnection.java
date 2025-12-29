package com.hospitalManagment.DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DBConnection {

    private static DBConnection dpConnection;

    private static final String url ="jdbc:mysql://localhost:3306/hospitalm";
    private static final String username ="root";
    private static final String password ="2002";


    private DBConnection() {

    }

    public static DBConnection getInstance() {

        if(dpConnection==null){
            dpConnection = new DBConnection();
        }

        return dpConnection;
    }

    public static Connection getConnection() throws SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e){

        }
        return DriverManager.getConnection(url,username,password);
    }



}


