
import java.util.Scanner;

// Custom Exception
class InvalidPaymentException extends Exception {

    public InvalidPaymentException(String message) {
        super(message);
    }
}

public class FeePaymentValidator {

    // Read a positive integer safely
    public static int readInt(Scanner sc, String message) {

        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(sc.nextLine());

                if (value <= 0) {
                    System.out.println("Please enter a positive number.");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a numeric value.");
            }
        }
    }

    // Read a valid decimal number safely
    public static double readDouble(Scanner sc, String message) {

        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(sc.nextLine());

                if (!Double.isFinite(value)) {
                    System.out.println("Please enter a valid number.");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a numeric value.");
            }
        }
    }

    // Validate course fee
    public static void validateCourseFee(double courseFee)
            throws InvalidPaymentException {

        if (courseFee <= 0) {
            throw new InvalidPaymentException(
                "Course fee must be greater than zero."
            );
        }
    }

    // Validate payment - KEEP ONLY THIS ONE METHOD
    public static void validatePayment(double amountPaid,
            double remainingBalance) throws InvalidPaymentException {

        if (amountPaid < 0) {
            throw new InvalidPaymentException(
                "Payment cannot be negative."
            );
        }

        if (amountPaid == 0) {
            throw new InvalidPaymentException(
                "Payment cannot be zero."
            );
        }

        if (amountPaid > remainingBalance) {
            throw new InvalidPaymentException(
                "Payment cannot exceed the outstanding fee."
            );
        }
    }

    // Calculate remaining balance
    public static double calculatePayment(double courseFee,
            double totalPaid) {

        return Math.max(0, courseFee - totalPaid);
    }

    // Determine payment status
    public static String getPaymentStatus(double totalPaid,
            double courseFee) {

        if (totalPaid == 0) {
            return "Pending";
        } else if (totalPaid >= courseFee) {
            return "Paid";
        } else {
            return "Partially Paid";
        }
    }

    // Display final receipt
    public static void displayReceipt(int studentId,
            String studentName, double courseFee,
            double totalPaid, double remainingBalance,
            String paymentStatus) {

        System.out.println("\n========== STUDENT FEE RECEIPT ==========");

        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);

        System.out.printf("Course Fee: Rs. %.2f%n", courseFee);
        System.out.printf("Total Paid: Rs. %.2f%n", totalPaid);
        System.out.printf("Remaining Balance: Rs. %.2f%n",
                remainingBalance);

        System.out.println("Payment Status: " + paymentStatus);

        System.out.println("=========================================");
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Student details
        int studentId = readInt(sc, "Enter Student ID: ");

        String studentName;

        while (true) {
            System.out.print("Enter Student Name: ");
            studentName = sc.nextLine().trim();

            if (!studentName.isEmpty()) {
                break;
            }

            System.out.println("Student name cannot be blank.");
        }

        // Course fee
        double courseFee;

        while (true) {
            courseFee = readDouble(sc, "Enter Course Fee: Rs. ");

            try {
                validateCourseFee(courseFee);
                break;

            } catch (InvalidPaymentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        // Multiple installment payments
        double totalPaid = 0;

        while (true) {

            double remainingBalance =
                    calculatePayment(courseFee, totalPaid);

            if (remainingBalance <= 0) {
                System.out.println("\nCourse fee fully paid!");
                break;
            }

            System.out.printf("%nOutstanding Balance: Rs. %.2f%n",
                    remainingBalance);

            System.out.print(
                "Do you want to make a payment? (yes/no): "
            );

            String choice = sc.nextLine().trim();

            if (choice.equalsIgnoreCase("no")) {
                break;
            }

            if (!choice.equalsIgnoreCase("yes")) {
                System.out.println("Please enter yes or no.");
                continue;
            }

            double amountPaid =
                    readDouble(sc, "Enter Amount Paid: Rs. ");

            try {
                // Validate before updating totalPaid
                validatePayment(amountPaid, remainingBalance);

                // Update only after successful validation
                totalPaid = totalPaid + amountPaid;

                System.out.println("Payment successful!");

            } catch (InvalidPaymentException e) {
                System.out.println("Payment Error: " + e.getMessage());
            }
        }

        // Final calculations
        double remainingBalance =
                calculatePayment(courseFee, totalPaid);

        String paymentStatus =
                getPaymentStatus(totalPaid, courseFee);

        // Display receipt
        displayReceipt(studentId, studentName, courseFee,
                totalPaid, remainingBalance, paymentStatus);

        sc.close();
    }
}
