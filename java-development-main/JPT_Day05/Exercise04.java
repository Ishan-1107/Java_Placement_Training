//Create a parent class with a parameterized constructor and a dispay() method. Extend it and use Super(..) and Super.display() from the child class.
package JPT_Day05;

class Teacher{
    String name;
    String branch;

    Teacher(String name, String branch){
        this.name = name;
        this.branch = branch;
    }

    void display(){
        System.out.println("Name: "+ name);
        System.out.println("Branch: "+ branch);
    }

}

class Student extends Teacher{
    String studentName;
    int rollNumber;

    Student(String name, String branch, String studentName, int rollNumber){
        super(name, branch);
        this.studentName = studentName;
        this.rollNumber = rollNumber;
    }
    
    void display(){
        super.display();
        System.out.println("Student Name: "+ studentName);
        System.out.println("Roll Number: "+ rollNumber);
    }
}

public class Exercise04 {
    public static void main(String arg[]){
        Student stu = new Student("Priya", "IT", "Shubham", 19);
        stu.display();
    }
}
