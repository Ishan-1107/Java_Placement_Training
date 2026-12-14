package JPT_Day18;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final StudentDAO dao = new StudentDAO();
    private static final FeeReportDAO feeDao = new FeeReportDAO();

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = sc.nextLine().trim();

            if (!value.isEmpty())
                return value;

            System.out.println("This field cannot be blank.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static Student readStudent(int id) {
        String name = readText("Enter full name: ");
        String email = readText("Enter email: ");

        while (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            System.out.println("Please enter a valid email.");
            email = readText("Enter email: ");
        }

        String phone = readText("Enter phone (10-15 digits): ");

        while (!phone.matches("[0-9]{10,15}")) {
            System.out.println("Phone must contain 10 to 15 digits.");
            phone = readText("Enter phone: ");
        }

        int age;
        do {
            age = readInt("Enter age (1-100): ");

            if (age < 1 || age > 100)
                System.out.println("Age must be between 1 and 100.");

        } while (age < 1 || age > 100);

        int courseId;
        do {
            courseId = readInt("Enter course ID: ");

            if (courseId <= 0)
                System.out.println("Course ID must be positive.");

        } while (courseId <= 0);

        return new Student(id, name, email, phone, age, courseId);
    }

    private static void showSqlError(SQLException e) {
        if ("23000".equals(e.getSQLState())) {
            System.out.println("Could not save the record: email may already exist "
                    + "or the course ID may not exist.");
        } else {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // ADD STUDENT
    private static void addStudent() {
        try {
            if (dao.addStudent(readStudent(0)))
                System.out.println("Student added successfully.");
        } catch (SQLException e) {
            showSqlError(e);
        }
    }

    // LIST STUDENTS
    private static void listStudents() {
        try {
            List<Student> students = dao.getAllStudents();

            if (students.isEmpty()) {
                System.out.println("No students found.");
                return;
            }

            for (Student student : students) {
                System.out.println("------------------------------");
                System.out.println(student);
            }

        } catch (SQLException e) {
            showSqlError(e);
        }
    }

    // SEARCH STUDENT
    private static void searchStudent() {
        int id = readInt("Enter student ID: ");

        if (id <= 0) {
            System.out.println("Student ID must be positive.");
            return;
        }

        try {
            Student student = dao.findById(id);

            System.out.println(
                    student == null ? "Student not found." : student
            );

        } catch (SQLException e) {
            showSqlError(e);
        }
    }

    // UPDATE STUDENT
    private static void updateStudent() {
        int id = readInt("Enter student ID to update: ");

        if (id <= 0) {
            System.out.println("Student ID must be positive.");
            return;
        }

        try {
            if (dao.findById(id) == null) {
                System.out.println("Student not found.");
                return;
            }

            System.out.println("Enter the new details:");

            Student updated = readStudent(id);

            if (dao.updateStudent(updated))
                System.out.println("Student updated successfully.");
            else
                System.out.println("Student not found.");

        } catch (SQLException e) {
            showSqlError(e);
        }
    }

    // DELETE STUDENT
    private static void deleteStudent() {
        int id = readInt("Enter student ID to delete: ");

        if (id <= 0) {
            System.out.println("Student ID must be positive.");
            return;
        }

        try {
            if (dao.deleteStudent(id))
                System.out.println("Student deleted successfully.");
            else
                System.out.println("Student not found.");

        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState())) {
                System.out.println("Cannot delete this student because related "
                        + "fee payment records exist.");
            } else {
                showSqlError(e);
            }
        }
    }

    // STUDENT-WISE FEE REPORT
    private static void studentFeeReport() {
        try {
            List<FeeReportDAO.StudentFeeReport> reports =
                    feeDao.getStudentFeeReport();

            System.out.println("\n========== STUDENT FEE REPORT ==========");

            System.out.printf("%-10s %-20s %-15s %-15s %-15s%n",
                    "ID", "STUDENT NAME", "COURSE FEE",
                    "TOTAL PAID", "BALANCE");

            System.out.println("--------------------------------------------------------------------------");

            for (FeeReportDAO.StudentFeeReport r : reports) {
                System.out.printf("%-10d %-20s %-15.2f %-15.2f %-15.2f%n",
                        r.studentId,
                        r.studentName,
                        r.courseFee,
                        r.totalPaid,
                        r.remainingBalance);
            }

        } catch (SQLException e) {
            showSqlError(e);
        }
    }

    // SEARCH FEE REPORT BY STUDENT ID
    private static void searchFeeReport() {
        int id = readInt("Enter student ID: ");

        if (id <= 0) {
            System.out.println("Student ID must be positive.");
            return;
        }

        try {
            FeeReportDAO.StudentFeeReport r =
                    feeDao.getStudentFeeReportById(id);

            if (r == null) {
                System.out.println("Student not found.");
                return;
            }

            System.out.println("\n========== STUDENT FEE DETAILS ==========");

            System.out.printf("%-10s %-20s %-15s %-15s %-15s%n",
                    "ID", "STUDENT NAME", "COURSE FEE",
                    "TOTAL PAID", "BALANCE");

            System.out.println("--------------------------------------------------------------------------");

            System.out.printf("%-10d %-20s %-15.2f %-15.2f %-15.2f%n",
                    r.studentId,
                    r.studentName,
                    r.courseFee,
                    r.totalPaid,
                    r.remainingBalance);

        } catch (SQLException e) {
            showSqlError(e);
        }
    }

    // COLLECTION BY PAYMENT MODE
    private static void paymentModeReport() {
        try {
            List<FeeReportDAO.PaymentModeReport> reports =
                    feeDao.getCollectionByPaymentMode();

            System.out.println("\n========== COLLECTION BY PAYMENT MODE ==========");

            System.out.printf("%-20s %-25s %-15s%n",
                    "PAYMENT MODE", "TOTAL COLLECTION", "TOTAL PAYMENTS");

            System.out.println("------------------------------------------------------------");

            for (FeeReportDAO.PaymentModeReport r : reports) {
                System.out.printf("%-20s %-25.2f %-15d%n",
                        r.paymentMode,
                        r.totalCollection,
                        r.totalPayments);
            }

        } catch (SQLException e) {
            showSqlError(e);
        }
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. List All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Student-wise Fee Report");
            System.out.println("7. Search Fee Report by Student ID");
            System.out.println("8. Collection by Payment Mode");
            System.out.println("9. Exit");

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    listStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    studentFeeReport();
                    break;

                case 7:
                    searchFeeReport();
                    break;

                case 8:
                    paymentModeReport();
                    break;

                case 9:
                    System.out.println("Thank you for using the application.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}