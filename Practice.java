public class Practice {
    public static void main(String[] args) {
        System.out.println("Nuh" + 10 + 20);
        Animal dog1 = new Dog(2.1, 5.7, "Black");
        Animal cat1 = new Cat(1.3, 4.5, "White");

        dog1.eat();
        dog1.makeSound();
        System.out.println(dog1.height);

        cat1.sleep();
        cat1.makeSound();
        System.out.println(cat1.color);
    }
}

interface Eat {
    void eat();
}

interface Sleep {
    void sleep();
}

abstract class Animal implements Eat, Sleep {
    protected String color;
    protected double height;
    protected double weight;

    Animal(double height, double weight, String color) {
        this.color = color;
        this.height = height;
        this.weight = weight;
    }

    @Override
    public void eat() {
        System.out.println("eating...");
    }

    public void sleep() {
        System.out.println("sleeping...");
    }

    abstract void makeSound();
}

class Dog extends Animal {
    Dog(double height, double weight, String color) {
        super(height, weight, color);
    }

    void makeSound() {
        System.out.println("Bou Bou...");
    }

}

class Cat extends Animal {
    Cat(double height, double weight, String color) {
        super(height, weight, color);
    }

    void makeSound() {
        System.out.println("Meow Meow...");
    }
}
