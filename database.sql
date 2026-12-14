CREATE DATABASE IF NOT EXISTS Student_Managment_db;
USE Student_Managment_db;

CREATE TABLE IF NOT EXISTS courses (
    course_id INT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    duration VARCHAR(50),
    fees DECIMAL(10,2) NOT NULL
);

CREATE TABLE IF NOT EXISTS students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone VARCHAR(15),
    age INT,
    course_id INT,
    CONSTRAINT fk_student_course
        FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

INSERT INTO courses (course_name, duration, fees)
SELECT 'Java Full Stack', '6 Months', 20000
WHERE NOT EXISTS (SELECT 1 FROM courses WHERE course_name = 'Java Full Stack');

INSERT INTO courses (course_name, duration, fees)
SELECT 'Python Programming', '4 Months', 15000
WHERE NOT EXISTS (SELECT 1 FROM courses WHERE course_name = 'Python Programming');

INSERT INTO courses (course_name, duration, fees)
SELECT 'Web Development', '5 Months', 12000
WHERE NOT EXISTS (SELECT 1 FROM courses WHERE course_name = 'Web Development');

SELECT * FROM courses;
SELECT * FROM students;
