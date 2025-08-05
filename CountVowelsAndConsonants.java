import java.util.Scanner;

public class CountVowelsAndConsonants {
    public static void main(String[] args) {
        System.out.print("Type a sentence: ");
        Scanner scanner = new Scanner(System.in);
        String sentence = scanner.nextLine();
        String lcsentence = sentence.toLowerCase();
        System.out.println("Your Sentence:" + sentence);
        System.out.println("No of vowels: " + countVowels(lcsentence));
        System.out.println("No of consonats: " + countConsonants(lcsentence));
        scanner.close();
    }

    public static int countVowels(String sent) {
        int count = 0;
        char c = ' ';
        for (int i = 0; i < sent.length(); i++) {
            c = sent.charAt(i);
            if (Character.isLetter(c)) {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    count += 1;
                }
            }
        }
        return count;
    }

    public static int countConsonants(String sent) {
        int count = 0;
        char c = ' ';
        for (int i = 0; i < sent.length(); i++) {
            c = sent.charAt(i);
            if (Character.isLetter(c)) {
                if (c != 'a' && c != 'e' && c != 'i' && c != 'o' && c != 'u') {
                    count += 1;
                }
            }
        }
        return count;
    }
}
