//Problem statement: Create Attendance interface with markAttendance() and displayAttendance(). Implement it in FullTimeEmployee (count days) and PartTimeEmployee (add four hours per attendance). Use interface references.
package JPT_Day05.Home_Work_Problem;

interface Attendance {
    void markAttendance();
    void displayAttendance();
}

class FullTimeEmployee implements Attendance {
    int days;

    public void markAttendance() {
        days++;
    }

    public void displayAttendance() {
        System.out.println("Days present: " + days);
    }
}

class PartTimeEmployee implements Attendance {
    int hours;

    public void markAttendance() {
        hours += 4;
    }

    public void displayAttendance() {
        System.out.println("Hours worked: " + hours);
    }
}

public class Problem09 {
    public static void main(String[] args) {

        Attendance a = new FullTimeEmployee();
        Attendance b = new PartTimeEmployee();

        a.markAttendance();
        a.markAttendance();

        b.markAttendance();
        b.markAttendance();

        a.displayAttendance();
        b.displayAttendance();
    }
}

