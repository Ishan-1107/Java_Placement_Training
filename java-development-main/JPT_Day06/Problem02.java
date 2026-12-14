//Positive number validator - Create a method that accepts a number and throws IllegalArgumentException if the number is zero or negative.
package JPT_Day06;

public class Problem02 {

    static void checkNumber(int num) {
        if (num <= 0) {
            throw new java.lang.IllegalArgumentException(
                "Number must be positive"
            );
        }

        System.out.println("Valid Number: " + num);
    }

    public static void main(String[] args) {
        try {
            checkNumber(0);
        } catch (java.lang.IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}