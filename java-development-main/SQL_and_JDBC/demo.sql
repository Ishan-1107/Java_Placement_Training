create database academy_db;
use academy_db;

create table students(
student_id int primary key,
full_name varchar(50) not null,
email varchar(50) unique,
age int,
course varchar(60));

insert into students(student_id, full_name, email, age, course)
values
(101, 'Shubham Dhamane', 'shubham@gmail.com', 19, 'IT'),
(102, 'Rakshak Dalvi', 'rakshak@gmail.com', 18, 'CS'),
(103, 'Ishan Gupta', 'ishan@gmail.com', 35, 'AIML'),
(104, 'Mayur Kamble', 'mayur@gmail.com', 52 , 'IT'),
(105, 'Atharv Kadam', 'atharv@gmail.com', 46, 'CS'),
(106, 'Sumit Dhamane', 'sumit@gmail.com', 45, 'IT'),
(107, 'Sumit Dhore', 'sumit123@gmail.com', 20, 'IT'),
(108, 'Swaraj Kadam', 'swaraj@gmail.com', 58, 'CS'),
(109, 'Soham chavan', 'soham@gmail.com', 14, 'IT'),
(110, 'Prasad Jodagudari', 'prasad@gmail.com', 47, 'AIML');

select * from students;

select full_name, course
From students
where age>= 20;

select * from students
where course = 'IT'
order by full_name asc;

update students
set course = "Spring Boot"
where student_id = 105;

delete from students
where student_id = 102;

select distinct course from students;

select count(*) as total_students
from students;

select course, count(*) as student_count
from students
group by course;

select avg(age) as average_age
from students;

select course, count(*) as student_count
from students
group by course
having count(*) >= 2;
