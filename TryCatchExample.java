public class TryCatchExample {
    public static void main(String[] args) {
        try {
            // Code that might cause an error
            int result = 10 / 0; 
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            // Code that runs if an error occurs
            System.out.println("Error: Cannot divide by zero!");
        }

        // The program continues running normally
        System.out.println("Program finished.");
    }
}