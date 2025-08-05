public class EncapDemo {
    public static void main(String[] args) {
        Person person = new Person("Alex", 21);
        person.displayInfo();

        // person.name = "(&(&(&(*))))";
        // person.age = -5;

        person.setName("Alice");
        person.setAge(-2);

        person.displayInfo();
    }
}

class Person {
    // Properties
    private String name;
    private int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /* Getter for name prop */
    String getName() {
        return this.name;
    }

    /* Setter for name prop */
    void setName(String n) {
        this.name = n;
    }

    /* Getter for age prop */
    int getAge() {
        return this.age;
    }

    void setAge(int a) {
        if (a < 0) {
            System.out.println("Age must be positive");
        } else {
            this.age = a;
        }
    }

    // Function
    void displayInfo() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
        System.out.println("---------------");
    }
}