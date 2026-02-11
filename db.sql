CREATE DATABASE patient_management_system;

USE patient_management_system;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(20) NOT NULL
);

insert into users(username, password, role) values ("om", "123", "user");

CREATE TABLE patients (
    patient_id VARCHAR(50) PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    middle_name VARCHAR(100),
    age INT NOT NULL,
    gender VARCHAR(10) NOT NULL,
    blood_group VARCHAR(5) NOT NULL,
    body_weight DECIMAL(5, 2),
    treatment TEXT,
    contact_no VARCHAR(15),
    address TEXT,
    bed_no VARCHAR(10),
    entry_date VARCHAR(10),
    exit_date VARCHAR(10)
);

SELECT * from patients;

SET FOREIGN_KEY_CHECKS = 0;

-- drop table patients;

CREATE TABLE appointments (
    id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id VARCHAR(50) NOT NULL,
    appointment_date DATE NOT NULL,
    appointment_time TIME NOT NULL,
    doctor_name VARCHAR(100) NOT NULL,
    reason VARCHAR(255),
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id)
);

drop table appointments;

CREATE TABLE prescriptions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    appointment_id INT NOT NULL,
    prescription_text TEXT NOT NULL,
    FOREIGN KEY (appointment_id) REFERENCES appointments(id)
);

CREATE TABLE doctors (
    doctor_id INT PRIMARY KEY AUTO_INCREMENT,
    doctor_name VARCHAR(100) NOT NULL,
    designation VARCHAR(100) NOT NULL
);

-- drop table doctors;

insert into doctors(doctor_name, designation) 
values 
("Dr. Anish Mehta", "ENT Specialist"),
("Dr. Mukesh Chaudhary", "General Surgeon"),
("Dr. Girish Mahajan", "Radiologist");