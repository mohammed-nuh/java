import java.util.Scanner;

public class GreaterNum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        scanner.close();

        String result = (num1 == num2) ? "Both are equal"
                : (num1 > num2) ? "The greater number is: " + num1
                        : "The greater number is: " + num2;

        System.out.println(result);
    }
}