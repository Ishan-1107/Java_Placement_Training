JDBC STUDENT MANAGEMENT CONSOLE
Database: Student_Managment_db
Java package: JPT_Day18

PROJECT STRUCTURE
src/
  JPT_Day18/
    DBConnection.java
    Main.java
    Student.java
    StudentDAO.java
database.sql
README.txt

SETUP
1. Execute database.sql in MySQL Workbench.
2. Add MySQL Connector/J to the project's referenced libraries.
3. In src/JPT_Day18/DBConnection.java, replace "your_password"
   with your MySQL password.
4. Run JPT_Day18.Main from VS Code.

All Java files use package JPT_Day18.
The application uses the existing students table and course_id foreign key.
