package JPT_Day06;

public class ParseUserInput {
    public static void main(String arg[]){
        String input = "12A";
        try{
            int number = Integer.parseInt(input);
            System.out.println(number);
        } catch(NumberFormatException e){
            System.out.println("Pleasr provide digits only.");
        } finally{
            System.out.println("Input Proccesing finished.");
        }
    }
}
