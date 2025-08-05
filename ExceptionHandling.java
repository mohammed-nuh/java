public class ExceptionHandling {
    public static void main(String[] args) {
        System.out.println("Before printing length");
        String name = null;
        printLength(name);
        System.out.println("After printing length");
        //
        //

    }

    public static void printLength(String str) {
        // try {
        // System.out.println(str.length());
        // } catch (NullPointerException e) {
        // System.out.println("String is null");
        // }
        System.out.println(str.length());

    }

}