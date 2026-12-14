//Create a Person class with name and age. Use constructor parameters with the same names as fields and initialize them using this.
package JPT_Day04;

public class Exercise07 {
    public static void main(String[] args) {
        Person p1 = new Person("Rohit", 20);
        Person p2 = new Person("Shubham", 21);

        p1.display();
        p2.display();
    }
}

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name + " | Age: " + age);
    }
}

