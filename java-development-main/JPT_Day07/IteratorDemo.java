package JPT_Day07;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
public class IteratorDemo {
    public static void main(String arg[]){
        List<String> names = new ArrayList<>();
        names.add("Asha");
        names.add("Rahul");

        Iterator<String> iterator = names.iterator();
        while(iterator.hasNext()){
            String name = iterator.next();
            System.out.println(names);
        }
    }
}
