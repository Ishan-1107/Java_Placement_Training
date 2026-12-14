//Write a varargs method that return theee sum of any number of integer
package JPT_Day07;

class Addition{
    static int calculateSum(int... numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum = sum + number;
        }
        return sum;
    }
}
public class Problem06 {
    public static void main(String[] args) {
        Addition add = new Addition();
        System.out.println(add.calculateSum(10, 20, 30));
    }
}
