package JPT_Day07;

import java.util.Scanner;

public class UserInputDemo {
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter full name: ");
        String name = sc.nextLine();
        System.out.println("Enter age: ");
        int age = sc.nextInt();
        System.out.println("Enter percentage: ");
        double percentage = sc.nextDouble();

        System.out.println("Name: "+ name);
        System.out.println("Age: "+ age);
        System.out.println("Percentage: "+ percentage);
        sc.close();
    }
    
}
