package JPT_Day05;

public class Overriding {
    public static void main(String arg[]){
        Animal a1 = new Dog();
        Animal a2 = new Cat();
        a1.sound();
        a2.sound(); 
    }
}

class Animal{
    void sound(){
        System.out.println("Animal sound");
    }
}

class Dog extends Animal{
    @Override 
        void sound(){
            System.out.println("Dog barks");
        }
}

class Cat extends Animal{
    @Override 
        void sound(){
            System.out.println("Cat meowe");
        }
}

