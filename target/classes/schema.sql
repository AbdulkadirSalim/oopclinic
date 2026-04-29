-- Clinic Appointment System Database Schema
-- MySQL

-- Drop tables if they exist
DROP TABLE IF EXISTS appointments;
DROP TABLE IF EXISTS doctor_availability;
DROP TABLE IF EXISTS patients;
DROP TABLE IF EXISTS doctors;

-- Create patients table
CREATE TABLE patients (
    patient_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    date_of_birth DATE NOT NULL,
    gender VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create doctors table
CREATE TABLE doctors (
    doctor_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    specialization VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create doctor availability table
CREATE TABLE doctor_availability (
    availability_id INT AUTO_INCREMENT PRIMARY KEY,
    doctor_id INT NOT NULL,
    available_date DATE NOT NULL,
    is_available BOOLEAN DEFAULT 1,
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id) ON DELETE CASCADE,
    UNIQUE(doctor_id, available_date)
);

-- Create appointments table
CREATE TABLE appointments (
    appointment_id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_date DATE NOT NULL,
    status VARCHAR(20) DEFAULT 'BOOKED',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id) ON DELETE CASCADE,
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id) ON DELETE CASCADE,
    UNIQUE(doctor_id, appointment_date)
);

-- Insert sample doctors
INSERT INTO doctors (name, specialization) VALUES 
    ('Dr. John Smith', 'General Medicine'),
    ('Dr. Sarah Johnson', 'Pediatrics'),
    ('Dr. Michael Brown', 'Cardiology'),
    ('Dr. Emily Davis', 'Dermatology'),
    ('Dr. Robert Wilson', 'Orthopedics');

-- Insert sample patients
INSERT INTO patients (name, date_of_birth, gender) VALUES 
    ('Alice Anderson', '1990-05-15', 'Female'),
    ('Bob Baker', '1985-08-22', 'Male'),
    ('Charlie Chen', '1995-02-10', 'Male'),
    ('Diana Davis', '1988-12-03', 'Female'),
    ('Edward Evans', '1975-07-20', 'Male');

-- Insert sample appointments (using INTERVAL)
INSERT INTO appointments (patient_id, doctor_id, appointment_date, status) VALUES 
    (1, 1, DATE_ADD(CURRENT_DATE(), INTERVAL 5 DAY), 'BOOKED'),
    (2, 2, DATE_ADD(CURRENT_DATE(), INTERVAL 3 DAY), 'BOOKED'),
    (3, 3, DATE_ADD(CURRENT_DATE(), INTERVAL 7 DAY), 'BOOKED'),
    (4, 4, DATE_ADD(CURRENT_DATE(), INTERVAL 2 DAY), 'BOOKED'),
    (5, 5, DATE_ADD(CURRENT_DATE(), INTERVAL 10 DAY), 'BOOKED');