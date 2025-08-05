public class MathLib {
    public static void main(String[] args) {
        // Absolute value
        int a = -10;
        // Math m = new Math()
        int absValue = myAbs(a);
        System.out.println("Absolute value of " + a + " is: " + absValue);

        // Square root
        double b = 25.0;
        System.out.println("Square root of " + b + " is: " + Math.sqrt(b));

        // Power
        double base = 2.0;
        double exponent = 3.0;
        System.out.println(base + " raised to the power of " + exponent + " is: " + Math.pow(base, exponent));

        // Random number generation
        double randomValue = Math.random(); // Generates a random number between 0.0 and 1.0
        System.out.println("Random value between 0.0 and 1.0 is: " + randomValue);

        // Maximum and Minimum
        int x = 10;
        int y = 20;
     
        System.out.println("Maximum of " + x + " and " + y + " is: " + Math.max(x, y));
        System.out.println("Minimum of " + x + " and " + y + " is: " + Math.min(x, y));

        // Ceiling and Floor
        double value = 7.25;
        System.out.println("Ceiling of " + value + " is: " + Math.ceil(value));
        System.out.println("Floor of " + value + " is: " + Math.floor(value));
    }

    static int myAbs(int n) {
        // if negative
        if (n < 0) {
            n = n * -1;
        }
        return n;
    }
}