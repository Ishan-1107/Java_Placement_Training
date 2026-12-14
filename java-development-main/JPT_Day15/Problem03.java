package JPT_Day15;

import java.util.Scanner;

public class Problem03{
    private static final String[] SUBJECTS = {
        "Java", "Database", "Web Technology", "Computer Networks", "Software Testing"
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int TOTAL_STUDENTS = 10;
        double totalClassAverage = 0.0;

        System.out.println("=== Student Assessment & Result Analysis ===");

        for (int s = 1; s <= TOTAL_STUDENTS; s++) {
            System.out.printf("%n--- Student %d of %d ---%n", s, TOTAL_STUDENTS);

            // 1. Input & Validate Student Name
            String name;
            while (true) {
                System.out.print("Enter Student Name: ");
                name = scanner.nextLine().trim();
                if (!name.isEmpty()) {
                    break;
                }
                System.out.println("Error: Student name cannot be blank.");
            }

            // 2. Input & Validate Marks (0-100 inclusive)
            int[] marks = new int[SUBJECTS.length];
            for (int i = 0; i < SUBJECTS.length; i++) {
                while (true) {
                    System.out.printf("Enter marks for %s (0-100): ", SUBJECTS[i]);
                    try {
                        int mark = Integer.parseInt(scanner.nextLine().trim());
                        if (mark < 0 || mark > 100) {
                            System.out.println("Error: Mark must be between 0 and 100 inclusive.");
                        } else {
                            marks[i] = mark;
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Please enter a valid whole number.");
                    }
                }
            }

            // 3. Process Results using Separate Methods
            int total = calculateTotal(marks);
            double average = calculateAverage(marks);
            boolean passed = isPassed(marks);
            String status = passed ? "PASS" : "FAIL";
            char grade = calculateGrade(average, passed);
            int highestIdx = findHighestSubjectIndex(marks);
            int lowestIdx = findLowestSubjectIndex(marks);

            totalClassAverage += average;

            // 4. Print Student Result Summary
            System.out.println("\n=============================================");
            System.out.println("           ACADEMIC RESULT SUMMARY");
            System.out.println("=============================================");
            System.out.printf("Student Name     : %s%n", name);
            System.out.printf("Total Marks      : %d / 500%n", total);
            System.out.printf("Average          : %.2f%%%n", average);
            System.out.printf("Status           : %s%n", status);
            System.out.printf("Grade            : %c%n", grade);
            System.out.println("---------------------------------------------");
            System.out.printf("Strongest Subject: %s (%d)%n", SUBJECTS[highestIdx], marks[highestIdx]);
            System.out.printf("Weakest Subject  : %s (%d)%n", SUBJECTS[lowestIdx], marks[lowestIdx]);
            System.out.println("=============================================");
        }

        // 5. Print Class Average
        double classAverage = totalClassAverage / TOTAL_STUDENTS;
        System.out.println("\n=============================================");
        System.out.printf("CLASS AVERAGE (%d STUDENTS): %.2f%%%n", TOTAL_STUDENTS, classAverage);
        System.out.println("=============================================");

        scanner.close();
    }

    public static int calculateTotal(int[] marks) {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    public static double calculateAverage(int[] marks) {
        return (double) calculateTotal(marks) / marks.length;
    }

    public static boolean isPassed(int[] marks) {
        for (int mark : marks) {
            if (mark < 35) {
                return false;
            }
        }
        return true;
    }

    public static char calculateGrade(double average, boolean passed) {
        if (!passed) {
            return 'F';
        }
        if (average >= 85) {
            return 'A';
        } else if (average >= 70) {
            return 'B';
        } else if (average >= 55) {
            return 'C';
        } else {
            return 'D';
        }
    }

    public static int findHighestSubjectIndex(int[] marks) {
        int highestIdx = 0;
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > marks[highestIdx]) {
                highestIdx = i;
            }
        }
        return highestIdx;
    }

    public static int findLowestSubjectIndex(int[] marks) {
        int lowestIdx = 0;
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] < marks[lowestIdx]) {
                lowestIdx = i;
            }
        }
        return lowestIdx;
    }
}