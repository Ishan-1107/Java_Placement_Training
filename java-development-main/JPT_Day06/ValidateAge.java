package JPT_Day06;

class InvalidAgeException extends java.lang.Exception{
    InvalidAgeException(String message){
        super(message);
    }
}

public class ValidateAge {
    static void verify(int age) throws InvalidAgeException{
        if(age< 10){
            throw new InvalidAgeException("Minimun age is 10.");
        }
        System.out.println("Eligible.");
    }

    public static void main(String arg[]){
        try{
            verify(19);
        }
        catch(InvalidAgeException e){
            System.out.println(e.getMessage());
        }
    }
}
