package com.clinic.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Abstract base class representing a person in the clinic system.
 * Demonstrates: Encapsulation, Inheritance
 */
public abstract class Person {
    // Private attributes - encapsulation
    private int id;
    private String name;
    private LocalDate dateOfBirth;
    private LocalDateTime createdAt;

    // Default constructor
    public Person() {
        this.createdAt = LocalDateTime.now();
    }

    // Parameterized constructor
    public Person(int id, String name, LocalDate dateOfBirth) {
        this.id = id;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.createdAt = LocalDateTime.now();
    }

    // Getters and Setters - encapsulation
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    // Abstract method - polymorphism through overriding
    public abstract String getPersonType();

    // Concrete method that can be overridden
    public int getAge() {
        if (dateOfBirth == null) {
            return 0;
        }
        return LocalDate.now().getYear() - dateOfBirth.getYear();
    }

    // Method overloading - different parameter types
    public String getFullInfo() {
        return getFullInfo(false);
    }

    public String getFullInfo(boolean includeDetails) {
        String info = "ID: " + id + ", Name: " + name;
        if (includeDetails) {
            info += ", DOB: " + dateOfBirth + ", Age: " + getAge();
        }
        return info;
    }

    @Override
    public String toString() {
        return "Person{id=" + id + ", name='" + name + "'}";
    }
}