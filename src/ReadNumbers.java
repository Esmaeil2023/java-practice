import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadNumbers {
    public static void main(String[] args) {
        try {
            File file = new File("numbers.txt");
            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String line = sc.nextLine(); // read one line as text
                int num = Integer.parseInt(line); // convert to number
                if (num % 2 == 0) { // check even
                    System.out.println("Read: " + num);
                }
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        }
    }
}
