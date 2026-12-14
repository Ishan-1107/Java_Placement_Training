package JPT_Day15;

public class Problem05 {
    public static void main(String[] arg){
        Student s = new Student("Shubham", "abc@gmail.com",
                        "9876543210", 101, "Java");

        System.out.println(s.getName());
        System.out.println(s.getStudentId());
        System.out.println(s.getEnrolledCourse());
    }
}

class Person{
    private String name;
    private String email;
    private String phone_no;

    Person(String s, String e, String p){
        this.name = s;
        this.email = e;
        this.phone_no = p;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public String getPhoneNo(){
        return phone_no;
    }
}

class Student extends Person {
    private int studentId;
    private String enrolledCourse;

    public Student(String name, String email, String phone_no,
                   int studentId, String enrolledCourse) {

        super(name, email, phone_no);
        this.studentId = studentId;
        this.enrolledCourse = enrolledCourse;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getEnrolledCourse() {
        return enrolledCourse;
    }
}

class Trainer extends Person {
    private int trainerId;
    private String specialization;

    public Trainer(String name, String email, String phone_no, int trainerId, String specialization) {
        super(name, email, phone_no);
        this.trainerId = trainerId;
        this.specialization = specialization;
    }

    public int getTrainerId() {
        return trainerId;
    }

    public String getSpecialization() {
        return specialization;
    }
}