package dao.impl;

import dao.BaseDAO;
import dao.SalaryDAO;
import model.Salary;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation cua SalaryDAO
 * Ke thua tu BaseDAO va implements SalaryDAO interface
 */
public class SalaryDAOImpl extends BaseDAO<Salary> implements SalaryDAO {

    @Override
    protected String getTableName() {
        return "salary";
    }

    @Override
    protected Salary mapResultSetToEntity(ResultSet rs) throws SQLException {
        Salary salary = new Salary();
        salary.setId(rs.getInt("id"));
        salary.setEmployeeId(rs.getInt("employee_id"));
        salary.setSalaryMonth(rs.getInt("salary_month"));
        salary.setSalaryYear(rs.getInt("salary_year"));
        salary.setBaseSalary(rs.getBigDecimal("base_salary"));
        salary.setTotalHours(rs.getBigDecimal("total_hours"));
        salary.setOvertimeHours(rs.getBigDecimal("overtime_hours"));
        salary.setHourlyRate(rs.getBigDecimal("hourly_rate"));
        salary.setOvertimeRate(rs.getBigDecimal("overtime_rate"));
        salary.setGrossSalary(rs.getBigDecimal("gross_salary"));
        salary.setAllowance(rs.getBigDecimal("allowance"));
        salary.setBonus(rs.getBigDecimal("bonus"));
        salary.setDeduction(rs.getBigDecimal("deduction"));
        salary.setNetSalary(rs.getBigDecimal("net_salary"));
        salary.setStatus(Salary.SalaryStatus.valueOf(rs.getString("status")));
        salary.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        salary.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        return salary;
    }

    @Override
    protected PreparedStatement createInsertStatement(Salary entity) throws SQLException {
        String sql = "INSERT INTO " + getTableName() +
                " (employee_id, salary_month, salary_year, base_salary, total_hours, " +
                "overtime_hours, hourly_rate, overtime_rate, gross_salary, allowance, " +
                "bonus, deduction, net_salary, status, created_at, updated_at) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setInt(1, entity.getEmployeeId());
        stmt.setInt(2, entity.getSalaryMonth());
        stmt.setInt(3, entity.getSalaryYear());
        stmt.setBigDecimal(4, entity.getBaseSalary());
        stmt.setBigDecimal(5, entity.getTotalHours());
        stmt.setBigDecimal(6, entity.getOvertimeHours());
        stmt.setBigDecimal(7, entity.getHourlyRate());
        stmt.setBigDecimal(8, entity.getOvertimeRate());
        stmt.setBigDecimal(9, entity.getGrossSalary());
        stmt.setBigDecimal(10, entity.getAllowance());
        stmt.setBigDecimal(11, entity.getBonus());
        stmt.setBigDecimal(12, entity.getDeduction());
        stmt.setBigDecimal(13, entity.getNetSalary());
        stmt.setString(14, entity.getStatus().toString());
        stmt.setTimestamp(15, java.sql.Timestamp.valueOf(entity.getCreatedAt()));
        stmt.setTimestamp(16, java.sql.Timestamp.valueOf(entity.getUpdatedAt()));

        return stmt;
    }

    @Override
    protected PreparedStatement createUpdateStatement(Salary entity) throws SQLException {
        String sql = "UPDATE " + getTableName() +
                " SET employee_id=?, salary_month=?, salary_year=?, base_salary=?, " +
                "total_hours=?, overtime_hours=?, hourly_rate=?, overtime_rate=?, " +
                "gross_salary=?, allowance=?, bonus=?, deduction=?, net_salary=?, " +
                "status=?, updated_at=? WHERE id=?";

        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setInt(1, entity.getEmployeeId());
        stmt.setInt(2, entity.getSalaryMonth());
        stmt.setInt(3, entity.getSalaryYear());
        stmt.setBigDecimal(4, entity.getBaseSalary());
        stmt.setBigDecimal(5, entity.getTotalHours());
        stmt.setBigDecimal(6, entity.getOvertimeHours());
        stmt.setBigDecimal(7, entity.getHourlyRate());
        stmt.setBigDecimal(8, entity.getOvertimeRate());
        stmt.setBigDecimal(9, entity.getGrossSalary());
        stmt.setBigDecimal(10, entity.getAllowance());
        stmt.setBigDecimal(11, entity.getBonus());
        stmt.setBigDecimal(12, entity.getDeduction());
        stmt.setBigDecimal(13, entity.getNetSalary());
        stmt.setString(14, entity.getStatus().toString());
        stmt.setTimestamp(15, java.sql.Timestamp.valueOf(entity.getUpdatedAt()));
        stmt.setInt(16, entity.getId());

        return stmt;
    }

    // ========================================
    // IMPLEMENT CAC METHOD TU SALARYDAO
    // ========================================

    /**
     * Tim luong theo nhan vien va thang/nam
     */
    @Override
    public Salary findByEmployeeAndPeriod(Integer employeeId, Integer salaryMonth, Integer salaryYear) {
        if (employeeId == null || employeeId <= 0 || salaryMonth == null || salaryYear == null) {
            return null;
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE employee_id = ? AND salary_month = ? AND salary_year = ?";
        List<Salary> results = executeQuery(sql, employeeId, salaryMonth, salaryYear);
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Tim tat ca luong cua mot nhan vien
     */
    @Override
    public List<Salary> findByEmployee(Integer employeeId) {
        if (employeeId == null || employeeId <= 0) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE employee_id = ? ORDER BY salary_year DESC, salary_month DESC";
        return executeQuery(sql, employeeId);
    }

    /**
     * Tim luong cua nhan vien trong khoang thoi gian
     */
    @Override
    public List<Salary> findByEmployeeAndPeriodRange(Integer employeeId, Integer startMonth, Integer startYear,
            Integer endMonth, Integer endYear) {
        if (employeeId == null || employeeId <= 0 || startMonth == null || startYear == null ||
                endMonth == null || endYear == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE employee_id = ? AND " +
                "((salary_year = ? AND salary_month >= ?) OR " +
                " (salary_year > ? AND salary_year < ?) OR " +
                " (salary_year = ? AND salary_month <= ?)) " +
                "ORDER BY salary_year DESC, salary_month DESC";
        return executeQuery(sql, employeeId, startYear, startMonth, startYear, endYear, endYear, endMonth);
    }

    /**
     * Tim luong theo thang/nam
     */
    @Override
    public List<Salary> findByPeriod(Integer salaryMonth, Integer salaryYear) {
        if (salaryMonth == null || salaryYear == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE salary_month = ? AND salary_year = ? ORDER BY employee_id";
        return executeQuery(sql, salaryMonth, salaryYear);
    }

    /**
     * Tim luong trong khoang thoi gian
     */
    @Override
    public List<Salary> findByPeriodRange(Integer startMonth, Integer startYear, Integer endMonth, Integer endYear) {
        if (startMonth == null || startYear == null || endMonth == null || endYear == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE ((salary_year = ? AND salary_month >= ?) OR " +
                " (salary_year > ? AND salary_year < ?) OR " +
                " (salary_year = ? AND salary_month <= ?)) " +
                "ORDER BY salary_year DESC, salary_month DESC, employee_id";
        return executeQuery(sql, startYear, startMonth, startYear, endYear, endYear, endMonth);
    }

    /**
     * Tim luong theo trang thai
     */
    @Override
    public List<Salary> findByStatus(Salary.SalaryStatus status) {
        if (status == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE status = ? ORDER BY salary_year DESC, salary_month DESC";
        return executeQuery(sql, status.toString());
    }

    /**
     * Tim luong theo trang thai trong khoang thoi gian
     */
    @Override
    public List<Salary> findByStatusAndPeriodRange(Salary.SalaryStatus status, Integer startMonth, Integer startYear,
            Integer endMonth, Integer endYear) {
        if (status == null || startMonth == null || startYear == null || endMonth == null || endYear == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE status = ? AND " +
                "((salary_year = ? AND salary_month >= ?) OR " +
                " (salary_year > ? AND salary_year < ?) OR " +
                " (salary_year = ? AND salary_month <= ?)) " +
                "ORDER BY salary_year DESC, salary_month DESC";
        return executeQuery(sql, status.toString(), startYear, startMonth, startYear, endYear, endYear, endMonth);
    }

    /**
     * Tim luong cho duyet
     */
    @Override
    public List<Salary> findPendingSalaries() {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE status = 'PENDING' ORDER BY salary_year DESC, salary_month DESC";
        return executeQuery(sql);
    }

    /**
     * Tim luong da duoc duyet
     */
    @Override
    public List<Salary> findApprovedSalaries() {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE status = 'APPROVED' ORDER BY salary_year DESC, salary_month DESC";
        return executeQuery(sql);
    }

    /**
     * Tim luong da thanh toan
     */
    @Override
    public List<Salary> findPaidSalaries() {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE status = 'PAID' ORDER BY salary_year DESC, salary_month DESC";
        return executeQuery(sql);
    }

    /**
     * Tim luong theo muc luong
     */
    @Override
    public List<Salary> findBySalaryRange(BigDecimal minSalary, BigDecimal maxSalary) {
        if (minSalary == null && maxSalary == null) {
            return new ArrayList<>();
        }

        StringBuilder sql = new StringBuilder("SELECT * FROM " + getTableName() + " WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (minSalary != null) {
            sql.append(" AND net_salary >= ?");
            params.add(minSalary);
        }

        if (maxSalary != null) {
            sql.append(" AND net_salary <= ?");
            params.add(maxSalary);
        }

        sql.append(" ORDER BY net_salary DESC");

        return executeQuery(sql.toString(), params.toArray());
    }

    /**
     * Tim luong co phu cap
     */
    @Override
    public List<Salary> findByAllowance(BigDecimal minAllowance) {
        if (minAllowance == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE allowance >= ? ORDER BY allowance DESC";
        return executeQuery(sql, minAllowance);
    }

    /**
     * Tim luong co thuong
     */
    @Override
    public List<Salary> findByBonus(BigDecimal minBonus) {
        if (minBonus == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE bonus >= ? ORDER BY bonus DESC";
        return executeQuery(sql, minBonus);
    }

    /**
     * Tim luong co khau tru
     */
    @Override
    public List<Salary> findByDeduction(BigDecimal minDeduction) {
        if (minDeduction == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE deduction >= ? ORDER BY deduction DESC";
        return executeQuery(sql, minDeduction);
    }

    /**
     * Tim luong co lam them gio
     */
    @Override
    public List<Salary> findByOvertimeHours(BigDecimal minOvertimeHours) {
        if (minOvertimeHours == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE overtime_hours >= ? ORDER BY overtime_hours DESC";
        return executeQuery(sql, minOvertimeHours);
    }

    /**
     * Tim luong theo so gio lam viec
     */
    @Override
    public List<Salary> findByWorkHoursRange(BigDecimal minHours, BigDecimal maxHours) {
        if (minHours == null && maxHours == null) {
            return new ArrayList<>();
        }

        StringBuilder sql = new StringBuilder("SELECT * FROM " + getTableName() + " WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (minHours != null) {
            sql.append(" AND total_hours >= ?");
            params.add(minHours);
        }

        if (maxHours != null) {
            sql.append(" AND total_hours <= ?");
            params.add(maxHours);
        }

        sql.append(" ORDER BY total_hours DESC");

        return executeQuery(sql.toString(), params.toArray());
    }

    /**
     * Tim luong theo nam
     */
    @Override
    public List<Salary> findByYear(Integer salaryYear) {
        if (salaryYear == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE salary_year = ? ORDER BY salary_month DESC";
        return executeQuery(sql, salaryYear);
    }

    /**
     * Tim luong theo thang
     */
    @Override
    public List<Salary> findByMonth(Integer salaryMonth) {
        if (salaryMonth == null || salaryMonth < 1 || salaryMonth > 12) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE salary_month = ? ORDER BY salary_year DESC";
        return executeQuery(sql, salaryMonth);
    }

    /**
     * Dem so luong theo trang thai
     */
    @Override
    public long countByStatus(Salary.SalaryStatus status) {
        if (status == null) {
            return 0;
        }

        String sql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE status = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, status.toString());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi dem luong theo trang thai: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Dem so luong trong thang/nam
     */
    @Override
    public long countByPeriod(Integer salaryMonth, Integer salaryYear) {
        if (salaryMonth == null || salaryYear == null) {
            return 0;
        }

        String sql = "SELECT COUNT(*) FROM " + getTableName() +
                " WHERE salary_month = ? AND salary_year = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, salaryMonth);
            stmt.setInt(2, salaryYear);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi dem luong theo thang/nam: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Dem so luong trong nam
     */
    @Override
    public long countByYear(Integer salaryYear) {
        if (salaryYear == null) {
            return 0;
        }

        String sql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE salary_year = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, salaryYear);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi dem luong theo nam: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Tinh tong luong theo thang/nam
     */
    @Override
    public BigDecimal calculateTotalSalaryByPeriod(Integer salaryMonth, Integer salaryYear) {
        if (salaryMonth == null || salaryYear == null) {
            return BigDecimal.ZERO;
        }

        String sql = "SELECT COALESCE(SUM(net_salary), 0) FROM " + getTableName() +
                " WHERE salary_month = ? AND salary_year = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, salaryMonth);
            stmt.setInt(2, salaryYear);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi tinh tong luong theo thang/nam: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    /**
     * Tinh tong luong theo nam
     */
    @Override
    public BigDecimal calculateTotalSalaryByYear(Integer salaryYear) {
        if (salaryYear == null) {
            return BigDecimal.ZERO;
        }

        String sql = "SELECT COALESCE(SUM(net_salary), 0) FROM " + getTableName() +
                " WHERE salary_year = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, salaryYear);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi tinh tong luong theo nam: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    /**
     * Tinh luong trung binh theo thang/nam
     */
    @Override
    public BigDecimal calculateAverageSalaryByPeriod(Integer salaryMonth, Integer salaryYear) {
        if (salaryMonth == null || salaryYear == null) {
            return BigDecimal.ZERO;
        }

        String sql = "SELECT COALESCE(AVG(net_salary), 0) FROM " + getTableName() +
                " WHERE salary_month = ? AND salary_year = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, salaryMonth);
            stmt.setInt(2, salaryYear);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi tinh luong trung binh theo thang/nam: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    /**
     * Tinh tong phu cap theo thang/nam
     */
    @Override
    public BigDecimal calculateTotalAllowanceByPeriod(Integer salaryMonth, Integer salaryYear) {
        if (salaryMonth == null || salaryYear == null) {
            return BigDecimal.ZERO;
        }

        String sql = "SELECT COALESCE(SUM(allowance), 0) FROM " + getTableName() +
                " WHERE salary_month = ? AND salary_year = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, salaryMonth);
            stmt.setInt(2, salaryYear);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi tinh tong phu cap theo thang/nam: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    /**
     * Tinh tong thuong theo thang/nam
     */
    @Override
    public BigDecimal calculateTotalBonusByPeriod(Integer salaryMonth, Integer salaryYear) {
        if (salaryMonth == null || salaryYear == null) {
            return BigDecimal.ZERO;
        }

        String sql = "SELECT COALESCE(SUM(bonus), 0) FROM " + getTableName() +
                " WHERE salary_month = ? AND salary_year = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, salaryMonth);
            stmt.setInt(2, salaryYear);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi tinh tong thuong theo thang/nam: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    /**
     * Tinh tong khau tru theo thang/nam
     */
    @Override
    public BigDecimal calculateTotalDeductionByPeriod(Integer salaryMonth, Integer salaryYear) {
        if (salaryMonth == null || salaryYear == null) {
            return BigDecimal.ZERO;
        }

        String sql = "SELECT COALESCE(SUM(deduction), 0) FROM " + getTableName() +
                " WHERE salary_month = ? AND salary_year = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, salaryMonth);
            stmt.setInt(2, salaryYear);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi tinh tong khau tru theo thang/nam: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    /**
     * Kiem tra nhan vien da co luong trong thang/nam chua
     */
    @Override
    public boolean hasSalaryRecord(Integer employeeId, Integer salaryMonth, Integer salaryYear) {
        if (employeeId == null || employeeId <= 0 || salaryMonth == null || salaryYear == null) {
            return false;
        }

        String sql = "SELECT COUNT(*) FROM " + getTableName() +
                " WHERE employee_id = ? AND salary_month = ? AND salary_year = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, employeeId);
            stmt.setInt(2, salaryMonth);
            stmt.setInt(3, salaryYear);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi kiem tra luong nhan vien: " + e.getMessage());
        }
        return false;
    }

    /**
     * Cap nhat trang thai luong
     */
    @Override
    public boolean updateStatus(Integer salaryId, Salary.SalaryStatus status) {
        if (salaryId == null || salaryId <= 0 || status == null) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET status = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, status.toString());
            stmt.setInt(2, salaryId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat trang thai luong: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat phu cap
     */
    @Override
    public boolean updateAllowance(Integer salaryId, BigDecimal allowance) {
        if (salaryId == null || salaryId <= 0 || allowance == null || allowance.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET allowance = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBigDecimal(1, allowance);
            stmt.setInt(2, salaryId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat phu cap: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat thuong
     */
    @Override
    public boolean updateBonus(Integer salaryId, BigDecimal bonus) {
        if (salaryId == null || salaryId <= 0 || bonus == null || bonus.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET bonus = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBigDecimal(1, bonus);
            stmt.setInt(2, salaryId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat thuong: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat khau tru
     */
    @Override
    public boolean updateDeduction(Integer salaryId, BigDecimal deduction) {
        if (salaryId == null || salaryId <= 0 || deduction == null || deduction.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET deduction = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBigDecimal(1, deduction);
            stmt.setInt(2, salaryId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat khau tru: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat luong co ban
     */
    @Override
    public boolean updateBaseSalary(Integer salaryId, BigDecimal baseSalary) {
        if (salaryId == null || salaryId <= 0 || baseSalary == null || baseSalary.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET base_salary = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBigDecimal(1, baseSalary);
            stmt.setInt(2, salaryId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat luong co ban: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat so gio lam viec
     */
    @Override
    public boolean updateWorkHours(Integer salaryId, BigDecimal totalHours, BigDecimal overtimeHours) {
        if (salaryId == null || salaryId <= 0 || totalHours == null || overtimeHours == null) {
            return false;
        }

        if (totalHours.compareTo(BigDecimal.ZERO) < 0 || overtimeHours.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET total_hours = ?, overtime_hours = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBigDecimal(1, totalHours);
            stmt.setBigDecimal(2, overtimeHours);
            stmt.setInt(3, salaryId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat so gio lam viec: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat muc luong theo gio
     */
    @Override
    public boolean updateHourlyRates(Integer salaryId, BigDecimal hourlyRate, BigDecimal overtimeRate) {
        if (salaryId == null || salaryId <= 0 || hourlyRate == null || overtimeRate == null) {
            return false;
        }

        if (hourlyRate.compareTo(BigDecimal.ZERO) < 0 || overtimeRate.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET hourly_rate = ?, overtime_rate = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBigDecimal(1, hourlyRate);
            stmt.setBigDecimal(2, overtimeRate);
            stmt.setInt(3, salaryId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat muc luong theo gio: " + e.getMessage());
            return false;
        }
    }

    /**
     * Tinh toan lai luong
     */
    @Override
    public boolean recalculateSalary(Integer salaryId) {
        if (salaryId == null || salaryId <= 0) {
            return false;
        }

        // Lay thong tin luong hien tai
        Salary salary = findById(salaryId);
        if (salary == null) {
            return false;
        }

        // Tinh toan lai cac gia tri
        salary.recalculate();

        // Cap nhat vao database
        String sql = "UPDATE " + getTableName() +
                " SET gross_salary = ?, net_salary = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBigDecimal(1, salary.getGrossSalary());
            stmt.setBigDecimal(2, salary.getNetSalary());
            stmt.setInt(3, salaryId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi tinh toan lai luong: " + e.getMessage());
            return false;
        }
    }

    /**
     * Tim kiem luong theo nhieu tieu chi
     */
    @Override
    public List<Salary> searchSalaries(Integer employeeId, Salary.SalaryStatus status,
            Integer salaryMonth, Integer salaryYear,
            BigDecimal minSalary, BigDecimal maxSalary) {
        StringBuilder sql = new StringBuilder("SELECT * FROM " + getTableName() + " WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (employeeId != null && employeeId > 0) {
            sql.append(" AND employee_id = ?");
            params.add(employeeId);
        }

        if (status != null) {
            sql.append(" AND status = ?");
            params.add(status.toString());
        }

        if (salaryMonth != null) {
            sql.append(" AND salary_month = ?");
            params.add(salaryMonth);
        }

        if (salaryYear != null) {
            sql.append(" AND salary_year = ?");
            params.add(salaryYear);
        }

        if (minSalary != null) {
            sql.append(" AND net_salary >= ?");
            params.add(minSalary);
        }

        if (maxSalary != null) {
            sql.append(" AND net_salary <= ?");
            params.add(maxSalary);
        }

        sql.append(" ORDER BY salary_year DESC, salary_month DESC, employee_id");

        return executeQuery(sql.toString(), params.toArray());
    }

    /**
     * Lay bao cao luong theo thang
     */
    @Override
    public String getMonthlySalaryReport(Integer salaryMonth, Integer salaryYear) {
        if (salaryMonth == null || salaryYear == null) {
            return "Thang/nam luong khong hop le";
        }

        StringBuilder report = new StringBuilder();

        try {
            // Tong so nhan vien co luong
            String countSql = "SELECT COUNT(*) FROM " + getTableName() +
                    " WHERE salary_month = ? AND salary_year = ?";
            long employeeCount = 0;
            try (PreparedStatement stmt = connection.prepareStatement(countSql)) {
                stmt.setInt(1, salaryMonth);
                stmt.setInt(2, salaryYear);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        employeeCount = rs.getLong(1);
                    }
                }
            }

            // Tong luong
            BigDecimal totalSalary = calculateTotalSalaryByPeriod(salaryMonth, salaryYear);

            // Luong trung binh
            BigDecimal avgSalary = calculateAverageSalaryByPeriod(salaryMonth, salaryYear);

            // Tong phu cap
            BigDecimal totalAllowance = calculateTotalAllowanceByPeriod(salaryMonth, salaryYear);

            // Tong thuong
            BigDecimal totalBonus = calculateTotalBonusByPeriod(salaryMonth, salaryYear);

            // Tong khau tru
            BigDecimal totalDeduction = calculateTotalDeductionByPeriod(salaryMonth, salaryYear);

            report.append("=== BAO CAO LUONG THANG ").append(salaryMonth).append("/").append(salaryYear)
                    .append(" ===\n");
            report.append("So nhan vien: ").append(employeeCount).append("\n");
            report.append("Tong luong: ").append(totalSalary).append(" VND\n");
            report.append("Luong trung binh: ").append(avgSalary).append(" VND\n");
            report.append("Tong phu cap: ").append(totalAllowance).append(" VND\n");
            report.append("Tong thuong: ").append(totalBonus).append(" VND\n");
            report.append("Tong khau tru: ").append(totalDeduction).append(" VND\n");
            report.append("==========================================");

        } catch (SQLException e) {
            report.append("Loi khi tao bao cao luong thang: ").append(e.getMessage());
        }

        return report.toString();
    }

    /**
     * Lay bao cao luong theo nam
     */
    @Override
    public String getYearlySalaryReport(Integer salaryYear) {
        if (salaryYear == null) {
            return "Nam luong khong hop le";
        }

        StringBuilder report = new StringBuilder();

        try {
            // Tong so nhan vien co luong
            String countSql = "SELECT COUNT(*) FROM " + getTableName() +
                    " WHERE salary_year = ?";
            long employeeCount = 0;
            try (PreparedStatement stmt = connection.prepareStatement(countSql)) {
                stmt.setInt(1, salaryYear);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        employeeCount = rs.getLong(1);
                    }
                }
            }

            // Tong luong
            BigDecimal totalSalary = calculateTotalSalaryByYear(salaryYear);

            // Luong trung binh
            String avgSql = "SELECT COALESCE(AVG(net_salary), 0) FROM " + getTableName() +
                    " WHERE salary_year = ?";
            BigDecimal avgSalary = BigDecimal.ZERO;
            try (PreparedStatement stmt = connection.prepareStatement(avgSql)) {
                stmt.setInt(1, salaryYear);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        avgSalary = rs.getBigDecimal(1);
                    }
                }
            }

            // Tong phu cap
            String allowanceSql = "SELECT COALESCE(SUM(allowance), 0) FROM " + getTableName() +
                    " WHERE salary_year = ?";
            BigDecimal totalAllowance = BigDecimal.ZERO;
            try (PreparedStatement stmt = connection.prepareStatement(allowanceSql)) {
                stmt.setInt(1, salaryYear);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        totalAllowance = rs.getBigDecimal(1);
                    }
                }
            }

            // Tong thuong
            String bonusSql = "SELECT COALESCE(SUM(bonus), 0) FROM " + getTableName() +
                    " WHERE salary_year = ?";
            BigDecimal totalBonus = BigDecimal.ZERO;
            try (PreparedStatement stmt = connection.prepareStatement(bonusSql)) {
                stmt.setInt(1, salaryYear);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        totalBonus = rs.getBigDecimal(1);
                    }
                }
            }

            // Tong khau tru
            String deductionSql = "SELECT COALESCE(SUM(deduction), 0) FROM " + getTableName() +
                    " WHERE salary_year = ?";
            BigDecimal totalDeduction = BigDecimal.ZERO;
            try (PreparedStatement stmt = connection.prepareStatement(deductionSql)) {
                stmt.setInt(1, salaryYear);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        totalDeduction = rs.getBigDecimal(1);
                    }
                }
            }

            report.append("=== BAO CAO LUONG NAM ").append(salaryYear).append(" ===\n");
            report.append("So nhan vien: ").append(employeeCount).append("\n");
            report.append("Tong luong: ").append(totalSalary).append(" VND\n");
            report.append("Luong trung binh: ").append(avgSalary).append(" VND\n");
            report.append("Tong phu cap: ").append(totalAllowance).append(" VND\n");
            report.append("Tong thuong: ").append(totalBonus).append(" VND\n");
            report.append("Tong khau tru: ").append(totalDeduction).append(" VND\n");
            report.append("=====================================");

        } catch (SQLException e) {
            report.append("Loi khi tao bao cao luong nam: ").append(e.getMessage());
        }

        return report.toString();
    }

    /**
     * Lay thong ke luong
     */
    @Override
    public String getSalaryStatistics(Integer startMonth, Integer startYear, Integer endMonth, Integer endYear) {
        if (startMonth == null || startYear == null || endMonth == null || endYear == null) {
            return "Khoang thoi gian khong hop le";
        }

        StringBuilder stats = new StringBuilder();

        try {
            // Tong so ban ghi luong
            String totalSql = "SELECT COUNT(*) FROM " + getTableName() +
                    " WHERE ((salary_year = ? AND salary_month >= ?) OR " +
                    " (salary_year > ? AND salary_year < ?) OR " +
                    " (salary_year = ? AND salary_month <= ?))";
            long totalRecords = 0;
            try (PreparedStatement stmt = connection.prepareStatement(totalSql)) {
                stmt.setInt(1, startYear);
                stmt.setInt(2, startMonth);
                stmt.setInt(3, startYear);
                stmt.setInt(4, endYear);
                stmt.setInt(5, endYear);
                stmt.setInt(6, endMonth);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        totalRecords = rs.getLong(1);
                    }
                }
            }

            // Phan bo theo trang thai
            String statusSql = "SELECT status, COUNT(*) as count FROM " + getTableName() +
                    " WHERE ((salary_year = ? AND salary_month >= ?) OR " +
                    " (salary_year > ? AND salary_year < ?) OR " +
                    " (salary_year = ? AND salary_month <= ?)) " +
                    "GROUP BY status ORDER BY count DESC";

            stats.append("=== THONG KE LUONG ").append(startMonth).append("/").append(startYear)
                    .append(" - ").append(endMonth).append("/").append(endYear).append(" ===\n");
            stats.append("Tong so ban ghi: ").append(totalRecords).append("\n");
            stats.append("\nPhan bo theo trang thai:\n");

            try (PreparedStatement stmt = connection.prepareStatement(statusSql)) {
                stmt.setInt(1, startYear);
                stmt.setInt(2, startMonth);
                stmt.setInt(3, startYear);
                stmt.setInt(4, endYear);
                stmt.setInt(5, endYear);
                stmt.setInt(6, endMonth);
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        stats.append("- ").append(rs.getString("status"))
                                .append(": ").append(rs.getInt("count")).append(" ban ghi\n");
                    }
                }
            }

            stats.append("==========================================");

        } catch (SQLException e) {
            stats.append("Loi khi lay thong ke luong: ").append(e.getMessage());
        }

        return stats.toString();
    }
}
