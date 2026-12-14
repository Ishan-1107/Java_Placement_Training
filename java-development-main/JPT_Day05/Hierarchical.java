package JPT_Day05;

public class Hierarchical {
    public static void main(String arg[]){
       Circle obj1 = new Circle();
       obj1.drawCircle();

       Rectangle obj2 = new Rectangle();
       obj2.drawRectangle();

    }
}

class Shape{
    void describe(){
        System.out.println("I am a shape");

    }
}

class Circle extends Shape{
    void drawCircle(){
        System.out.println("Drawing Circle");
    }
}

class Rectangle extends Shape{
    void drawRectangle(){
        System.out.println("Drawing Rectangle");
    }
}

    