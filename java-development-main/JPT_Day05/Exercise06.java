//Create overloaded area() methods for square, rectangle and circle. use suitable parameter list and return types.
package JPT_Day05;

class Area{
    double area(double side){
        return side*side;
    }

    double area(double length, double breadth){
        return length*breadth;
    }

    double area(int  radius){
        return 3.14*radius*radius;
    }
}

public class Exercise06 {
    public static void main(String main[]){
        Area a = new Area();
        System.out.println("Area of Square: "+ a.area(5.5));
        System.out.println("Area of Rectangle: "+ a.area(5.0, 6.0));
        System.out.println("Area of Circle: "+ a.area(5));

    }
}
