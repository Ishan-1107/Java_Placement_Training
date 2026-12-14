//Write a method that declares IOException using throws. in the caller,
//handle it with try-catch. You may simulate the exception with a method that throws new IOException
package JPT_Day06;
import java.io.IOException;

class Mobile{
    String answer;
    String scamer;

    public void caller(String answer, String scamer) throws IOException{
        if (scamer.equals(answer)) {
            throw new IOException("Declined the call");
        } else {
            System.out.println("Answer the call");
        }
    }
}

public class Problem03 {
    public static void main(String arg[]){
        Mobile m = new Mobile();
        try{
            m.caller("yes", "no");
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
