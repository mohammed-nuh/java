import java.util.Scanner;

public class StaticFunctionsAssignment {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();
        scanner.close();

        System.out.println("Sum = " + MathOperations.add(num1, num2));
        System.out.println("Difference = " + MathOperations.sub(num1, num2));
        System.out.println("Product = " + MathOperations.mul(num1, num2));
        System.out.println("Quotient = " + MathOperations.div(num1, num2));
    }
}

class MathOperations {
    static int add(int a, int b) {
        return a + b;
    }

    static int sub(int a, int b) {
        return a - b;
    }

    static int mul(int a, int b) {
        return a * b;
    }

    static double div(int a, int b) {
        if (b == 0) {
            System.out.println("Any number divided by zero is not defined");
        }
        return (double) a / b;
    }
}
