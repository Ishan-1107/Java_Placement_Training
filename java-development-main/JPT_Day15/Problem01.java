package JPT_Day15;
import java.util.Scanner;

public class Problem01 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String continueChoice;

        do {

            System.out.print("\nEnter Participant Name: ");
            String name = sc.nextLine();

            if (name.trim().isEmpty()) {
                System.out.println("Invalid Name! Name cannot be blank.");
                continueChoice = "Y";
                continue;
            }

            System.out.print("Enter Seat Count (1-20): ");
            int seats = Integer.parseInt(sc.nextLine());

            if (seats < 1 || seats > 20) {
                System.out.println("Invalid Seat Count!");
                continueChoice = "Y";
                continue;
            }

            System.out.println("1. Student");
            System.out.println("2. Professional");
            System.out.print("Enter Ticket Category: ");
            int category = Integer.parseInt(sc.nextLine());

            if (category != 1 && category != 2) {
                System.out.println("Invalid Category!");
                continueChoice = "Y";
                continue;
            }

            System.out.print("Early Bird (Y/N): ");
            String earlyBird = sc.nextLine().trim();

            if (!earlyBird.equalsIgnoreCase("Y") &&
                !earlyBird.equalsIgnoreCase("N")) {

                System.out.println("Invalid Early Bird Value!");
                continueChoice = "Y";
                continue;
            }


            double ticketPrice;

            String categoryName;

            if (category == 1) {
                ticketPrice = 1200;
                categoryName = "Student";
            } else {
                ticketPrice = 2000;
                categoryName = "Professional";
            }

            double subtotal = seats * ticketPrice;

            double earlyDiscount = 0;

            if (earlyBird.equalsIgnoreCase("Y")) {
                earlyDiscount = subtotal * 0.10;
            }

            double amountAfterEarly = subtotal - earlyDiscount;

            double groupDiscount = 0;

            if (seats >= 5) {
                groupDiscount = amountAfterEarly * 0.05;
            }

            double taxableAmount =
                    amountAfterEarly - groupDiscount;

            double gst = taxableAmount * 0.18;

            double finalAmount = taxableAmount + gst;

            System.out.println("\n======= WORKSHOP INVOICE =======");

            System.out.println("Participant Name : " + name);
            System.out.println("Ticket Category  : " + categoryName);
            System.out.println("Total Seats      : " + seats);

            System.out.println("-------------------------------");

            System.out.printf("Subtotal         : Rs. %.2f%n", subtotal);

            System.out.printf("Early Discount   : Rs. %.2f%n",
                    earlyDiscount);

            System.out.printf("Group Discount   : Rs. %.2f%n",
                    groupDiscount);

            System.out.printf("Taxable Amount   : Rs. %.2f%n",
                    taxableAmount);

            System.out.printf("GST (18%%)        : Rs. %.2f%n", gst);

            System.out.println("-------------------------------");

            System.out.printf("Final Payable    : Rs. %.2f%n",
                    finalAmount);

            System.out.println("===============================");

            System.out.print("\nDo you want another registration? (Y/N): ");
            continueChoice = sc.nextLine().trim();

        } while (continueChoice.equalsIgnoreCase("Y"));

        System.out.println("Thank you for using Workshop Registration!");

        sc.close();
    }
}
