package com.hospitalManagment.DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DBConnection {

//    private static DBConnection dpConnection;
//
//    private static final String url ="jdbc:mysql://localhost:3306/hospitalm";
//    private static final String username ="root";
//    private static final String password ="2002";
//
//
//    private DBConnection() {
//
//    }
//
//    public static DBConnection getInstance() {
//
//        if(dpConnection==null){
//            dpConnection = new DBConnection();
//        }
//
//        return dpConnection;
//    }
//
//    public static Connection getConnection() throws SQLException {
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//        } catch (Exception e){
//
//        }
//        return DriverManager.getConnection(url,username,password);
//    }


    private static final String URL = "jdbc:mysql://localhost:3306/hospitalm";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "2002";

    private DBConnection() {
        // Private constructor
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC Driver not found", e);
        }

        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

}


