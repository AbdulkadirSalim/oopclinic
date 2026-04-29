package com.clinic.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Appointment class representing a clinic appointment.
 * Demonstrates: Encapsulation
 */
public class Appointment {
    // Private attributes - encapsulation
    private int appointmentId;
    private int patientId;
    private int doctorId;
    private LocalDate appointmentDate;
    private String status;
    private LocalDateTime createdAt;
    
    // For display purposes
    private String patientName;
    private String doctorName;

    // Default constructor
    public Appointment() {
        this.status = "BOOKED";
        this.createdAt = LocalDateTime.now();
    }

    // Parameterized constructor
    public Appointment(int appointmentId, int patientId, int doctorId, 
                       LocalDate appointmentDate, String status) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.status = status;
        this.createdAt = LocalDateTime.now();
    }

    // Constructor for new appointment
    public Appointment(int patientId, int doctorId, LocalDate appointmentDate) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.status = "BOOKED";
        this.createdAt = LocalDateTime.now();
    }

    // Full constructor with display names
    public Appointment(int appointmentId, int patientId, String patientName,
                       int doctorId, String doctorName, LocalDate appointmentDate, 
                       String status, LocalDateTime createdAt) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.patientName = patientName;
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.appointmentDate = appointmentDate;
        this.status = status;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    // Method overloading - different parameter types
    public String getAppointmentInfo() {
        return getAppointmentInfo(false);
    }

    public String getAppointmentInfo(boolean detailed) {
        String info = "Appointment #" + appointmentId;
        if (detailed) {
            info += String.format("\nPatient: %s (ID: %d)\nDoctor: %s (ID: %d)\nDate: %s\nStatus: %s",
                    patientName, patientId, doctorName, doctorId, appointmentDate, status);
        }
        return info;
    }

    @Override
    public String toString() {
        return "Appointment{id=" + appointmentId + 
               ", patientId=" + patientId + 
               ", doctorId=" + doctorId + 
               ", date=" + appointmentDate + 
               ", status='" + status + "'}";
    }
}