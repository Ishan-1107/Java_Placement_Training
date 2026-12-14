
package JPT_Day15;

import java.util.Scanner;

public class Problem02 {

    public static void main(String arg[]) {

        Scanner sc = new Scanner(System.in);

        double totalPayout = 0;

        for (int i = 1; i <= 3; i++) {

            System.out.println("\nTrainer " + i);

            System.out.print("Enter Trainer Name: ");
            String trainer_name = sc.nextLine();

            System.out.print("Enter Base Salary: ");
            double base_salary = sc.nextDouble();

            System.out.print("Enter Working Days: ");
            int working_days = sc.nextInt();

            System.out.print("Enter Present Days: ");
            int present_days = sc.nextInt();

            System.out.print("Enter Approved Paid Leave: ");
            int paid_leave = sc.nextInt();
            sc.nextLine();

            // Validation
            if (base_salary <= 0 || working_days < 1 ||
                working_days > 31 || present_days < 0 ||
                paid_leave < 0 ||
                present_days + paid_leave > working_days) {

                System.out.println("Invalid Input!");
                continue;
            }

            // Calculations
            int payable_days = present_days + paid_leave;

            double daily_rate = base_salary / working_days;

            double attendance =
                (double) payable_days / working_days * 100;

            double gross_payable = daily_rate * payable_days;

            double penalty = 0;

            if (attendance < 75) {
                penalty = base_salary * 0.02;
            }

            double final_payable =
                Math.max(0, gross_payable - penalty);

            // Output
            System.out.println("\n----- Salary Details -----");

            System.out.println("Trainer Name: " + trainer_name);
            System.out.println("Daily Rate: " + daily_rate);
            System.out.println("Payable Days: " + payable_days);
            System.out.println("Attendance: " + attendance + "%");
            System.out.println("Gross Payable: " + gross_payable);
            System.out.println("Penalty: " + penalty);
            System.out.println("Final Payable: " + final_payable);

            totalPayout += final_payable;
        }

        System.out.println("\nTotal Payout: " + totalPayout);

        sc.close();
    }
}
