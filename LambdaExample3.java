import java.util.ArrayList;
import java.util.List;

public class LambdaExample3 {
    public static void main(String[] args) {
        List<String> students = new ArrayList<>();
        students.add("Alice");
        students.add("Bob");
        students.add("Charlie");

        // Using Lambda Expression to iterate over the list
        students.forEach(student -> System.out.println(student));
        // for (String student : students) {
        // System.out.println(student);
        // }
    }
}