import java.util.Scanner;

public class LargestNumInArray {
    public static void findLargest(int[] numbers) {
        int count = 0;
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers.length; j++) {
                if (numbers[i] >= numbers[j]) {
                    count += 1;
                }
            }
            if (count == numbers.length) {
                System.out.println(numbers[i] + " is the largest number.");
                break;
            }
            count = 0;
        }
    }

    public static void findSmallest(int[] numbers) {
        int count = 0;
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers.length; j++) {
                if (numbers[i] <= numbers[j]) {
                    count += 1;
                }
            }
            if (count == numbers.length) {
                System.out.println(numbers[i] + " is the smallest number.");
                break;
            }
            count = 0;
        }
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

        findLargest(numbers);
        findSmallest(numbers);

        scanner.close();
    }
}
