//Create a calculator class with overloaded add() method for two integer, three integers and two double values.

package JPT_Day05;

class Calculator{
    int add(int num1, int num2){
        return num1+num2;
    }

    int add(int num1, int num2, int num3){
        return num1+num2+num3;
    }

    double add(double num1, double num2){
        return num1+num2;
    }

}

public class Exercise05{
    public static void main(String arg[]){
        Calculator cal = new Calculator();
        System.out.println("Sum of two integers: " + cal.add(5, 8));

        System.out.println("Sum of three integers: " + cal.add(5, 8, 10));

        System.out.println("Sum of two double values: " + cal.add(5.5, 8.5));
    }
}
