
import java.util.Scanner;

public class AddNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number.");
        int n1 = scanner.nextInt();

        System.out.print("Enter second number.");
        int n2 = scanner.nextInt();

        int sum = n1 + n2;
        System.out.println("Sum = " + sum);

        scanner.close();
    }

}
