//Create a static collegeName and an instance studentName; create three objects and demonatrate shared vs individual values.
package JPT_Day07;

class College{
    static String collegeName = "Saraswati College";
    String studentName ;

    College(String s){
        this.studentName = s;
    }

    static void showCollege(){
        System.out.println(collegeName);
    }
}

public class Problem03 {
    public static void main(String[] args) {
        College.showCollege();
        College s1 = new College("Shubham");
        College s2 = new College("Ishan");
        College s3 = new College("Mayur");
        System.out.println(s1.studentName);
        System.out.println(s2.studentName);
        System.out.println(s3.studentName);
    }
}
