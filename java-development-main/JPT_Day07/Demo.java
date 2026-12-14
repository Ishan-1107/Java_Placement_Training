package JPT_Day07;

import java.util.List;
import java.util.stream.Collectors;

public class Demo {
    public static void main(String arg[]){
        List<String> names = List.of(
            "Ashish", "Akash", "Aniket", "Asha", "Dev"
        );

        List<String> namesStartingWithA = names.stream()
        .filter(name -> name.startsWith("A"))
        .sorted()
        .collect(Collectors.toList());

    System.out.println(namesStartingWithA);
    }
}
