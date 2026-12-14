package JPT_Day07;

class Demo{
    static {
        System.out.println("1. Static block");
    }
    {
        System.out.println("2. Instance block");
    }

    Demo(){
        System.out.println("3. Constructor");
    }
}

public class InstanceInitilizerBlockAndOrder {
    public static void main(String arg[]){
        System.out.println("Main starts");
        new Demo();
    }
}
