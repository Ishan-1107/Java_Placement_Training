//Create a person class with name and age. extends it with Student and add rollNumber abd branch. use a constructor and display methods.
package JPT_Day05;

class Person{
    String name;
    int age;

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    void display(){
       System.out.println("String: "+  name);
        System.out.println("Age: "+ age);
    }
}

class Student extends Person{
    int rollNumber;
    String branch;

    Student(String name, int age, int rollNumber, String branch){
        super(name, age);
        this.rollNumber = rollNumber;
        this.branch = branch;
    }

    void display(){
        super.display();
        System.out.println("Roll Number: "+  rollNumber);
        System.out.println("Branch: "+ branch);
    }
}

public class Exercise01 {
    public static void main(String arg[]){
        Student stu = new Student("Shubham", 19, 19, "IT");
        stu.display();
    }
}

