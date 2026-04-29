package com.clinic.model;

import java.time.LocalDate;

/**
 * Patient class representing a clinic patient.
 * Demonstrates: Inheritance from Person, Encapsulation
 */
public class Patient extends Person {
    // Additional private attributes - encapsulation
    private String gender;
    private String phoneNumber;
    private String email;

    // Default constructor
    public Patient() {
        super();
    }

    // Parameterized constructor
    public Patient(int id, String name, LocalDate dateOfBirth, String gender) {
        super(id, name, dateOfBirth);
        this.gender = gender;
    }

    // Full constructor
    public Patient(int id, String name, LocalDate dateOfBirth, String gender,
            String phoneNumber, String email) {
        super(id, name, dateOfBirth);
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    // Constructor for new patient (without id)
    public Patient(String name, LocalDate dateOfBirth, String gender) {
        super(0, name, dateOfBirth);
        this.gender = gender;
    }

    // Getters and Setters
    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Override abstract method - polymorphism through overriding
    @Override
    public String getPersonType() {
        return "Patient";
    }

    // Override getFullInfo - polymorphism through overriding
    @Override
    public String getFullInfo(boolean includeDetails) {
        String info = "Patient: " + getName();
        if (includeDetails) {
            info += ", DOB: " + getDateOfBirth() +
                    ", Gender: " + gender +
                    ", Age: " + getAge();
        }
        return info;
    }

    // Method overloading - different parameter list
    public String getPatientDetails() {
        return getPatientDetails(false);
    }

    public String getPatientDetails(boolean detailed) {
        if (detailed) {
            return String.format("Patient[ID: %d, Name: %s, DOB: %s, Gender: %s, Age: %d]",
                    getId(), getName(), getDateOfBirth(), gender, getAge());
        }
        return String.format("Patient: %s (ID: %d)", getName(), getId());
    }

    @Override
    public String toString() {
        return "Patient{id=" + getId() + ", name='" + getName() +
                "', gender='" + gender + "'}";
    }
}