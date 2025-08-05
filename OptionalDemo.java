/* 
    Below code demonstrates accessing an object data or method using an Optional
*/

import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {
        Optional<Cat> optionalCat = getCatByName("Fred");

        if (optionalCat.isPresent()) {
            Cat cat = optionalCat.get();

            System.out.println(cat.name);
            System.out.println(cat.age);
        } else {
            System.out.println("Cat not found.");
        }
    }

    public static Optional<Cat> getCatByName(String name) {
        Cat cat = new Cat("Fred", 5);

        return Optional.ofNullable(cat);
    }
}

class Cat {
    String name;
    int age;

    public Cat(String name, int age) {
        this.name = name;
        this.age = age;
    }
}