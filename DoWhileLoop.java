import java.util.Scanner;

public class DoWhileLoop {
    
    public static void main(String[] args) {
        
        // 1. condition is checked at the end
        // 2. loop will execute at least once
        // 3. Semicolon must at the end
        int n;
        Scanner scanner;
        
        scanner = new Scanner(System.in);

        System.out.println("**** Square Calculation Program ****");



        do {
            System.out.println("Enter a number. Enter 0 to quit the program");
            n = scanner.nextInt();

            if(n!=0) {
                System.out.println("Square of " + n + " = " + n * n);
            }
        } while (n!=0);

        scanner.close();
    }
}