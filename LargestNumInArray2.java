import java.util.Scanner;

public class LargestNumInArray2 {
    public static int findLargest(int[] numbers) {
        int largestNum = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > largestNum) {
                largestNum = numbers[i];
            }
        }
        return largestNum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter length of array: ");
        int n = scanner.nextInt();

        int[] numbers = new int[n];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter: ");
            numbers[i] = scanner.nextInt();
        }

        System.out.print("Array: ");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println("");

        System.out.println("Largest Number: "+ findLargest(numbers));

        scanner.close();
    }
}
