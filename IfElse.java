import java.util.Scanner;

public class IfElse {
    public static void main(String[] args) {
        int num;
        System.out.print("Enter a number: ");
        Scanner scanner = new Scanner(System.in);

        num = scanner.nextInt();

        int remainder = num % 2;
        if (remainder == 0) {
            System.out.println("Number is even ");
        } else {
            System.out.println("Number is odd ");
        }
        scanner.close();
    }
}