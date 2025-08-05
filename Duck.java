interface Flyable {
    void fly();
}

interface Swimmable {
    void swim();
}

// Multiple Interface Inheritance
class Duck implements Flyable, Swimmable {
    public void fly() {
        System.out.println("Duck is flying.");
    }

    public void swim() {
        System.out.println("Duck is swimming.");
    }
}

/*
 * SOLID Principle
 * S - Single Responsibility
 * 
 * 
 * I - Interface Segregation Principle (thin interfaces)
 */