import java.io.FileNotFoundException;
import java.io.FileReader;

public class ExceptionChecked {

    public static void main(String[] args) {
        String fileName = "myFile.txt";
        try {
            readFile(fileName);
        } catch (FileNotFoundException e) {
            System.out.println("Error reading the file. It doesn't exist.");
        }
        System.out.println("====== After reading file ========");
        // func1();
    }

    public static void readFile(String fileName) throws FileNotFoundException {
        FileReader reader = new FileReader(fileName);
    }

}