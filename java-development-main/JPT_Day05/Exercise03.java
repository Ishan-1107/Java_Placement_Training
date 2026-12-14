//Create person -> Employee -> Manager classes. Store common and specialization information and display all details.
package JPT_Day05;

class Person{
    String name;
    int age;

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    void display(){
        System.out.println("Name: "+  name);
        System.out.println("Age: "+ age);
    }
}

class Employee extends Person{
    String employeeId;
    String department;

    Employee(String name, int age, String employeeId, String department){
        super(name, age);
        this.employeeId = employeeId;
        this.department = department;
    }

    void display(){
        super.display();
        System.out.println("Employee ID: "+  employeeId);
        System.out.println("Department: "+ department);
    }
}

class Manager extends Employee{
    String managerId;
    String team;

    Manager(String name, int age, String employeeId, String department, String managerId, String team){
        super(name, age, employeeId, department);
        this.managerId = managerId;
        this.team = team;
    }

    void display(){
        super.display();
        System.out.println("Manager ID: "+  managerId);
        System.out.println("Team: "+ team);
    }
}
public class Exercise03 {
    public static void main(String arg[]){
        Manager mgr = new Manager("Shubham", 19, "E123", "IT", "M456", "Development");
        mgr.display();
    }
}
