
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FeeReportDAO {

    // Report 1: Student-wise fee report
    public void displayStudentFeeReport(Integer studentId)
            throws SQLException {

        String sql =
            "SELECT s.student_id, s.full_name, c.course_fee, " +
            "COALESCE(SUM(fp.amount), 0) AS total_paid, " +
            "c.course_fee - COALESCE(SUM(fp.amount), 0) " +
            "AS outstanding_balance " +
            "FROM students s " +
            "INNER JOIN courses c ON s.course_id = c.course_id " +
            "LEFT JOIN fee_payments fp ON s.student_id = fp.student_id " +
            (studentId == null ? "" : "WHERE s.student_id = ? ") +
            "GROUP BY s.student_id, s.full_name, c.course_fee " +
            "ORDER BY s.student_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (studentId != null) {
                ps.setInt(1, studentId);
            }

            try (ResultSet rs = ps.executeQuery()) {

                System.out.printf("%-5s %-20s %12s %12s %15s%n",
                        "ID", "STUDENT NAME", "COURSE FEE",
                        "TOTAL PAID", "OUTSTANDING");

                System.out.println(
                        "--------------------------------------------------------------------------");

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.printf("%-5d %-20s %12.2f %12.2f %15.2f%n",
                            rs.getInt("student_id"),
                            rs.getString("full_name"),
                            rs.getDouble("course_fee"),
                            rs.getDouble("total_paid"),
                            rs.getDouble("outstanding_balance"));
                }

                if (!found) {
                    System.out.println("No student found with that ID.");
                }
            }
        }
    }

    // Report 2: Collection grouped by payment mode
    public void displayCollectionByPaymentMode()
            throws SQLException {

        String sql =
            "SELECT payment_mode, COUNT(*) AS total_transactions, " +
            "SUM(amount) AS total_collection " +
            "FROM fee_payments " +
            "GROUP BY payment_mode " +
            "ORDER BY total_collection DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.printf("%-15s %-20s %18s%n",
                    "PAYMENT MODE", "TRANSACTIONS", "TOTAL COLLECTION");

            System.out.println(
                    "------------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-15s %-20d %18.2f%n",
                        rs.getString("payment_mode"),
                        rs.getInt("total_transactions"),
                        rs.getDouble("total_collection"));
            }
        }
    }
}
