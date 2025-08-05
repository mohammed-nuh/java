// Base class
class Person {
    // Fields
    private String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display person's information
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Derived/Child/Inherited class
class Student extends Person {
    // Additional field for Student
    private String studentId;

    // Constructor for Student
    public Student(String name, int age, String studentId) {
        // Call the superclass (Person) constructor
        super(name, age);
        this.studentId = studentId;
    }

    // Method to display student's information
    public void displayInfo() {
        // Call the displayInfo method of the superclass
        super.displayInfo();

        System.out.println("Student ID: " + studentId);
    }
}

// Main class to test the inheritance
public class Inheritance {
    public static void main(String[] args) {
        // Create a Student object
        Student student = new Student("Alice", 20, "S12345");

        // Display student information
        student.displayInfo();
    }
}