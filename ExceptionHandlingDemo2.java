/* Demonstrates Multiple ExceptionHandling */
public class ExceptionHandlingDemo2 {
    public static void main(String[] args) {
        try {
            String str = "Nuh";
            System.out.println(str.length()); // This will cause NullPointerException

            int[] arr = new int[5];
            arr[10] = 50; // This will cause ArrayIndexOutOfBoundsException
        } catch (NullPointerException exception) {
            System.out.println("Null pointer exception occurred: " + exception.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of bounds: " + e.getMessage());
            // catch (Exception exception) {
            // System.out.println("Some error occurred");
            // }
        } finally {
            System.out.println("Execution completed.");
        }
    }
}