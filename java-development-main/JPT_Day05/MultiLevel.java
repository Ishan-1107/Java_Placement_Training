package JPT_Day05;

public class MultiLevel {
    public static void main(String arg[]){
        Puppy obj = new Puppy();

        System.out.println("Species: " + obj.species);
        System.out.println("Breed: " + obj.breed);
        System.out.println("Age: " + obj.ageInMonths);

        obj.eat();
        obj.bark();
        obj.weep();
    }
}

class Animal{
    String species = "Canine";

    void eat(){
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal{
    String breed = "Labrador";

    void bark(){
        System.out.println("Dog is barking");
    }
}

class Puppy extends Dog{
    int ageInMonths = 3;

    void weep(){
        System.out.println("Puppy is weeping");
    }
}