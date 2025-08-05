abstract class Animal {
    protected String name;
    protected int age;

    Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public abstract void makeSound();

    public abstract void move();

    public void displayInfo() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }
}

class Dog extends Animal {
    Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Bou, bou, bou... ");
    }

    @Override
    public void move() {
        System.out.println("Runs on 4 legs.");
    }
}

class Bird extends Animal {
    Bird(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Chirp, chirp, chirp... ");
    }

    @Override
    public void move() {
        System.out.println("Flies in air.");
    }
}

class Fish extends Animal {
    Fish(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Glub, glub, glub.. ");
    }

    @Override
    public void move() {
        System.out.println("Swims in water.");
    }
}

public class AbstractionAndPolymorphism {
    public static void main(String[] args) {
        Animal animal1 = new Dog("Bob", 7);
        Animal animal2 = new Bird("Robin", 5);
        Animal animal3 = new Fish("Nemo", 2);

        Animal[] animalArray = { animal1, animal2, animal3 };
        for (Animal a : animalArray) {
            a.displayInfo();
            a.makeSound();
            a.move();
            System.out.println();
        }
    }
}
