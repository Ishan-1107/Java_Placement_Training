package JPT_Day07;

class Student{
    static String instiitude = "The Tech Forge Academy";
    int rollNo;

    Student(int rollNo){
        this.rollNo = rollNo;
    }

    static void showInstitute(){
        System.out.println( instiitude);
    }
}
public class StaticDemo {
    public static void main(String arg[]){
    Student.showInstitute();
    Student a = new Student(101);
    Student b = new Student(102);
    a.rollNo = 30;
    System.out.println(a.rollNo);
    System.out.println(b.rollNo);
    a.instiitude = "XYZ";
    System.out.println(a.instiitude);
    System.out.println(b.instiitude);
    }
}
