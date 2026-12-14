//Convert String to int safely and handle invaild input

package JPT_Day07;

public class Problem08 {
    public static void main(String[] args) {

        String input = "123";

        try {
            int number = Integer.parseInt(input);
            System.out.println("Converted integer: " + number);
        }
        catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a valid integer.");
        }
    }
}
