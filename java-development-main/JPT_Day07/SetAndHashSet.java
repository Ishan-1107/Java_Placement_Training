package JPT_Day07;
import java.util.HashSet;
import java.util.Set;

public class SetAndHashSet {
    public static void main(String arg[]){
        Set<String> courses = new HashSet<>();
        System.out.println(courses.add("Java"));
        System.out.println(courses.add("Python"));
        System.out.println(courses.add("Java"));

        System.out.println("Set: "+ courses);
        System.out.println("Contains Java? "+ courses.contains("Java"));
        System.out.println("Cunt: "+ courses.size());
    }
}
