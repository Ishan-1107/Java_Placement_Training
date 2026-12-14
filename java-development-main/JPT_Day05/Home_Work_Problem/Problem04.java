//Problem statement: Create Vehicle with brand and speed. Derive Car with seats and Bike with engineCC.
//  Override displayDetails() in both child classes and display common and specialized details.
package JPT_Day05.Home_Work_Problem;

class Vehicle{
    String brand ;
    double speed;

    Vehicle(String brand,double speed) {        
        this.brand=brand; 
        this.speed=speed;   
    }

    void displayDetails(){
        System.out.println("Brand: "+ brand);
        System.out.println("Speed: "+ speed);
    }
}

class Car extends Vehicle{
    int seats;
    Car(String brand,double speed, int seats){
        super(brand, speed);
        this.seats = seats;
    }
    @Override 
    void displayDetails(){
        super.displayDetails();
        System.out.println("no. of seats: "+ seats);
    }
}

class Bike extends Vehicle{
    int engineCC;
    Bike(String brand, double speed, int engineCC){
        super(brand, speed);
        this.engineCC = engineCC;
    }
    @Override 
     void displayDetails(){
        super.displayDetails();
        System.out.println("engineCC: "+ engineCC);
    }
}

public class Problem04 {
    public static void main(String arg[]){
        Vehicle v1=new Car("Toyota",180,5);        
        Vehicle v2=new Bike("Honda",120,1500);       
        v1.displayDetails(); v2.displayDetails();
    }
}
