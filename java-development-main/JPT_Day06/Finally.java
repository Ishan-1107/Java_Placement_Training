package JPT_Day06;

public class Finally {
    public static void main(String arg[]){
        try{
            System.out.println("Opening operation");
            int answer = 10 / 2;
            System.out.println(answer);
        } catch(ArithmeticException e){
            System.out.println("Calculation failed");
        }
        finally{
            System.out.println("Cleanup step");
        }
    }
}
