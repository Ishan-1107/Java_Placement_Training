//Demonstrate the use of static block , instance block and constructor execution order.
package JPT_Day07;

class Block{
    static {
        System.out.println("1. Static block");
    }
    {
        System.out.println("2. Instance block");
    }

    Block(){
        System.out.println("3. Constructor");
    }
}

public class Problem05 {
    public static void main(String arg[]){
        new Block();
    }
}
