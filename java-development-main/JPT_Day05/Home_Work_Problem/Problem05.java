//Problem statement: Create Shape with calculateArea(). Derive Circle, Rectangle and Triangle. 
// Override calculateArea() in each child class. Use a Shape reference to invoke each implementation.
package JPT_Day05.Home_Work_Problem;

class Shape{
    double calculateArea(){
        return 0;
    }
}

class Circle extends Shape{
    double radius;
    Circle(double r){
        this.radius = r;
    }
    @Override 
    double calculateArea(){
        return 3.14*radius*radius;
    }
}

class Rectangle extends Shape{
    double length;
    double breadth;
    Rectangle(double l, double b){
        this.length = l;
        this.breadth = b;
    }
    @Override 
    double calculateArea(){
        return length*breadth;
    }
}

class Triangle extends Shape{
    double base;
    double height;
 
    Triangle(double base, double height){
        this.base = base;
        this.height = height;
    }
    @Override 
    double calculateArea(){
        return 0.5*base*height;
    }
}

public class Problem05 {
    public static void main(String arg[]){
        Shape s=new Circle(5.0);        
        System.out.println(s.calculateArea());        
        s=new Rectangle(10.0,5.0);       
        System.out.println(s.calculateArea());        
        s=new Triangle(8.0,6.0);        
        System.out.println(s.calculateArea());
    }
}
