import java.io.File;
import java.io.IOException;

public class FileCreateExample {
    public static void main(String[] args) {
        File file;

        try {
            file = new File("C:\\code\\aeraf.txt");

            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred while creating the file.");
            e.printStackTrace();
        } finally {
            file = null; // clean up
        }
    }
}