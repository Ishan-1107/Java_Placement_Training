//Accept a students full name, roll number, and marks using Scanner.
package JPT_Day07;

import java.util.Scanner;
public class Problem01 {
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Student full name:");
        String name = sc.nextLine();

        System.out.println("roll number:");
        int rollNO = sc.nextInt();

        System.out.println("Marks: ");
        double marks = sc.nextDouble();

        System.out.println("\nStudent Details:");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNO);
        System.out.println("Marks: " + marks);

        sc.close();

    }
}
