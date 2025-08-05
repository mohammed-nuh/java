import java.util.Scanner;

public class IfElseIf {
    public static void main(String[] args) {
        int weekDay;
        System.out.print("Enter the weekday number: ");
        Scanner scanner = new Scanner(System.in);

        weekDay = scanner.nextInt();
        scanner.close();

        if (weekDay == 1) {
            System.out.println("Today is Sunday");
        } else if (weekDay == 2) {
            System.out.println("Today is Monday");
        } else if (weekDay == 3) {
            System.out.println("Today is Tuesday");
        } else if (weekDay == 4) {
            System.out.println("Today is Wednesday");
        } else if (weekDay == 5) {
            System.out.println("Today is Thursday");
        } else if (weekDay == 6) {
            System.out.println("Today is Friday");
        } else if (weekDay == 7) {
            System.out.println("Today is Saturday");
        } else {
            System.out.println("You have entered an invalid value");
        }
    }
}