package JPT_Day07;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {
    public static void main(String arg[]){
        Map<Integer, String> students = new HashMap<>();

        students.put(101, "Asha");
        students.put(102, "Shubham");
        students.put(103, "Ishan");
        students.put(102, "Rakshak");

        System.out.println(students.get(101));
        System.out.println(students.containsKey(103));
        System.out.println(students.size());
 
       

        for(Map.Entry<Integer, String> entry : students.entrySet()){
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
