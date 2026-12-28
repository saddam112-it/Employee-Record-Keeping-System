CREATE DATABASE IF NOT EXISTS employee_records CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE employee_records;
CREATE TABLE IF NOT EXISTS admins (admin_id INT AUTO_INCREMENT PRIMARY KEY, username VARCHAR(50) NOT NULL UNIQUE, password_hash VARCHAR(255) NOT NULL);
CREATE TABLE IF NOT EXISTS department_sequences (department_key VARCHAR(100) PRIMARY KEY, prefix VARCHAR(12) NOT NULL, next_number BIGINT NOT NULL);
CREATE TABLE IF NOT EXISTS employees (
 employee_id BIGINT AUTO_INCREMENT PRIMARY KEY, employee_code VARCHAR(30) NOT NULL UNIQUE,
 full_name VARCHAR(120) NOT NULL, father_name VARCHAR(120) NOT NULL DEFAULT '', mother_name VARCHAR(120) NOT NULL DEFAULT '',
 gender VARCHAR(20) NOT NULL, address VARCHAR(255) NOT NULL, contact_no VARCHAR(30) NOT NULL,
 email VARCHAR(150) NOT NULL DEFAULT '', date_of_birth DATE NOT NULL, department VARCHAR(100) NOT NULL,
 designation VARCHAR(100) NOT NULL, salary DECIMAL(12,2) NOT NULL, joining_date DATE NOT NULL,
 photo_path VARCHAR(500) NULL, record_status VARCHAR(12) NOT NULL DEFAULT 'ACTIVE', deleted_at DATETIME NULL,
 created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
 INDEX idx_employee_status(record_status), INDEX idx_employee_name(full_name), INDEX idx_employee_department(department)
);

CREATE TABLE IF NOT EXISTS employment_periods (
 period_id BIGINT AUTO_INCREMENT PRIMARY KEY,
 employee_id BIGINT NOT NULL,
 joining_date DATE NOT NULL,
 leaving_date DATE NOT NULL,
 CONSTRAINT fk_employment_period_employee FOREIGN KEY(employee_id) REFERENCES employees(employee_id),
 INDEX idx_period_employee(employee_id)
);
