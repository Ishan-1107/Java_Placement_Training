//Create a Product class with three constructors: no-argument, one parameter for name, and two parameters for name and price. Display objects created using each constructor.
package JPT_Day04;

public class Exercise06 {
    public static void main(String[] args) {
        Product p1 = new Product();
        Product p2 = new Product("Wireless Mouse");
        Product p3 = new Product("Mechanical Keyboard", 2499.0);

        p1.display();
        p2.display();
        p3.display();
    }
}

class Product {
    String name;
    double price;

    Product() {
        this.name = "Unknown";
        this.price = 0.0;
    }

    Product(String name) {
        this.name = name;
        this.price = 0.0;
    }

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println("Product: " + name + " | Price: " + price);
    }
}
