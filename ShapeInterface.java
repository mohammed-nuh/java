interface Shape {
    double getArea();

    double getPerimeter();
}

class Circle implements Shape {
    double radius;

    Circle(double r) {
        this.radius = r;
    }

    @Override
    public double getArea() {
        return 3.14 * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * 3.14 * radius;
    }
}

class Rectangle implements Shape {
    double length;
    double width;

    Rectangle(double l, double w) {
        this.length = l;
        this.width = w;
    }

    @Override
    public double getArea() {
        return length * width;
    }

    @Override
    public double getPerimeter() {
        return 2 * (length + width);
    }
}

public class ShapeInterface {
    public static void main(String[] args) {
        Circle circle1 = new Circle(7);
        System.out.println("Details of Circle: ");
        System.out.println("Radius = " + circle1.radius);
        System.out.println("Area = " + circle1.getArea());
        System.out.println("Perimeter = " + circle1.getPerimeter());

        System.out.println();

        Rectangle rectangle1 = new Rectangle(3, 2);
        System.out.println("Details of Rectangle: ");
        System.out.println("Length = " + rectangle1.length);
        System.out.println("Width = " + rectangle1.width);
        System.out.println("Area = " + rectangle1.getArea());
        System.out.println("Perimeter = " + rectangle1.getPerimeter());
    }
}
