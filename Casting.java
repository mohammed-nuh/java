public class Casting {
    public static void main(String[] args) {

        // Widening Casting
        // int myInt = 9;
        // double myDouble = myInt;

        // System.out.println(myInt);
        // System.out.println(myDouble);

        // // Narrowing Casting
        // double myDouble = 9.78;
        // int myInt = (int) myDouble; // Manual casting: double to int

        // System.out.println(myDouble); // Outputs 9.78
        // System.out.println(myInt); // Outputs 9

        // Real Life Example
        int userScore = 360;
        int maxScore = 400;

        float percentage = ((float) userScore / maxScore) * 100;
        System.out.println(percentage);

    }
}