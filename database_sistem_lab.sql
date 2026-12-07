-- Script SQL untuk phpMyAdmin (Laragon MySQL)
-- Database: sistem_lab_komputer

CREATE DATABASE IF NOT EXISTS sistem_lab_komputer;
USE sistem_lab_komputer;

CREATE TABLE IF NOT EXISTS users (
    id_user VARCHAR(20) PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(30) NOT NULL
);

INSERT INTO users (id_user, username, password, role) VALUES
    ('USR-001', 'admin', 'admin123', 'Admin'),
    ('USR-002', 'petugas', 'petugas123', 'Petugas'),
    ('USR-003', 'kepala', 'kepala123', 'Kepala Lab'),
    ('USR-004', 'mahasiswa', 'mhs123', 'Mahasiswa')
ON DUPLICATE KEY UPDATE
    password = VALUES(password),
    role = VALUES(role);
