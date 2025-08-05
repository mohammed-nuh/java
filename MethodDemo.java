/*
 * Two types of Methods
 * 1. System Defined - These are predefined in Java Lang. Ex - print(), println(), nextInt()
 * 2. User Defined - These are functions that you'll define
 */
public class MethodDemo {

    public static void main(String[] args) {
        int i = 10;
        int j = 20;
        int total = add(i, j); // call add() function
        System.out.println("Sum = " + total);
        greet("Manoj"); // call greet() function
    }

    public static int add(int i, int j) {
        // int sum = i + j;
        // return sum;
        return i + j;
    }

    public static void greet(String name) {
        System.out.println("Hi " + name);
    }

}