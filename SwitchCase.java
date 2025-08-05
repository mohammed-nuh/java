import java.util.Scanner;

public class SwitchCase {

    public static void main(String[] args) {
        int weekDay;
        System.out.print("Enter the weekday number: ");
        Scanner scanner = new Scanner(System.in);

        weekDay = scanner.nextInt();

        switch (weekDay) {
            case 1: // if weekDay == 1
                System.out.println("Today is Sunday");
                break;
            case 2:
                System.out.println("Today is Monday");
                break;
            case 3:
                System.out.println("Today is Tuesday");
                break;
            case 4:
                System.out.println("Today is Wednesday");
                break;
            case 5:
                System.out.println("Today is Thursday");
                break;
            case 6:
                System.out.println("Today is Friday");
                break;
            case 7:
                System.out.println("Today is Saturday");
                break;
            default:
                System.out.println("You have entered an invalid value");
                break;
        }

        scanner.close();
    }
}