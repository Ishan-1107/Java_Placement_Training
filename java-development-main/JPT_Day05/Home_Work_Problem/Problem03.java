//Problem statement: Create Employee with ID, name and basic salary.
//  Provide a default and parameterized constructor. Overload calculateSalary() to return basic salary and basic salary plus a supplied bonus.
package JPT_Day05.Home_Work_Problem;

class Employee{
    int id;
    String name;
    double salary;

    Employee(){
         this(0,"Not Assigned",0);
    }
     
    Employee(int id, String n, double s){
        this.id = id;
        name = n;
        salary = s;
    }

    double calculateSalary(){
        return salary;

    }


    double calculateSalary( double bonus){
        return salary+bonus;

    }

    void display() {       
         System.out.println("id:"+id+"\n"+"Name:"+name);   
    }
}

public class Problem03 {
    public static void main(String arg[]){
        Employee e = new Employee(101, "Shubham", 40000.0);
        e.display();        
        System.out.println("Basic Salary: "+e.calculateSalary());        
        System.out.println("Basic Salary plus a supplied bonus: "+e.calculateSalary(5000));
    }
}
