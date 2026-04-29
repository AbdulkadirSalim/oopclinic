package com.clinic.model;

import java.time.LocalDate;

/**
 * Doctor class representing a clinic doctor.
 * Demonstrates: Inheritance from Person, Encapsulation
 */
public class Doctor extends Person {
    // Additional private attributes - encapsulation
    private String specialization;
    private String licenseNumber;
    private int yearsOfExperience;

    // Default constructor
    public Doctor() {
        super();
    }

    // Parameterized constructor
    public Doctor(int id, String name, String specialization) {
        super(id, name, null); // Doctors may not have DOB in this system
        this.specialization = specialization;
    }

    // Full constructor
    public Doctor(int id, String name, String specialization, 
                  String licenseNumber, int yearsOfExperience) {
        super(id, name, null);
        this.specialization = specialization;
        this.licenseNumber = licenseNumber;
        this.yearsOfExperience = yearsOfExperience;
    }

    // Constructor for new doctor (without id)
    public Doctor(String name, String specialization) {
        super(0, name, null);
        this.specialization = specialization;
    }

    // Getters and Setters
    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    // Override abstract method - polymorphism through overriding
    @Override
    public String getPersonType() {
        return "Doctor";
    }

    // Override getFullInfo - polymorphism through overriding
    @Override
    public String getFullInfo(boolean includeDetails) {
        String info = "Dr. " + getName() + " (" + specialization + ")";
        if (includeDetails) {
            info += ", License: " + licenseNumber + 
                    ", Experience: " + yearsOfExperience + " years";
        }
        return info;
    }

    // Method overloading - different parameter list
    public String getDoctorDetails() {
        return getDoctorDetails(false);
    }

    public String getDoctorDetails(boolean detailed) {
        if (detailed) {
            return String.format("Doctor[ID: %d, Name: %s, Specialization: %s, License: %s, Experience: %d years]",
                    getId(), getName(), specialization, licenseNumber, yearsOfExperience);
        }
        return String.format("Dr. %s - %s (ID: %d)", getName(), specialization, getId());
    }

    @Override
    public String toString() {
        return "Doctor{id=" + getId() + ", name='" + getName() + 
               "', specialization='" + specialization + "'}";
    }
}