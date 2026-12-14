//Create a vehicle parent class with brand and speed. Extend it with Car and Bike classes, each with its own method.Demonstrate inheritance and child-specific methods.
package JPT_Day05;

class Vehicle{
    String brand;
    double speed;

    Vehicle(String brand, double speed){
        this.brand = brand;
        this.speed = speed;
    }

    void display(){
        System.out.println("Brand: "+ brand);
        System.out.println("Speed: "+ speed);
    }
}

class Car extends Vehicle{

    Car(String brand, double speed){
        super(brand, speed);
    }
    void car(){
        super.display();
        System.out.println("Driving Car");
    }

}

class Bike extends Vehicle{

    Bike(String brand, double speed){
        super(brand, speed);
    }


    void bike(){
        super.display();
        System.out.println("Driving Bike");
    }
}

public class Exercise02 {
    public static void main(String arg[]){
         Car c = new Car("Toyota", 120);
        c.display();
        c.car();

        System.out.println();

        Bike b = new Bike("Yamaha", 100);
        b.display();
        b.bike();
    }
}
