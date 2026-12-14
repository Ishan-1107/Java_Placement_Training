//Create an enum for order status and print all values

package JPT_Day07;

enum OrderStatus {
    NEW, PAID, SHIPPED, CANCELLED
}

public class Problem07 {
    public static void main(String[] args) {

        for (OrderStatus status : OrderStatus.values()) {
            System.out.println(status);
        }
    }
}
