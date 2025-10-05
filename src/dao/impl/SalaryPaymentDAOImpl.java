package dao.impl;

import dao.BaseDAO;
import dao.SalaryPaymentDAO;
import model.SalaryPayment;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation cua SalaryPaymentDAO
 * Ke thua tu BaseDAO va implements SalaryPaymentDAO interface
 */
public class SalaryPaymentDAOImpl extends BaseDAO<SalaryPayment> implements SalaryPaymentDAO {

    @Override
    protected String getTableName() {
        return "salary_payments";
    }

    @Override
    protected SalaryPayment mapResultSetToEntity(ResultSet rs) throws SQLException {
        SalaryPayment payment = new SalaryPayment();
        payment.setId(rs.getInt("id"));
        payment.setSalaryId(rs.getInt("salary_id"));
        payment.setPaymentDate(rs.getDate("payment_date").toLocalDate());
        payment.setPaymentMethod(SalaryPayment.PaymentMethod.valueOf(rs.getString("payment_method")));
        payment.setAmount(rs.getBigDecimal("amount"));
        payment.setTransactionReference(rs.getString("transaction_reference"));
        payment.setNotes(rs.getString("notes"));
        payment.setCreatedBy(rs.getInt("created_by"));
        payment.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        payment.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        return payment;
    }

    @Override
    protected PreparedStatement createInsertStatement(SalaryPayment entity) throws SQLException {
        String sql = "INSERT INTO " + getTableName() +
                " (salary_id, payment_date, payment_method, amount, transaction_reference, " +
                "notes, created_by, created_at, updated_at) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setInt(1, entity.getSalaryId());
        stmt.setDate(2, java.sql.Date.valueOf(entity.getPaymentDate()));
        stmt.setString(3, entity.getPaymentMethod().toString());
        stmt.setBigDecimal(4, entity.getAmount());
        stmt.setString(5, entity.getTransactionReference());
        stmt.setString(6, entity.getNotes());
        stmt.setInt(7, entity.getCreatedBy());
        stmt.setTimestamp(8, java.sql.Timestamp.valueOf(entity.getCreatedAt()));
        stmt.setTimestamp(9, java.sql.Timestamp.valueOf(entity.getUpdatedAt()));

        return stmt;
    }

    @Override
    protected PreparedStatement createUpdateStatement(SalaryPayment entity) throws SQLException {
        String sql = "UPDATE " + getTableName() +
                " SET salary_id=?, payment_date=?, payment_method=?, amount=?, " +
                "transaction_reference=?, notes=?, created_by=?, updated_at=? WHERE id=?";

        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setInt(1, entity.getSalaryId());
        stmt.setDate(2, java.sql.Date.valueOf(entity.getPaymentDate()));
        stmt.setString(3, entity.getPaymentMethod().toString());
        stmt.setBigDecimal(4, entity.getAmount());
        stmt.setString(5, entity.getTransactionReference());
        stmt.setString(6, entity.getNotes());
        stmt.setInt(7, entity.getCreatedBy());
        stmt.setTimestamp(8, java.sql.Timestamp.valueOf(entity.getUpdatedAt()));
        stmt.setInt(9, entity.getId());

        return stmt;
    }

    // ========================================
    // IMPLEMENT CAC METHOD TU SALARYPAYMENTDAO
    // ========================================

    /**
     * Tim thanh toan theo ID luong
     */
    @Override
    public SalaryPayment findBySalaryId(Integer salaryId) {
        if (salaryId == null || salaryId <= 0) {
            return null;
        }

        String sql = "SELECT * FROM " + getTableName() + " WHERE salary_id = ?";
        List<SalaryPayment> results = executeQuery(sql, salaryId);
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Tim tat ca thanh toan cua mot nhan vien
     */
    @Override
    public List<SalaryPayment> findByEmployee(Integer employeeId) {
        if (employeeId == null || employeeId <= 0) {
            return new ArrayList<>();
        }

        String sql = "SELECT sp.* FROM " + getTableName() + " sp " +
                "JOIN salary s ON sp.salary_id = s.id " +
                "WHERE s.employee_id = ? ORDER BY sp.payment_date DESC";
        return executeQuery(sql, employeeId);
    }

    /**
     * Tim thanh toan theo ngay thanh toan
     */
    @Override
    public List<SalaryPayment> findByPaymentDate(LocalDate paymentDate) {
        if (paymentDate == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE payment_date = ? ORDER BY amount DESC";
        return executeQuery(sql, paymentDate);
    }

    /**
     * Tim thanh toan trong khoang thoi gian
     */
    @Override
    public List<SalaryPayment> findByPaymentDateRange(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE payment_date BETWEEN ? AND ? ORDER BY payment_date DESC";
        return executeQuery(sql, startDate, endDate);
    }

    /**
     * Tim thanh toan theo phuong thuc thanh toan
     */
    @Override
    public List<SalaryPayment> findByPaymentMethod(SalaryPayment.PaymentMethod paymentMethod) {
        if (paymentMethod == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE payment_method = ? ORDER BY payment_date DESC";
        return executeQuery(sql, paymentMethod.toString());
    }

    /**
     * Tim thanh toan theo phuong thuc trong khoang thoi gian
     */
    @Override
    public List<SalaryPayment> findByPaymentMethodAndDateRange(SalaryPayment.PaymentMethod paymentMethod,
            LocalDate startDate, LocalDate endDate) {
        if (paymentMethod == null || startDate == null || endDate == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE payment_method = ? AND payment_date BETWEEN ? AND ? " +
                "ORDER BY payment_date DESC";
        return executeQuery(sql, paymentMethod.toString(), startDate, endDate);
    }

    /**
     * Tim thanh toan bang tien mat
     */
    @Override
    public List<SalaryPayment> findCashPayments() {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE payment_method = 'CASH' ORDER BY payment_date DESC";
        return executeQuery(sql);
    }

    /**
     * Tim thanh toan bang chuyen khoan
     */
    @Override
    public List<SalaryPayment> findBankTransferPayments() {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE payment_method = 'BANK_TRANSFER' ORDER BY payment_date DESC";
        return executeQuery(sql);
    }

    /**
     * Tim thanh toan bang sec
     */
    @Override
    public List<SalaryPayment> findCheckPayments() {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE payment_method = 'CHECK' ORDER BY payment_date DESC";
        return executeQuery(sql);
    }

    /**
     * Tim thanh toan theo ma giao dich
     */
    @Override
    public SalaryPayment findByTransactionReference(String transactionReference) {
        if (transactionReference == null || transactionReference.trim().isEmpty()) {
            return null;
        }

        String sql = "SELECT * FROM " + getTableName() + " WHERE transaction_reference = ?";
        List<SalaryPayment> results = executeQuery(sql, transactionReference.trim());
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Tim thanh toan theo nguoi tao
     */
    @Override
    public List<SalaryPayment> findByCreatedBy(Integer createdBy) {
        if (createdBy == null || createdBy <= 0) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE created_by = ? ORDER BY payment_date DESC";
        return executeQuery(sql, createdBy);
    }

    /**
     * Tim thanh toan theo so tien
     */
    @Override
    public List<SalaryPayment> findByAmountRange(BigDecimal minAmount, BigDecimal maxAmount) {
        if (minAmount == null && maxAmount == null) {
            return new ArrayList<>();
        }

        StringBuilder sql = new StringBuilder("SELECT * FROM " + getTableName() + " WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (minAmount != null) {
            sql.append(" AND amount >= ?");
            params.add(minAmount);
        }

        if (maxAmount != null) {
            sql.append(" AND amount <= ?");
            params.add(maxAmount);
        }

        sql.append(" ORDER BY amount DESC");

        return executeQuery(sql.toString(), params.toArray());
    }

    /**
     * Tim thanh toan theo thang/nam
     */
    @Override
    public List<SalaryPayment> findByYearAndMonth(int year, int month) {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE YEAR(payment_date) = ? AND MONTH(payment_date) = ? " +
                "ORDER BY payment_date DESC";
        return executeQuery(sql, year, month);
    }

    /**
     * Tim thanh toan theo nam
     */
    @Override
    public List<SalaryPayment> findByYear(int year) {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE YEAR(payment_date) = ? ORDER BY payment_date DESC";
        return executeQuery(sql, year);
    }

    /**
     * Tim thanh toan theo quy
     */
    @Override
    public List<SalaryPayment> findByQuarter(int year, int quarter) {
        if (quarter < 1 || quarter > 4) {
            return new ArrayList<>();
        }

        int startMonth = (quarter - 1) * 3 + 1;
        int endMonth = quarter * 3;

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE YEAR(payment_date) = ? AND MONTH(payment_date) BETWEEN ? AND ? " +
                "ORDER BY payment_date DESC";
        return executeQuery(sql, year, startMonth, endMonth);
    }

    /**
     * Dem so thanh toan theo phuong thuc
     */
    @Override
    public long countByPaymentMethod(SalaryPayment.PaymentMethod paymentMethod) {
        if (paymentMethod == null) {
            return 0;
        }

        String sql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE payment_method = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, paymentMethod.toString());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi dem thanh toan theo phuong thuc: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Dem so thanh toan trong thang/nam
     */
    @Override
    public long countByYearAndMonth(int year, int month) {
        String sql = "SELECT COUNT(*) FROM " + getTableName() +
                " WHERE YEAR(payment_date) = ? AND MONTH(payment_date) = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, year);
            stmt.setInt(2, month);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi dem thanh toan theo thang/nam: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Dem so thanh toan trong nam
     */
    @Override
    public long countByYear(int year) {
        String sql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE YEAR(payment_date) = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, year);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi dem thanh toan theo nam: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Tinh tong tien thanh toan theo thang/nam
     */
    @Override
    public BigDecimal calculateTotalAmountByYearAndMonth(int year, int month) {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM " + getTableName() +
                " WHERE YEAR(payment_date) = ? AND MONTH(payment_date) = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, year);
            stmt.setInt(2, month);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi tinh tong tien thanh toan theo thang/nam: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    /**
     * Tinh tong tien thanh toan theo nam
     */
    @Override
    public BigDecimal calculateTotalAmountByYear(int year) {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM " + getTableName() +
                " WHERE YEAR(payment_date) = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, year);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi tinh tong tien thanh toan theo nam: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    /**
     * Tinh tong tien thanh toan theo phuong thuc trong khoang thoi gian
     */
    @Override
    public BigDecimal calculateTotalAmountByMethodAndDateRange(SalaryPayment.PaymentMethod paymentMethod,
            LocalDate startDate, LocalDate endDate) {
        if (paymentMethod == null || startDate == null || endDate == null) {
            return BigDecimal.ZERO;
        }

        String sql = "SELECT COALESCE(SUM(amount), 0) FROM " + getTableName() +
                " WHERE payment_method = ? AND payment_date BETWEEN ? AND ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, paymentMethod.toString());
            stmt.setDate(2, java.sql.Date.valueOf(startDate));
            stmt.setDate(3, java.sql.Date.valueOf(endDate));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi tinh tong tien thanh toan theo phuong thuc: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    /**
     * Tinh tong tien thanh toan trong khoang thoi gian
     */
    @Override
    public BigDecimal calculateTotalAmountByDateRange(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            return BigDecimal.ZERO;
        }

        String sql = "SELECT COALESCE(SUM(amount), 0) FROM " + getTableName() +
                " WHERE payment_date BETWEEN ? AND ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDate(1, java.sql.Date.valueOf(startDate));
            stmt.setDate(2, java.sql.Date.valueOf(endDate));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi tinh tong tien thanh toan theo khoang thoi gian: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    /**
     * Tinh so tien thanh toan trung binh theo thang/nam
     */
    @Override
    public BigDecimal calculateAverageAmountByYearAndMonth(int year, int month) {
        String sql = "SELECT COALESCE(AVG(amount), 0) FROM " + getTableName() +
                " WHERE YEAR(payment_date) = ? AND MONTH(payment_date) = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, year);
            stmt.setInt(2, month);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi tinh so tien thanh toan trung binh theo thang/nam: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    /**
     * Tinh so tien thanh toan trung binh theo nam
     */
    @Override
    public BigDecimal calculateAverageAmountByYear(int year) {
        String sql = "SELECT COALESCE(AVG(amount), 0) FROM " + getTableName() +
                " WHERE YEAR(payment_date) = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, year);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi tinh so tien thanh toan trung binh theo nam: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    /**
     * Kiem tra luong da duoc thanh toan chua
     */
    @Override
    public boolean isSalaryPaid(Integer salaryId) {
        if (salaryId == null || salaryId <= 0) {
            return false;
        }

        String sql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE salary_id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, salaryId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi kiem tra thanh toan luong: " + e.getMessage());
        }
        return false;
    }

    /**
     * Kiem tra ma giao dich da ton tai chua
     */
    @Override
    public boolean isTransactionReferenceExists(String transactionReference) {
        return isTransactionReferenceExists(transactionReference, null);
    }

    /**
     * Kiem tra ma giao dich da ton tai chua (tru mot ID cu the)
     */
    @Override
    public boolean isTransactionReferenceExists(String transactionReference, Integer excludeId) {
        if (transactionReference == null || transactionReference.trim().isEmpty()) {
            return false;
        }

        String sql;
        List<Object> params = new ArrayList<>();

        if (excludeId != null && excludeId > 0) {
            sql = "SELECT COUNT(*) FROM " + getTableName() +
                    " WHERE transaction_reference = ? AND id != ?";
            params.add(transactionReference.trim());
            params.add(excludeId);
        } else {
            sql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE transaction_reference = ?";
            params.add(transactionReference.trim());
        }

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi kiem tra ma giao dich: " + e.getMessage());
        }

        return false;
    }

    /**
     * Cap nhat ma giao dich
     */
    @Override
    public boolean updateTransactionReference(Integer paymentId, String transactionReference) {
        if (paymentId == null || paymentId <= 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET transaction_reference = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, transactionReference);
            stmt.setInt(2, paymentId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat ma giao dich: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat ghi chu thanh toan
     */
    @Override
    public boolean updateNotes(Integer paymentId, String notes) {
        if (paymentId == null || paymentId <= 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET notes = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, notes);
            stmt.setInt(2, paymentId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat ghi chu thanh toan: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat so tien thanh toan
     */
    @Override
    public boolean updateAmount(Integer paymentId, BigDecimal amount) {
        if (paymentId == null || paymentId <= 0 || amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET amount = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBigDecimal(1, amount);
            stmt.setInt(2, paymentId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat so tien thanh toan: " + e.getMessage());
            return false;
        }
    }

    /**
     * Tim kiem thanh toan theo nhieu tieu chi
     */
    @Override
    public List<SalaryPayment> searchPayments(Integer employeeId, SalaryPayment.PaymentMethod paymentMethod,
            LocalDate startDate, LocalDate endDate,
            BigDecimal minAmount, BigDecimal maxAmount) {
        StringBuilder sql = new StringBuilder("SELECT sp.* FROM " + getTableName() + " sp ");
        List<Object> params = new ArrayList<>();

        // Join voi bang salary neu can tim theo nhan vien
        if (employeeId != null && employeeId > 0) {
            sql.append("JOIN salary s ON sp.salary_id = s.id ");
        }

        sql.append("WHERE 1=1");

        if (employeeId != null && employeeId > 0) {
            sql.append(" AND s.employee_id = ?");
            params.add(employeeId);
        }

        if (paymentMethod != null) {
            sql.append(" AND sp.payment_method = ?");
            params.add(paymentMethod.toString());
        }

        if (startDate != null) {
            sql.append(" AND sp.payment_date >= ?");
            params.add(startDate);
        }

        if (endDate != null) {
            sql.append(" AND sp.payment_date <= ?");
            params.add(endDate);
        }

        if (minAmount != null) {
            sql.append(" AND sp.amount >= ?");
            params.add(minAmount);
        }

        if (maxAmount != null) {
            sql.append(" AND sp.amount <= ?");
            params.add(maxAmount);
        }

        sql.append(" ORDER BY sp.payment_date DESC");

        return executeQuery(sql.toString(), params.toArray());
    }

    /**
     * Lay bao cao thanh toan theo thang
     */
    @Override
    public String getMonthlyPaymentReport(int year, int month) {
        StringBuilder report = new StringBuilder();

        try {
            // Tong so thanh toan
            long paymentCount = countByYearAndMonth(year, month);

            // Tong tien thanh toan
            BigDecimal totalAmount = calculateTotalAmountByYearAndMonth(year, month);

            // So tien trung binh
            BigDecimal avgAmount = calculateAverageAmountByYearAndMonth(year, month);

            // Phan bo theo phuong thuc
            String methodSql = "SELECT payment_method, COUNT(*) as count, SUM(amount) as total " +
                    "FROM " + getTableName() +
                    " WHERE YEAR(payment_date) = ? AND MONTH(payment_date) = ? " +
                    "GROUP BY payment_method ORDER BY total DESC";

            report.append("=== BAO CAO THANH TOAN THANG ").append(month).append("/").append(year).append(" ===\n");
            report.append("Tong so thanh toan: ").append(paymentCount).append("\n");
            report.append("Tong tien thanh toan: ").append(totalAmount).append(" VND\n");
            report.append("So tien trung binh: ").append(avgAmount).append(" VND\n");
            report.append("\nPhan bo theo phuong thuc:\n");

            try (PreparedStatement stmt = connection.prepareStatement(methodSql)) {
                stmt.setInt(1, year);
                stmt.setInt(2, month);
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        report.append("- ").append(rs.getString("payment_method"))
                                .append(": ").append(rs.getInt("count")).append(" giao dich, ")
                                .append(rs.getBigDecimal("total")).append(" VND\n");
                    }
                }
            }

            report.append("=============================================");

        } catch (SQLException e) {
            report.append("Loi khi tao bao cao thanh toan thang: ").append(e.getMessage());
        }

        return report.toString();
    }

    /**
     * Lay bao cao thanh toan theo nam
     */
    @Override
    public String getYearlyPaymentReport(int year) {
        StringBuilder report = new StringBuilder();

        try {
            // Tong so thanh toan
            long paymentCount = countByYear(year);

            // Tong tien thanh toan
            BigDecimal totalAmount = calculateTotalAmountByYear(year);

            // So tien trung binh
            BigDecimal avgAmount = calculateAverageAmountByYear(year);

            // Phan bo theo phuong thuc
            String methodSql = "SELECT payment_method, COUNT(*) as count, SUM(amount) as total " +
                    "FROM " + getTableName() +
                    " WHERE YEAR(payment_date) = ? " +
                    "GROUP BY payment_method ORDER BY total DESC";

            report.append("=== BAO CAO THANH TOAN NAM ").append(year).append(" ===\n");
            report.append("Tong so thanh toan: ").append(paymentCount).append("\n");
            report.append("Tong tien thanh toan: ").append(totalAmount).append(" VND\n");
            report.append("So tien trung binh: ").append(avgAmount).append(" VND\n");
            report.append("\nPhan bo theo phuong thuc:\n");

            try (PreparedStatement stmt = connection.prepareStatement(methodSql)) {
                stmt.setInt(1, year);
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        report.append("- ").append(rs.getString("payment_method"))
                                .append(": ").append(rs.getInt("count")).append(" giao dich, ")
                                .append(rs.getBigDecimal("total")).append(" VND\n");
                    }
                }
            }

            report.append("=====================================");

        } catch (SQLException e) {
            report.append("Loi khi tao bao cao thanh toan nam: ").append(e.getMessage());
        }

        return report.toString();
    }

    /**
     * Lay bao cao thanh toan theo phuong thuc
     */
    @Override
    public String getPaymentMethodReport(SalaryPayment.PaymentMethod paymentMethod, LocalDate startDate,
            LocalDate endDate) {
        if (paymentMethod == null || startDate == null || endDate == null) {
            return "Tham so khong hop le";
        }

        StringBuilder report = new StringBuilder();

        try {
            // Tong so thanh toan
            String countSql = "SELECT COUNT(*) FROM " + getTableName() +
                    " WHERE payment_method = ? AND payment_date BETWEEN ? AND ?";
            long paymentCount = 0;
            try (PreparedStatement stmt = connection.prepareStatement(countSql)) {
                stmt.setString(1, paymentMethod.toString());
                stmt.setDate(2, java.sql.Date.valueOf(startDate));
                stmt.setDate(3, java.sql.Date.valueOf(endDate));
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        paymentCount = rs.getLong(1);
                    }
                }
            }

            // Tong tien thanh toan
            BigDecimal totalAmount = calculateTotalAmountByMethodAndDateRange(paymentMethod, startDate, endDate);

            // So tien trung binh
            String avgSql = "SELECT COALESCE(AVG(amount), 0) FROM " + getTableName() +
                    " WHERE payment_method = ? AND payment_date BETWEEN ? AND ?";
            BigDecimal avgAmount = BigDecimal.ZERO;
            try (PreparedStatement stmt = connection.prepareStatement(avgSql)) {
                stmt.setString(1, paymentMethod.toString());
                stmt.setDate(2, java.sql.Date.valueOf(startDate));
                stmt.setDate(3, java.sql.Date.valueOf(endDate));
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        avgAmount = rs.getBigDecimal(1);
                    }
                }
            }

            report.append("=== BAO CAO THANH TOAN ").append(paymentMethod.toString())
                    .append(" ").append(startDate).append(" - ").append(endDate).append(" ===\n");
            report.append("Tong so thanh toan: ").append(paymentCount).append("\n");
            report.append("Tong tien thanh toan: ").append(totalAmount).append(" VND\n");
            report.append("So tien trung binh: ").append(avgAmount).append(" VND\n");
            report.append("==========================================");

        } catch (SQLException e) {
            report.append("Loi khi tao bao cao thanh toan theo phuong thuc: ").append(e.getMessage());
        }

        return report.toString();
    }

    /**
     * Lay thong ke thanh toan
     */
    @Override
    public String getPaymentStatistics(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            return "Khoang thoi gian khong hop le";
        }

        StringBuilder stats = new StringBuilder();

        try {
            // Tong so ban ghi thanh toan
            String totalSql = "SELECT COUNT(*) FROM " + getTableName() +
                    " WHERE payment_date BETWEEN ? AND ?";
            long totalRecords = 0;
            try (PreparedStatement stmt = connection.prepareStatement(totalSql)) {
                stmt.setDate(1, java.sql.Date.valueOf(startDate));
                stmt.setDate(2, java.sql.Date.valueOf(endDate));
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        totalRecords = rs.getLong(1);
                    }
                }
            }

            // Tong tien thanh toan
            BigDecimal totalAmount = calculateTotalAmountByDateRange(startDate, endDate);

            // Phan bo theo phuong thuc
            String methodSql = "SELECT payment_method, COUNT(*) as count, SUM(amount) as total " +
                    "FROM " + getTableName() +
                    " WHERE payment_date BETWEEN ? AND ? " +
                    "GROUP BY payment_method ORDER BY total DESC";

            stats.append("=== THONG KE THANH TOAN ").append(startDate).append(" - ").append(endDate).append(" ===\n");
            stats.append("Tong so ban ghi: ").append(totalRecords).append("\n");
            stats.append("Tong tien thanh toan: ").append(totalAmount).append(" VND\n");
            stats.append("\nPhan bo theo phuong thuc:\n");

            try (PreparedStatement stmt = connection.prepareStatement(methodSql)) {
                stmt.setDate(1, java.sql.Date.valueOf(startDate));
                stmt.setDate(2, java.sql.Date.valueOf(endDate));
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        stats.append("- ").append(rs.getString("payment_method"))
                                .append(": ").append(rs.getInt("count")).append(" giao dich, ")
                                .append(rs.getBigDecimal("total")).append(" VND\n");
                    }
                }
            }

            stats.append("==========================================");

        } catch (SQLException e) {
            stats.append("Loi khi lay thong ke thanh toan: ").append(e.getMessage());
        }

        return stats.toString();
    }
}
