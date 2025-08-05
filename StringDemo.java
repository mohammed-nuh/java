public class StringDemo {
    public static void main(String[] args) {
        // Primitive and Non-Primitive
        // String and Arrays are Non-Primitive
        // Primitive - int, boolean, float, double
        String greeting = "Hello ";
        String name = "John";

        System.out.println(greeting.concat(name));
        System.out.println("No of chars in your name = " + name.length());

        if (name.startsWith("J")){
            System.out.println("Your name starts with J");
        }  
        
        System.out.println("Name in Upper Case " + name.toUpperCase());

        String anotherName = "JOHN";

        if (name.equalsIgnoreCase(anotherName)) {
            System.out.println("Both names are equal");
        }
        else {
            System.out.println("Both names are not equal");
        }

        System.out.println("Character at 0th position: " + name.charAt(0));

        String sentence = "Java and Python are very popular langauges";
        String sentence2 = sentence.replace("Python", "PHP");
        System.out.println(sentence2);

    }
}