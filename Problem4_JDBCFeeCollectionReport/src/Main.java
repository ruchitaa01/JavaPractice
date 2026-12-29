
import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FeeReportDAO dao = new FeeReportDAO();

        while (true) {
            System.out.println("\n===== ACADEMY FEE COLLECTION REPORT =====");
            System.out.println("1. Student-wise Fee Report");
            System.out.println("2. Search Fee Report by Student ID");
            System.out.println("3. Collection by Payment Mode");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            String choice = sc.nextLine().trim();

            try {
                switch (choice) {

                    case "1":
                        dao.displayStudentFeeReport(null);
                        break;

                    case "2":
                        System.out.print("Enter Student ID: ");
                        String input = sc.nextLine().trim();

                        int studentId;

                        try {
                            studentId = Integer.parseInt(input);

                            if (studentId <= 0) {
                                System.out.println(
                                    "Student ID must be a positive number.");
                                break;
                            }

                        } catch (NumberFormatException e) {
                            System.out.println(
                                "Invalid input. Please enter a numeric ID.");
                            break;
                        }

                        dao.displayStudentFeeReport(studentId);
                        break;

                    case "3":
                        dao.displayCollectionByPaymentMode();
                        break;

                    case "4":
                        System.out.println("Exiting Fee Collection Report.");
                        sc.close();
                        return;

                    default:
                        System.out.println(
                            "Invalid choice. Please select 1 to 4.");
                }

            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }
}
