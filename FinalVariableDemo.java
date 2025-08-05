class Circle {
    // Define a final static variable for PI
    public static final double PI = 3.14159;

    // Method to calculate area of the circle
    public double calculateArea(double radius) {
        return PI * radius * radius;
    }
}

// Testing the Circle class
public class FinalVariableDemo {
    public static void main(String[] args) {
        Circle circle = new Circle();

        double radius = 5.0; // Example radius
        double area = circle.calculateArea(radius);

        System.out.println("The area of a circle with radius " + radius + " is: " + area);
    }
}