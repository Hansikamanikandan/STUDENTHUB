CREATE DATABASE IF NOT EXISTS college;
USE college;

CREATE TABLE IF NOT EXISTS students (
    roll_no VARCHAR(20) PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL,
    gender VARCHAR(10) NOT NULL,
    department VARCHAR(80) NOT NULL,
    skills VARCHAR(300),
    address TEXT
);
