public class MethodOverloading {
    public static void main(String[] args) {
        System.out.println(Calculator.add(1, 2));
        System.out.println(Calculator.add(1, 2, 3));
        System.out.println(Calculator.add(1.0, 2.0));
    }
}

class Calculator {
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
