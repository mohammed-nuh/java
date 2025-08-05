import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num1 = scanner.nextInt();

        if (num1 <= 0) {
            System.out.println("Enter number greater than 0.");
        } else if (num1 % 2 == 0) {
            System.out.println(num1 + " is an even number");
        } else {
            System.out.println(num1 + " is an odd number");
        }

        scanner.close();
    }

}
