-- StudentResult Database Schema
-- Run this in MySQL before starting the application

CREATE DATABASE IF NOT EXISTS studentresult;
USE studentresult;

CREATE TABLE IF NOT EXISTS students (
    student_id   INT AUTO_INCREMENT PRIMARY KEY,
    name         VARCHAR(100) NOT NULL,
    department   VARCHAR(50)  NOT NULL
);

CREATE TABLE IF NOT EXISTS subjects (
    subject_id   INT AUTO_INCREMENT PRIMARY KEY,
    subject_name VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS results (
    result_id   INT AUTO_INCREMENT PRIMARY KEY,
    student_id  INT NOT NULL,
    subject_id  INT NOT NULL,
    marks       INT NOT NULL CHECK (marks >= 0 AND marks <= 100),
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (subject_id) REFERENCES subjects(subject_id)
);

-- Sample subjects
INSERT INTO subjects (subject_name) VALUES
    ('Mathematics'),
    ('Physics'),
    ('Computer Science'),
    ('English'),
    ('Chemistry');
