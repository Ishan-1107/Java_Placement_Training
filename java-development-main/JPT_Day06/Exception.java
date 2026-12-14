package JPT_Day06;

public class Exception {
    public static void main(String arg[]){
        try{
            int result = 10/0;
            System.out.println(result);
        }catch(ArithmeticException e){
            System.out.println("Cannot divide by zero");
        }
        System.out.println("Program Continue");
    }
}
