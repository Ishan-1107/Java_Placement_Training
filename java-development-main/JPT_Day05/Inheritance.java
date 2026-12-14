package JPT_Day05;

public class Inheritance {
    public static void main(String arg[]){
        int res = 0;
        Demo2 obj1 = new Demo2();
        res = obj1.num2;

        int res1 = 0;
        Demo obj2 = new Demo();
        res1 = obj2.num2;
    }
}

/* class Demo{
    int num1 = 10;
    int num2 = 20;

    void display(){
        System.out.println("inside display");
    }

    void fun(){
        System.out.println("inside fun");
    }

} 

class Demo2{
    int num3= 30;
    int num4 = 40;

    void display2(){
        System.out.println("inside display 2");
    }

    void fun2(){
        System.out.println("inside fun 2");
    }

}  */

class Demo{
    int num1 = 10;
    protected int num2 = 20;

    void display(){
        System.out.println("inside display");
    }

    void fun(){
        System.out.println("inside fun");
    }

} 

class Demo2 extends Demo{
    int num3= 30;
    int num4 = 40;

    void display2(){
        System.out.println("inside display 2");
    }

    void fun2(){
        System.out.println("inside fun 2");
    }

} 