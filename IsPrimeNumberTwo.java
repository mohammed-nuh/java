import java.util.Scanner;

public class IsPrimeNumberTwo {

    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        Boolean IsPrimeNumber = true;

        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) {
                IsPrimeNumber = false;
                break;
            }
        }
        if (IsPrimeNumber == false) {
            System.out.println(num + " is a composite number.");
        } else {
            System.out.println(num + " is a prime number.");
        }

        scanner.close();
    }
}
