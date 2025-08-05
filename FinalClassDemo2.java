/*
 * Variable, Methods and Classes
 * 
 * 
 */

final class Calculator {

    void add(int num1, int num2) {
        int sum = num1 + num2;
        System.out.println("Sum = " + sum);
    }

    void copyright() {
        System.out.println("Created by Aeraf. Copyrighted");
    }
}

class AdvancedCalculator extends Calculator {

    public void copyright() {
        System.out.println("Created by User X. Copyrighted");
    }

}

public class FinalClassDemo2 {
    public static void main(String[] args) {

        final float PI = 3.142f; // CAPS with Snake Case

        final double GST_RATE = 0.18;
        int number = Math.min(10, 20);

        AdvancedCalculator advanceCalculator = new AdvancedCalculator();
        advanceCalculator.add(100, 200);
        advanceCalculator.copyright();
    }

}

/*
 * PASCAL Case - Student, Employee, StudentManager (Used for Class, FileName,
 * Interface)
 * Camel Case - main, getStudentDetails, printDetails, radius, area, total
 * (Variable, Functions, Function Arguments)
 * CAPS with snake case - PI, GST_RATE, EXCHANGE_RATE (constants/final
 * variables)
 * 
 * snake case - get_student_details (Functions, Variables )
 * 
 */