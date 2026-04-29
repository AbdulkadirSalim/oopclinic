package com.clinic.model;

import java.time.LocalDate;

/**
 * DoctorAvailability class representing a doctor's available date.
 * Demonstrates: Encapsulation
 */
public class DoctorAvailability {
    // Private attributes - encapsulation
    private int availabilityId;
    private int doctorId;
    private LocalDate availableDate;
    private boolean isAvailable;
    private String doctorName; // For display purposes

    // Default constructor
    public DoctorAvailability() {
    }

    // Parameterized constructor
    public DoctorAvailability(int availabilityId, int doctorId, LocalDate availableDate, boolean isAvailable) {
        this.availabilityId = availabilityId;
        this.doctorId = doctorId;
        this.availableDate = availableDate;
        this.isAvailable = isAvailable;
    }

    // Constructor with doctor name
    public DoctorAvailability(int availabilityId, int doctorId, String doctorName, 
                              LocalDate availableDate, boolean isAvailable) {
        this.availabilityId = availabilityId;
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.availableDate = availableDate;
        this.isAvailable = isAvailable;
    }

    // Getters and Setters
    public int getAvailabilityId() {
        return availabilityId;
    }

    public void setAvailabilityId(int availabilityId) {
        this.availabilityId = availabilityId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public LocalDate getAvailableDate() {
        return availableDate;
    }

    public void setAvailableDate(LocalDate availableDate) {
        this.availableDate = availableDate;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    @Override
    public String toString() {
        return "DoctorAvailability{doctorId=" + doctorId + 
               ", date=" + availableDate + 
               ", available=" + isAvailable + "}";
    }
}