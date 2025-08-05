public class PointDemo {

    public static void main(String[] args) {

        int x = 1, y;
        y = x; // copy the value of x in y; So y = 10
        x = 2; // y = ??
        System.out.println("y = " + y);

        Point p1 = new Point(); // creating an object
        p1.x = 10;
        p1.y = 10;

        Point p2 = p1; // assign address of p1 to p2 i.e. point to the same object
        p2.x = 20;
        p2.y = 20;

        System.out.println("Point 1 coordinates " + p1.x + " " + p1.y);

    }
}

// A class has properties and methods
class Point {
    int x;
    int y;
}

class Student {
    String name;
    int rollNo;
}