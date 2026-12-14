package JPT_Day05;

public class SuperKeyword {
    public static void main(String arg[]){
        Derived obj = new Derived(10, 20);
        obj.display();
    }
}

class Base{
    Base(){
        System.out.println("Inside Base Default Constructor");
    }

    Base(int x, int y){
        System.out.println("Inside Base Parameterized Constructor");
    }

    void display(){
        System.out.println("Inside Display");
    }
}

class Derived extends Base{
    Derived(){
        System.out.println("Inside Derived Default Constructor");
    }

    Derived(int x, int y){
        super(x, y);
        System.out.println("Inside Derived Parameterized Constructor");
    }

    void display(){
        super.display();
        System.out.println("Inside Derived Display");
    }
}