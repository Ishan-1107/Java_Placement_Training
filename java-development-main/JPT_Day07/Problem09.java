//Compare two String objects using == and .equals() and explain difference.

package JPT_Day07;

public class Problem09 {
    public static void main(String[] args) {

        String name1 = new String("Shubham");
        String name2 = new String("Shubham");

        // Comparing using ==
        if (name1 == name2) {
            System.out.println("Both references are same");
        } else {
            System.out.println("Both references are different");
        }

        // Comparing using .equals()
        if (name1.equals(name2)) {
            System.out.println("Both String contents are same");
        } else {
            System.out.println("Both String contents are different");
        }
    }
}
