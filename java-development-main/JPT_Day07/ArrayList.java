package JPT_Day07;

import java.util.List;

public class ArrayList {
    public static void main(String arg[]){
        List<String> names = new java.util.ArrayList<>();
        names.add("Shubham");
        names.add("Rakshak");
        names.add("Ishan");
        names.add("Shubham");

        System.out.println(names);
        System.out.println("First: "+ names.get(0));
        System.out.println("Size: "+ names.size());

        names.set(1, "Rohit");
        names.remove("Rakshak");
        System.out.println(names);
        System.out.println("Her Shubham? "+ names.contains("Shubham"));
    }
}
