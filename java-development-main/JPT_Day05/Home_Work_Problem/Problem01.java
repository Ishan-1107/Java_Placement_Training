//Problem statement: Create a Student class with roll number, name and marks in three subjects. 
// Add methods to set details, calculate total, calculate percentage and display the student's information. Create two Student objects.
package JPT_Day05.Home_Work_Problem;

class Student{
    int rollNumber;
    String name;
    double m1, m2, m3;

    void setDetail(String n,int r,double a, double b, double c){
        rollNumber = r;
        name = n;
        m1 = a;
        m2 = b;
        m3 = c;
    }

    double total(){
        return m1+m2+m3;
    }

    double percentage(){
        return (total()/3);
    }

    void display(){
        System.out.println("Name: "+ name);
        System.out.println("Roll Number: "+ rollNumber);
        System.out.println("Total "+ total());
        System.out.println("Percentage: "+ percentage());

    }
}

public class Problem01 {
    public static void main(String arg[]){
        Student s1 = new Student();
        Student s2 = new Student();
        s1.setDetail("Shubham", 19, 89.0, 57.0, 95.0);
        s2.setDetail("Ishan", 20, 99.0, 95.0, 90.0);

        s1.display();
        s2.display();
    }
}
