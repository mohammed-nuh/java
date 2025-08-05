public class StringBuilderAssignment {
    public static void main(String[] args) {
        String s = "Hello World!";
        StringBuilder sb = new StringBuilder(s);

        System.out.println(sb);

        sb.append(" How are you?");
        System.out.println(sb);

        sb.insert(0, "Java "); // Java Hello World! How are you?
        System.out.println(sb);

        sb.replace(11, 16, "Universe"); // Java Hello Universe! How are you?
        System.out.println(sb);

        sb.delete(19, 20); // Java Hello Universe! How are you?
        System.out.println(sb);

        sb.reverse(); // Java Hello Universe! How are you?
        System.out.println(sb);
    }
}
