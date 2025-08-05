import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo {
    public static void main(String[] args) {

        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Oranges");

        System.out.println(fruits);

        // for each loop
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        System.out.println("Size of ArrayList " + fruits.size());

        fruits.addFirst("Kiwi");
        System.out.println(fruits);

        System.out.println(fruits.contains("Banana"));
        if (fruits.contains("Banana")) {
            // DO SOMETHING
        }

        Collections.sort(fruits);
        System.out.println(fruits);

        Collections.sort(fruits, Collections.reverseOrder());
        System.out.println(fruits);

        fruits.set(2, "Mango");
        System.out.println(fruits);

        System.out.println(fruits.isEmpty());

        fruits.remove(0);
        // fruits.removeFirst();
        // fruits.removeLast();
        System.out.println(fruits);

        fruits.clear();
        System.out.println(fruits.isEmpty());

    }

}
