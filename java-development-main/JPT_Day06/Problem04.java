//Student marks validation - Create a custom InvalidMarksException. Accept marks from 0 to 100; reject values
//outside the range and display a clear message.
package JPT_Day06;
import java.lang.Exception;
class InvalidMarksException extends Exception{
    public InvalidMarksException(String message){
        super(message);
    }
}

class Student{
    double marks;
    public void subject(double marks) throws InvalidMarksException{
        if (marks>=0 && marks<=100){
           System.out.println("Marks accepted: " + marks);
        } else {
            throw new InvalidMarksException("Invalid marks! Enter marks between 0 and 100.");
        }
    }
}

public class Problem04 {
    public static void main(String arg[]){
        Student s = new Student();
        try{
            s.subject(10);
        } catch(InvalidMarksException e){
            System.out.println("Marks is invalid");
        }
    }
}
