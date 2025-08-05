public class StaticDemo {
    public static void main(String[] args) {
        int n = 5;

        // Static functions - functions that belong to class
        // Instance functions - functions that belong to object/instance of the class
        int square = MathUtils.square(n);
        int cube = MathUtils.cube(n);

        System.out.println("Square of " + n + " = " + square);
        System.out.println("Cube of " + n + " = " + cube);

        int x = 10;
        int y = 20;
        int total1 = MathUtils.add(x, y);
        int total2 = MathUtils.add(10, 20, 30); // int literals
        double total3 = MathUtils.add(10.5, 20.9); // double literal

        System.out.println(total1);
        System.out.println(total2);
        System.out.println(total3);
    }
}

class MathUtils {

    static int square(int n) {
        return n * n;
    }

    static int cube(int n) {
        return n * n * n;
    }

    // Method overloading - Methods with the same name but different type(s) or
    // number of params

    static int add(int x, int y) {
        return x + y;
    }

    static int add(int x, int y, int z) {
        return x + y + z;
    }

    static double add(double x, double y) {
        return x + y;
    }

}