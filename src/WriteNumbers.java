import java.io.FileWriter;
import java.io.IOException;

public class WriteNumbers {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("numbers.txt");

            for (int i = 1; i <= 20; i++) {
                writer.write(i + "\n"); // write number and go to new line
            }

            writer.close();
            System.out.println("Numbers written to file!");
        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }
}
