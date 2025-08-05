@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);
}

public class LambdaExample2 {
    public static void main(String[] args) {
        // Using Lambda Expression with multiple statements
        // MathOperation multiply = (a, b) -> {
        // int product = a * b;
        // System.out.println("Multiplying " + a + " and " + b);
        // return product;
        // };

        MathOperation multiply2 = (a, b) -> {
            return a * b;
        };

        System.out.println("Result: " + multiply2.operate(4, 5)); // Output: Result: 20
    }
}