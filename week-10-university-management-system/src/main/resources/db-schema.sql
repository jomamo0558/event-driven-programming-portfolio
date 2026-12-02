-- University Management System schema (MySQL 8+). Sample rows are explicitly synthetic.
CREATE DATABASE IF NOT EXISTS university_db CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE university_db;

CREATE TABLE IF NOT EXISTS programs (
  program_id INT AUTO_INCREMENT PRIMARY KEY,
  program_name VARCHAR(100) NOT NULL UNIQUE,
  required_units INT NOT NULL CHECK (required_units > 0)
);
CREATE TABLE IF NOT EXISTS students (
  student_id INT AUTO_INCREMENT PRIMARY KEY,
  registration_number VARCHAR(20) NOT NULL UNIQUE,
  first_name VARCHAR(50) NOT NULL,
  last_name VARCHAR(50) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  program_id INT NULL,
  CONSTRAINT fk_students_program FOREIGN KEY (program_id) REFERENCES programs(program_id) ON UPDATE CASCADE ON DELETE SET NULL
);

INSERT IGNORE INTO programs (program_id, program_name, required_units) VALUES
  (1, 'Bachelor of Computer Science', 56),
  (2, 'Diploma in IT', 24);
-- OPTIONAL synthetic demonstration rows; remove/comment if a clean database is preferred.
INSERT IGNORE INTO students (registration_number,first_name,last_name,email,program_id) VALUES
  ('SYN-1001','Avery','Example','avery.example@example.invalid',1),
  ('SYN-1002','Jordan','Sample','jordan.sample@example.invalid',2);
