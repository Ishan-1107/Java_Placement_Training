package JPT_Day15;


import java.util.Scanner;

public class Problem04 {

    static String[] names = new String[20];
    static String[] courses = new String[20];

    static int count = 0;

    static Scanner sc = new Scanner(System.in);

    // Display Menu
    static void menu() {
        System.out.println("\n===== MINI ACADEMY STUDENT DESK =====");
        System.out.println("1. Add Student");
        System.out.println("2. List Students");
        System.out.println("3. Search by Name");
        System.out.println("4. Count Students");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    // Add Student
    static void addStudent() {

        if (count == 20) {
            System.out.println("Student list is full!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be blank!");
            return;
        }

        // Check duplicate name
        for (int i = 0; i < count; i++) {
            if (names[i].equalsIgnoreCase(name)) {
                System.out.println("Duplicate student name!");
                return;
            }
        }

        System.out.print("Enter Course Name: ");
        String course = sc.nextLine().trim();

        if (course.isEmpty()) {
            System.out.println("Course cannot be blank!");
            return;
        }

        names[count] = name;
        courses[count] = course;

        count++;

        System.out.println("Student added successfully!");
    }

    // List Students
    static void listStudents() {

        if (count == 0) {
            System.out.println("Student list is empty!");
            return;
        }

        System.out.println("\n===== STUDENT DETAILS =====");

        for (int i = 0; i < count; i++) {

            System.out.println("Serial Number: " + (i + 1));
            System.out.println("Student Name: " + names[i]);
            System.out.println("Course Name: " + courses[i]);
            System.out.println("----------------------");
        }
    }

    // Search Student
    static void searchStudent() {

        System.out.print("Enter Student Name to Search: ");
        String search = sc.nextLine().trim();

        if (search.isEmpty()) {
            System.out.println("Search name cannot be blank!");
            return;
        }

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (names[i].equalsIgnoreCase(search)) {

                System.out.println("Student Found!");
                System.out.println("Name: " + names[i]);
                System.out.println("Course: " + courses[i]);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    // Count Students
    static void countStudents() {
        System.out.println("Total Students: " + count);
    }

    // Main Method
    public static void main(String args[]) {

        int choice;

        do {

            menu();

            choice = sc.nextInt();
            sc.nextLine();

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
                    countStudents();
                    break;

                case 5:
                    System.out.println("Thank You! Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
