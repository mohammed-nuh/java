import java.util.Scanner;

public class TernaryOperator {
    public static void main(String[] args){
        System.out.print("Enter your percentage: ");
        Scanner scanner = new Scanner(System.in);
        float perc = scanner.nextFloat();
        scanner.close();
        
        String result = (perc > 40) ? "passed" : "failed";
        System.out.println("You "+ result);
    }
}
