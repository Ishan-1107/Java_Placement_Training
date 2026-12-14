//Use a static block to initialize the configuration message
package JPT_Day07;

class Message {
    static String config;
    static{
        config = "Welcome to our restaurant";  
        System.out.println(config);
    }
    {
         System.out.println("1. tea");
    }
    {
        System.out.println("2. coffe");
    }
    Message(){
        System.out.println("3. Poha");
    }
}

public class Problem04 {
    public static void main(String arg[]){
        new Message();  
    }
}
