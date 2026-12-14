//Write text to a file and read it back
package JPT_Day07;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Problem10 {
    public static void main(String[] args) {

        try {
            // Writing text to a file
            FileWriter writer = new FileWriter("student.txt");

            writer.write("Hello Shubham!");
            writer.write("\nWelcome to Java File Handling.");

            writer.close();

            System.out.println("Data written successfully.");

            // Reading text from a file
            FileReader reader = new FileReader("student.txt");

            int character;

            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}