import java.util.Scanner;

public class TablesUsingFunction {
    public static void printMultiplicationTable(int num) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + num * i);
        }
    }

    public static void main(String[] args) {
        System.out.print("Enter a number for which you need tables: ");
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        printMultiplicationTable(num);
        scanner.close();
    }
}
