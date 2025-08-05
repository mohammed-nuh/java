import java.util.Scanner;

public class SumOfPosNum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num, sum = 0;
        do {
            System.out.print("Enter a positive number (negative number to stop): ");
            num = scanner.nextInt();

            if (num > 0) {
                sum += num;
                System.out.println("Running total: " + sum + "\n");
            }
        } while (num > 0);

        scanner.close();
    }
}
