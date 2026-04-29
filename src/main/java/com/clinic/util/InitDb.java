package com.clinic.util;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class InitDb {
    public static void main(String[] args) {
        String adminUrl = "jdbc:mysql://localhost:3306/?allowMultiQueries=true";
        String user = "root";
        String pass = "";
        
        try {
            System.out.println("Connecting to MySQL server...");
            try (Connection conn = DriverManager.getConnection(adminUrl, user, pass);
                 Statement stmt = conn.createStatement()) {
                
                System.out.println("Creating database 'clinic'...");
                stmt.execute("CREATE DATABASE IF NOT EXISTS clinic");
            }
            
            System.out.println("Connecting to 'clinic' database...");
            String clinicUrl = "jdbc:mysql://localhost:3306/clinic?allowMultiQueries=true";
            try (Connection conn = DriverManager.getConnection(clinicUrl, user, pass);
                 Statement stmt = conn.createStatement()) {
                
                System.out.println("Reading schema.sql...");
                String sqlFile = new String(Files.readAllBytes(Paths.get("src/main/resources/schema.sql")));
                
                System.out.println("Executing schema script...");
                String[] sqlStatements = sqlFile.split(";");
                for (String sql : sqlStatements) {
                    if (!sql.trim().isEmpty()) {
                        stmt.execute(sql.trim());
                    }
                }
                
                System.out.println("Seeding doctor availability...");
                String insertAvail = "INSERT INTO doctor_availability (doctor_id, available_date, is_available) VALUES (?, DATE_ADD(CURRENT_DATE(), INTERVAL ? DAY), 1)";
                try (PreparedStatement pst = conn.prepareStatement(insertAvail)) {
                    for (int docId = 1; docId <= 5; docId++) {
                        for (int offset = 0; offset <= 29; offset++) {
                            pst.setInt(1, docId);
                            pst.setInt(2, offset);
                            pst.addBatch();
                        }
                    }
                    pst.executeBatch();
                }

                System.out.println("Marking booked appointments as unavailable...");
                String updateAvail = "UPDATE doctor_availability da JOIN appointments a ON da.doctor_id = a.doctor_id AND da.available_date = a.appointment_date SET da.is_available = 0";
                stmt.execute(updateAvail);

                System.out.println("Database initialized successfully!");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }
}
