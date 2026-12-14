package JPT_Day07;

import java.util.Scanner;

public class Problem02 {
    public static void main(String arg[]) {

        Scanner sc = new Scanner(System.in);

        int rollNO;
        double marks;
        do {
            System.out.println("Enter Roll Number:");
            rollNO = sc.nextInt();

            if (rollNO <= 0) {
                System.out.println("Invalid Roll Number! Enter a positive number.");
            }

        } while (rollNO <= 0);

        do {
            System.out.println("Enter Marks:");
            marks = sc.nextDouble();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid Marks! Enter marks between 0 and 100.");
            }

        } while (marks < 0 || marks > 100);

        System.out.println("\nValid Details:");
        System.out.println("Roll Number: " + rollNO);
        System.out.println("Marks: " + marks);

        sc.close();
    }
}