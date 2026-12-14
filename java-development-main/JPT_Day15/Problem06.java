package JPT_Day15;
import java.util.*;

class Student {
    private int studentId;
    private String name;
    private String email;
    private String course;

    public Student(int studentId, String name,
                   String email, String course) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }

    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("-------------------------");
    }
}

public class Problem06 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

      
        ArrayList<Student> students = new ArrayList<>();
        HashSet<String> emails = new HashSet<>();
        HashMap<Integer, Student> studentMap = new HashMap<>();
        HashMap<String, Integer> courseCount = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== COURSE ENROLMENT REGISTRY =====");
            System.out.println("1. Add Student");
            System.out.println("2. List All Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Show Total Count");
            System.out.println("5. Course-wise Count");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (studentMap.containsKey(id)) {
                        System.out.println("Student ID already exists!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    if (emails.contains(email)) {
                        System.out.println("Email already exists!");
                        break;
                    }

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    if (name.trim().isEmpty() ||
                        email.trim().isEmpty()) {
                        System.out.println("Name and email cannot be blank!");
                        break;
                    }

                    Student s = new Student(id, name, email, course);

                    students.add(s);
                    emails.add(email);
                    studentMap.put(id, s);

                    courseCount.put(course,
                        courseCount.getOrDefault(course, 0) + 1);

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students found!");
                    } else {
                        for (Student st : students) {
                            st.displayDetails();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to search: ");
                    int searchId = sc.nextInt();

                    Student found = studentMap.get(searchId);

                    if (found != null) {
                        System.out.println("Student Found!");
                        found.displayDetails();
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    System.out.println("Total Students: "
                        + students.size());
                    break;

                case 5:
                    System.out.println("Course-wise Student Count:");

                    if (courseCount.isEmpty()) {
                        System.out.println("No course records found!");
                    } else {
                        for (Map.Entry<String, Integer> entry
                                : courseCount.entrySet()) {

                            System.out.println(
                                entry.getKey() + " : "
                                + entry.getValue());
                        }
                    }
                    break;

                case 6:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
