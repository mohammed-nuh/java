import java.util.Scanner;

public class ExceptionHandlingAssignment {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1, num2;
        while (true) {
            try {
                System.out.print("Enter first number: ");
                num1 = scanner.nextInt();
                if (num1 < 0) {
                    throw new IllegalArgumentException("Please enter a positive numerator.");
                }
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Exception Caught: " + e.getMessage());
            }
        }

        while (true) {
            try {
                System.out.print("Enter second number: ");
                num2 = scanner.nextInt();
                if (num2 < 0) {
                    throw new IllegalArgumentException("Please enter a positive denominator.");
                }
                int result = num1 / num2;
                System.out.println("Result = " + result);
                break;
            } catch (ArithmeticException e) {
                System.out.println("Division by zero is not allowed");
            } catch (IllegalArgumentException e) {
                System.out.println("Exception Caught: " + e.getMessage());
            }
        }

        scanner.close();
    }
}

// System.out.print("Enter first number: ");
// num1 = scanner.nextInt();
// if (num1 > 0) {
// break;
// } else {
// System.out.println("Please enter a positive numerator.");
// }
