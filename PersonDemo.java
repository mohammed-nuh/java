public class PersonDemo {
    public static void main(String[] args) {
        // declare and initialize an object
        Person person1 = new Person("Alice",23);

        // initializing the props
        // person1.name = "Alice";
        // person1.age = 23;

        person1.displayInfo();

        person1.name = "Angela";
        person1.age = 24;
        person1.displayInfo();

        Person person2 = new Person();
        // initializing the props
        person2.name = "John";
        person2.age = 22;
        person2.displayInfo();

        Person person3 = new Person("Ravi", 25);
        person3.displayInfo();
       
    }
}

/* Properties and Functions (Methods) */
class Person {
    // Properties
    String name;
    int age;

    // a method that has same name as that of the class
    // used to initialize an object
    Person(){
        this.name = "X";
        this.age = 1;
    }

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    Person(int age) {
        this.age = age;
        this.name = "Person X";
    }
    // Constructor Overloading - multiple constructors with different params

    // Function
    void displayInfo(){
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }
}

