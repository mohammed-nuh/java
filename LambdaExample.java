// Definition - An interface with only function is called Functional Interface
@FunctionalInterface
interface Greeting {
    void sayHello();
}

class MyGreeting implements Greeting {
    @Override
    public void sayHello() {
        System.out.println("Hello from MyGreeting Class");
    }
}

public class LambdaExample {
    public static void main(String[] args) {

        MyGreeting myGreeting = new MyGreeting();
        myGreeting.sayHello();

        // Anonymous Class
        // new Greeting() => creating an object of an anonymous class that implements
        // Greeting interface
        Greeting traditionalGreeting = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("Hello from Anonymous class");
            }
        };
        traditionalGreeting.sayHello(); // Output: Hello, World!

        // Using a Lambda Expression
        // Brevity
        Greeting lambdaGreeting = () -> System.out.println("Hello, World!");

        lambdaGreeting.sayHello(); // Output: Hello, World!
    }

    public int add(int a, int b) {
        // int sum = a + b;
        // return sum;

        return a + b;
    }
}