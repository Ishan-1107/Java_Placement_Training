package JPT_Day05;

public class MethodOverriding {
    public static void main(String arg[]){
        Derived obj = new Derived();
        obj.display();
    }
}

class Base{
    void display(){
        System.out.println("Inside base display");
    }
}

class Derived extends Base{
    @Override 
        void display(){
            System.out.println("Inside derived display");
        }
}