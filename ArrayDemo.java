/*
 * Array is a variable that stores multiple values of same kind
 * An array of numbers will store multiple numbers
 * An array of string will store multiple string values
 */

public class ArrayDemo {

    public static void main(String[] args) {

        // int[] num = new int[5];

        int[] numbers = { 80, 76, 55, 94, 99, 90 };
        int len = numbers.length;
        numbers[2] = 85; // overridden the value

        int sum = 0;

        // for loop
        for (int i = 0; i < len; i++) {
            sum = sum + numbers[i];
            System.out.print(numbers[i] + " ");
        }

        // for each loop
        sum = 0;
        for (int number : numbers) {
            sum += number;
            System.out.print(number + " ");
        }

        System.out.println("Sum = " + sum);
    }

}