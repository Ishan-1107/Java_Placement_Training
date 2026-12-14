package JPT_Day18;

import java.sql.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class FeeReportDAO {

    // Student-wise fee report model
    public static class StudentFeeReport {
        public int studentId;
        public String studentName;
        public BigDecimal courseFee;
        public BigDecimal totalPaid;
        public BigDecimal remainingBalance;

        public StudentFeeReport(int studentId, String studentName,
                BigDecimal courseFee, BigDecimal totalPaid,
                BigDecimal remainingBalance) {

            this.studentId = studentId;
            this.studentName = studentName;
            this.courseFee = courseFee;
            this.totalPaid = totalPaid;
            this.remainingBalance = remainingBalance;
        }
    }

    // Payment mode report model
    public static class PaymentModeReport {
        public String paymentMode;
        public BigDecimal totalCollection;
        public int totalPayments;

        public PaymentModeReport(String paymentMode,
                BigDecimal totalCollection, int totalPayments) {

            this.paymentMode = paymentMode;
            this.totalCollection = totalCollection;
            this.totalPayments = totalPayments;
        }
    }

    // 1. Get all students' fee reports
    public List<StudentFeeReport> getStudentFeeReport()
            throws SQLException {

        List<StudentFeeReport> reports = new ArrayList<>();

        String sql = """
                SELECT
                    s.student_id,
                    s.full_name,
                    c.fees AS course_fee,
                    COALESCE(SUM(fp.amount), 0) AS total_paid,
                    c.fees - COALESCE(SUM(fp.amount), 0)
                        AS remaining_balance
                FROM students s
                INNER JOIN courses c
                    ON s.course_id = c.course_id
                LEFT JOIN fee_payments fp
                    ON s.student_id = fp.student_id
                GROUP BY
                    s.student_id,
                    s.full_name,
                    c.fees
                ORDER BY s.student_id
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                reports.add(new StudentFeeReport(
                    rs.getInt("student_id"),
                    rs.getString("full_name"),
                    rs.getBigDecimal("course_fee"),
                    rs.getBigDecimal("total_paid"),
                    rs.getBigDecimal("remaining_balance")
                ));
            }
        }

        return reports;
    }

    // 2. Search fee report by student ID
    public StudentFeeReport getStudentFeeReportById(int studentId)
            throws SQLException {

        String sql = """
                SELECT
                    s.student_id,
                    s.full_name,
                    c.fees AS course_fee,
                    COALESCE(SUM(fp.amount), 0) AS total_paid,
                    c.fees - COALESCE(SUM(fp.amount), 0)
                        AS remaining_balance
                FROM students s
                INNER JOIN courses c
                    ON s.course_id = c.course_id
                LEFT JOIN fee_payments fp
                    ON s.student_id = fp.student_id
                WHERE s.student_id = ?
                GROUP BY
                    s.student_id,
                    s.full_name,
                    c.fees
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new StudentFeeReport(
                        rs.getInt("student_id"),
                        rs.getString("full_name"),
                        rs.getBigDecimal("course_fee"),
                        rs.getBigDecimal("total_paid"),
                        rs.getBigDecimal("remaining_balance")
                    );
                }
            }
        }

        return null;
    }

    // 3. Total collection grouped by payment mode
    public List<PaymentModeReport> getCollectionByPaymentMode()
            throws SQLException {

        List<PaymentModeReport> reports = new ArrayList<>();

        String sql = """
                SELECT
                    payment_mode,
                    SUM(amount) AS total_collection,
                    COUNT(payment_id) AS total_payments
                FROM fee_payments
                GROUP BY payment_mode
                ORDER BY payment_mode
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                reports.add(new PaymentModeReport(
                    rs.getString("payment_mode"),
                    rs.getBigDecimal("total_collection"),
                    rs.getInt("total_payments")
                ));
            }
        }

        return reports;
    }
}