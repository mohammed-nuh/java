import java.util.Scanner;

public class classes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // declare and initialize an object
        Person person1 = new Person();

        // initializing the props
        person1.name = "Alice";
        person1.age = 23;
        // person1.displayInfo();

        // Book book1 = new Book();
        // System.out.print("Book title: ");
        // book1.title = scanner.nextLine(); // ex: "Atomic Habits"
        // System.out.print("Author: ");
        // book1.author = scanner.nextLine(); // ex: "James Clear"
        // System.out.print("Price (in dollars): ");
        // book1.price = scanner.nextDouble(); // ex: 13.79
        // System.out.print("Pages: ");
        // book1.pages = scanner.nextInt(); // ex: 200
        // // book1.displayInfo();

        // Student std1 = new Student();
        // System.out.print("Name: ");
        // std1.name = scanner.nextLine();
        // System.out.print("Roll no: ");
        // std1.rollNo = scanner.nextInt();
        // System.out.print("Marks: ");
        // std1.marks = scanner.nextDouble();
        // std1.calcGrade(std1.marks);
        // std1.displayInfo();

        Car car1 = new Car();
        System.out.print("Model: ");
        car1.model = scanner.nextLine();
        System.out.print("Year: ");
        car1.year = scanner.nextInt();
        System.out.print("Speed: ");
        car1.speed = scanner.nextDouble();

        scanner.nextLine();
        System.out.print("Color: ");
        car1.color = scanner.nextLine();

        car1.displayInfo();

        System.out.print("Enter amount of speed you want to increase: ");
        double speedIncrease = scanner.nextDouble();
        car1.accelerate(speedIncrease);

        System.out.print("Enter amount of speed you want to decrease: ");
        double speedDecrease = scanner.nextDouble();
        car1.brake(speedDecrease);

        scanner.close();
    }
}

/* Properties and Functions (Methods) */
class Person {
    // Properties
    String name;
    int age;

    // Function
    void displayInfo() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }
}

class Book {
    String title;
    String author;
    double price;
    int pages;

    void displayInfo() {
        System.out.println("\n---------------------------------------------");
        System.out.println("Author of \"" + this.title + "\" is " + this.author);
        System.out.println("Price of \"" + this.title + "\" is $" + this.price);
        System.out.println("The book \"" + this.title + "\" has " + this.pages + " pages");
        System.out.println("---------------------------------------------");
    }
}

class Student {
    String name;
    int rollNo;
    double marks;
    char grade;

    void calcGrade(double m) {
        if (m >= 90) {
            grade = 'A';
        } else if (m >= 75) {
            grade = 'B';
        } else if (m >= 50) {
            grade = 'C';
        } else {
            grade = 'D';
        }
    }

    void displayInfo() {
        System.out.println("\n---------------------");
        System.out.println("Your name: " + this.name);
        System.out.println("Your Roll number: " + this.rollNo);
        System.out.println("Your marks: " + this.marks);
        System.out.println("Your grade: " + this.grade);
        System.out.println("---------------------");
    }
}

class Car {
    String model;
    int year;
    String color;
    double speed;

    void displayInfo() {
        System.out.println("\n---------------------");
        System.out.println("Model: " + this.model);
        System.out.println("Year: " + this.year);
        System.out.println("Color: " + this.color);
        System.out.println("Current Speed: " + this.speed);
        System.out.println("---------------------");
    }

    void accelerate(double speedIncrease) {
        this.speed += speedIncrease;
        System.out.println("Speed after acceleration: " + this.speed);
    }

    void brake(double speedDecrease) {
        this.speed -= speedDecrease;
        System.out.println("Speed after brake: " + this.speed);
    }
}