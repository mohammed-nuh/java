public class ThrowExample {
    public static void main(String[] args) {
        int age = 17;
        // Check eligibility for voting
        if (age < 18) {
            throw new IllegalArgumentException("Age must be 18 or above to vote.");
        }
        System.out.println("Eligible to vote!");
    }
}