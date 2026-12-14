package JPT_Day06;

public class MultipleCatch {
    public static void main(String arg[]){
        try{
            int [] values = {10,20};
            System.out.println(values[5]);
        } catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid array position.");
        } catch(ExceptionInInitializerError e){
            System.out.println("some other problem occured");
        }
    }

}
