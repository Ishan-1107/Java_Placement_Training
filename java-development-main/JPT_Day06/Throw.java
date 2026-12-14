package JPT_Day06;

public class Throw {
    public static void main(String arg[]){
        int age = 15;
        if(age<10){
            throw new java.lang.IllegalArgumentException("Age must be 10 or above:");
        }
        
    }
}
