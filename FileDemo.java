import java.io.*;
import java.nio.BufferUnderflowException;

public class FileDemo {

    public static final String FILE_NAME = "log-19-nov.txt";

    public static void main(String[] args) {

        writeToFile();
        readFromFile();

    }

    public static void writeToFile() {
        try {
            FileWriter fileWriter = new FileWriter(FILE_NAME);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            bufferedWriter.write("USER JOHN_123 LOGGED IN; TIME 08:13PM");
            bufferedWriter.newLine();
            bufferedWriter.write("USER JOHN_123 ACCESSED ADMIN PORTAL");
            bufferedWriter.newLine();
            bufferedWriter.close();
            fileWriter.close();
        } catch (IOException e) {
            System.out.println("Some error occured while writing to the file " + e.getMessage());
        }
    }

    public static void readFromFile() {
        try {
            FileReader fileReader = new FileReader(FILE_NAME);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
            bufferedReader.close();
            fileReader.close();

        } catch (IOException e) {
            System.out.println("Some error occured while reading from the file " + e.getMessage());
        }

    }
}