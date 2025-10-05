package dao.impl;

import dao.BaseDAO;
import dao.EmployeeDAO;
import model.Employee;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation cua EmployeeDAO
 * Ke thua tu BaseDAO va implements EmployeeDAO interface
 */
public class EmployeeDAOImpl extends BaseDAO<Employee> implements EmployeeDAO {

    @Override
    protected String getTableName() {
        return "employees";
    }

    @Override
    protected Employee mapResultSetToEntity(ResultSet rs) throws SQLException {
        Employee employee = new Employee();
        employee.setId(rs.getInt("id"));
        employee.setEmployeeCode(rs.getString("employee_code"));
        employee.setFullName(rs.getString("full_name"));
        employee.setEmail(rs.getString("email"));
        employee.setPhone(rs.getString("phone"));
        employee.setAddress(rs.getString("address"));

        java.sql.Date dateOfBirth = rs.getDate("date_of_birth");
        if (dateOfBirth != null) {
            employee.setDateOfBirth(dateOfBirth.toLocalDate());
        }

        employee.setHireDate(rs.getDate("hire_date").toLocalDate());
        employee.setPosition(rs.getString("position"));
        employee.setDepartmentId(rs.getInt("department_id"));
        employee.setShiftId(rs.getInt("shift_id"));
        employee.setBaseSalary(rs.getBigDecimal("base_salary"));
        employee.setStatus(Employee.EmployeeStatus.valueOf(rs.getString("status")));
        employee.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        employee.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        return employee;
    }

    @Override
    protected PreparedStatement createInsertStatement(Employee entity) throws SQLException {
        String sql = "INSERT INTO " + getTableName() +
                " (employee_code, full_name, email, phone, address, date_of_birth, " +
                "hire_date, position, department_id, shift_id, base_salary, status, created_at, updated_at) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, entity.getEmployeeCode());
        stmt.setString(2, entity.getFullName());
        stmt.setString(3, entity.getEmail());
        stmt.setString(4, entity.getPhone());
        stmt.setString(5, entity.getAddress());

        if (entity.getDateOfBirth() != null) {
            stmt.setDate(6, java.sql.Date.valueOf(entity.getDateOfBirth()));
        } else {
            stmt.setNull(6, java.sql.Types.DATE);
        }

        stmt.setDate(7, java.sql.Date.valueOf(entity.getHireDate()));
        stmt.setString(8, entity.getPosition());
        stmt.setInt(9, entity.getDepartmentId());
        stmt.setInt(10, entity.getShiftId());
        stmt.setBigDecimal(11, entity.getBaseSalary());
        stmt.setString(12, entity.getStatus().toString());
        stmt.setTimestamp(13, java.sql.Timestamp.valueOf(entity.getCreatedAt()));
        stmt.setTimestamp(14, java.sql.Timestamp.valueOf(entity.getUpdatedAt()));

        return stmt;
    }

    @Override
    protected PreparedStatement createUpdateStatement(Employee entity) throws SQLException {
        String sql = "UPDATE " + getTableName() +
                " SET employee_code=?, full_name=?, email=?, phone=?, address=?, " +
                "date_of_birth=?, hire_date=?, position=?, department_id=?, shift_id=?, " +
                "base_salary=?, status=?, updated_at=? WHERE id=?";

        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, entity.getEmployeeCode());
        stmt.setString(2, entity.getFullName());
        stmt.setString(3, entity.getEmail());
        stmt.setString(4, entity.getPhone());
        stmt.setString(5, entity.getAddress());

        if (entity.getDateOfBirth() != null) {
            stmt.setDate(6, java.sql.Date.valueOf(entity.getDateOfBirth()));
        } else {
            stmt.setNull(6, java.sql.Types.DATE);
        }

        stmt.setDate(7, java.sql.Date.valueOf(entity.getHireDate()));
        stmt.setString(8, entity.getPosition());
        stmt.setInt(9, entity.getDepartmentId());
        stmt.setInt(10, entity.getShiftId());
        stmt.setBigDecimal(11, entity.getBaseSalary());
        stmt.setString(12, entity.getStatus().toString());
        stmt.setTimestamp(13, java.sql.Timestamp.valueOf(entity.getUpdatedAt()));
        stmt.setInt(14, entity.getId());

        return stmt;
    }

    // ========================================
    // IMPLEMENT CAC METHOD TU EMPLOYEEDAO
    // ========================================

    /**
     * Tim nhan vien theo ma nhan vien
     */
    @Override
    public Employee findByEmployeeCode(String employeeCode) {
        if (employeeCode == null || employeeCode.trim().isEmpty()) {
            return null;
        }

        String sql = "SELECT * FROM " + getTableName() + " WHERE employee_code = ?";
        List<Employee> results = executeQuery(sql, employeeCode.trim());
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Tim nhan vien theo email
     */
    @Override
    public Employee findByEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return null;
        }

        String sql = "SELECT * FROM " + getTableName() + " WHERE email = ?";
        List<Employee> results = executeQuery(sql, email.trim());
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Tim nhan vien theo so dien thoai
     */
    @Override
    public Employee findByPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return null;
        }

        String sql = "SELECT * FROM " + getTableName() + " WHERE phone = ?";
        List<Employee> results = executeQuery(sql, phone.trim());
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Tim nhan vien theo ho ten
     */
    @Override
    public List<Employee> findByFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() + " WHERE full_name LIKE ? ORDER BY full_name";
        return executeQuery(sql, "%" + fullName.trim() + "%");
    }

    /**
     * Tim tat ca nhan vien dang hoat dong
     */
    @Override
    public List<Employee> findActiveEmployees() {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE status = 'ACTIVE' ORDER BY full_name";
        return executeQuery(sql);
    }

    /**
     * Tim tat ca nhan vien da ngung hoat dong
     */
    @Override
    public List<Employee> findInactiveEmployees() {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE status != 'ACTIVE' ORDER BY full_name";
        return executeQuery(sql);
    }

    /**
     * Tim nhan vien theo trang thai
     */
    @Override
    public List<Employee> findByStatus(Employee.EmployeeStatus status) {
        if (status == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE status = ? ORDER BY full_name";
        return executeQuery(sql, status.toString());
    }

    /**
     * Tim nhan vien theo phong ban
     */
    @Override
    public List<Employee> findByDepartment(Integer departmentId) {
        if (departmentId == null || departmentId <= 0) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE department_id = ? ORDER BY full_name";
        return executeQuery(sql, departmentId);
    }

    /**
     * Tim nhan vien theo ca lam viec
     */
    @Override
    public List<Employee> findByShift(Integer shiftId) {
        if (shiftId == null || shiftId <= 0) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE shift_id = ? ORDER BY full_name";
        return executeQuery(sql, shiftId);
    }

    /**
     * Tim nhan vien theo chuc vu
     */
    @Override
    public List<Employee> findByPosition(String position) {
        if (position == null || position.trim().isEmpty()) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE position LIKE ? ORDER BY full_name";
        return executeQuery(sql, "%" + position.trim() + "%");
    }

    /**
     * Tim nhan vien theo muc luong co ban
     */
    @Override
    public List<Employee> findBySalaryRange(BigDecimal minSalary, BigDecimal maxSalary) {
        if (minSalary == null && maxSalary == null) {
            return new ArrayList<>();
        }

        StringBuilder sql = new StringBuilder("SELECT * FROM " + getTableName() + " WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (minSalary != null) {
            sql.append(" AND base_salary >= ?");
            params.add(minSalary);
        }

        if (maxSalary != null) {
            sql.append(" AND base_salary <= ?");
            params.add(maxSalary);
        }

        sql.append(" ORDER BY base_salary");

        return executeQuery(sql.toString(), params.toArray());
    }

    /**
     * Tim nhan vien theo ngay vao lam
     */
    @Override
    public List<Employee> findByHireDate(LocalDate hireDate) {
        if (hireDate == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE hire_date = ? ORDER BY full_name";
        return executeQuery(sql, hireDate);
    }

    /**
     * Tim nhan vien vao lam trong khoang thoi gian
     */
    @Override
    public List<Employee> findByHireDateRange(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE hire_date BETWEEN ? AND ? ORDER BY hire_date";
        return executeQuery(sql, startDate, endDate);
    }

    /**
     * Tim nhan vien theo so nam lam viec
     */
    @Override
    public List<Employee> findByYearsOfService(int minYears, int maxYears) {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE YEAR(CURDATE()) - YEAR(hire_date) BETWEEN ? AND ? " +
                "ORDER BY hire_date";
        return executeQuery(sql, minYears, maxYears);
    }

    /**
     * Tim nhan vien theo tuoi
     */
    @Override
    public List<Employee> findByAgeRange(int minAge, int maxAge) {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE YEAR(CURDATE()) - YEAR(date_of_birth) BETWEEN ? AND ? " +
                "ORDER BY date_of_birth";
        return executeQuery(sql, minAge, maxAge);
    }

    /**
     * Tim nhan vien theo ngay sinh
     */
    @Override
    public List<Employee> findByDateOfBirth(LocalDate dateOfBirth) {
        if (dateOfBirth == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE date_of_birth = ? ORDER BY full_name";
        return executeQuery(sql, dateOfBirth);
    }

    /**
     * Tim nhan vien sinh trong thang
     */
    @Override
    public List<Employee> findByBirthMonth(int month) {
        if (month < 1 || month > 12) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE MONTH(date_of_birth) = ? ORDER BY DAY(date_of_birth)";
        return executeQuery(sql, month);
    }

    /**
     * Kiem tra ma nhan vien da ton tai chua
     */
    @Override
    public boolean isEmployeeCodeExists(String employeeCode) {
        return isEmployeeCodeExists(employeeCode, null);
    }

    /**
     * Kiem tra ma nhan vien da ton tai chua (tru mot ID cu the)
     */
    @Override
    public boolean isEmployeeCodeExists(String employeeCode, Integer excludeId) {
        if (employeeCode == null || employeeCode.trim().isEmpty()) {
            return false;
        }

        String sql;
        List<Object> params = new ArrayList<>();

        if (excludeId != null && excludeId > 0) {
            sql = "SELECT COUNT(*) FROM " + getTableName() +
                    " WHERE employee_code = ? AND id != ?";
            params.add(employeeCode.trim());
            params.add(excludeId);
        } else {
            sql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE employee_code = ?";
            params.add(employeeCode.trim());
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
            System.out.println("Loi khi kiem tra ma nhan vien: " + e.getMessage());
        }

        return false;
    }

    /**
     * Kiem tra email da ton tai chua
     */
    @Override
    public boolean isEmailExists(String email) {
        return isEmailExists(email, null);
    }

    /**
     * Kiem tra email da ton tai chua (tru mot ID cu the)
     */
    @Override
    public boolean isEmailExists(String email, Integer excludeId) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        String sql;
        List<Object> params = new ArrayList<>();

        if (excludeId != null && excludeId > 0) {
            sql = "SELECT COUNT(*) FROM " + getTableName() +
                    " WHERE email = ? AND id != ?";
            params.add(email.trim());
            params.add(excludeId);
        } else {
            sql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE email = ?";
            params.add(email.trim());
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
            System.out.println("Loi khi kiem tra email: " + e.getMessage());
        }

        return false;
    }

    /**
     * Kiem tra so dien thoai da ton tai chua
     */
    @Override
    public boolean isPhoneExists(String phone) {
        return isPhoneExists(phone, null);
    }

    /**
     * Kiem tra so dien thoai da ton tai chua (tru mot ID cu the)
     */
    @Override
    public boolean isPhoneExists(String phone, Integer excludeId) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }

        String sql;
        List<Object> params = new ArrayList<>();

        if (excludeId != null && excludeId > 0) {
            sql = "SELECT COUNT(*) FROM " + getTableName() +
                    " WHERE phone = ? AND id != ?";
            params.add(phone.trim());
            params.add(excludeId);
        } else {
            sql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE phone = ?";
            params.add(phone.trim());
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
            System.out.println("Loi khi kiem tra so dien thoai: " + e.getMessage());
        }

        return false;
    }

    /**
     * Dem so nhan vien dang hoat dong
     */
    @Override
    public long countActiveEmployees() {
        String sql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE status = 'ACTIVE'";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi dem nhan vien hoat dong: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Dem so nhan vien theo phong ban
     */
    @Override
    public long countByDepartment(Integer departmentId) {
        if (departmentId == null || departmentId <= 0) {
            return 0;
        }

        String sql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE department_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, departmentId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi dem nhan vien theo phong ban: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Dem so nhan vien theo ca lam viec
     */
    @Override
    public long countByShift(Integer shiftId) {
        if (shiftId == null || shiftId <= 0) {
            return 0;
        }

        String sql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE shift_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, shiftId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi dem nhan vien theo ca lam viec: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Cap nhat trang thai nhan vien
     */
    @Override
    public boolean updateStatus(Integer employeeId, Employee.EmployeeStatus status) {
        if (employeeId == null || employeeId <= 0 || status == null) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET status = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, status.toString());
            stmt.setInt(2, employeeId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat trang thai nhan vien: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat phong ban cho nhan vien
     */
    @Override
    public boolean updateDepartment(Integer employeeId, Integer departmentId) {
        if (employeeId == null || employeeId <= 0) {
            return false;
        }

        if (departmentId != null && departmentId <= 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET department_id = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            if (departmentId != null) {
                stmt.setInt(1, departmentId);
            } else {
                stmt.setNull(1, java.sql.Types.INTEGER);
            }
            stmt.setInt(2, employeeId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat phong ban nhan vien: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat ca lam viec cho nhan vien
     */
    @Override
    public boolean updateShift(Integer employeeId, Integer shiftId) {
        if (employeeId == null || employeeId <= 0) {
            return false;
        }

        if (shiftId != null && shiftId <= 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET shift_id = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            if (shiftId != null) {
                stmt.setInt(1, shiftId);
            } else {
                stmt.setNull(1, java.sql.Types.INTEGER);
            }
            stmt.setInt(2, employeeId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat ca lam viec nhan vien: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat luong co ban cho nhan vien
     */
    @Override
    public boolean updateBaseSalary(Integer employeeId, BigDecimal baseSalary) {
        if (employeeId == null || employeeId <= 0 || baseSalary == null || baseSalary.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET base_salary = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBigDecimal(1, baseSalary);
            stmt.setInt(2, employeeId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat luong co ban nhan vien: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat thong tin lien he cho nhan vien
     */
    @Override
    public boolean updateContactInfo(Integer employeeId, String email, String phone, String address) {
        if (employeeId == null || employeeId <= 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET email = ?, phone = ?, address = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, email);
            stmt.setString(2, phone);
            stmt.setString(3, address);
            stmt.setInt(4, employeeId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat thong tin lien he nhan vien: " + e.getMessage());
            return false;
        }
    }

    /**
     * Tim kiem nhan vien theo nhieu tieu chi
     */
    @Override
    public List<Employee> searchEmployees(String employeeCode, String fullName, Integer departmentId,
            Integer shiftId, Employee.EmployeeStatus status,
            BigDecimal minSalary, BigDecimal maxSalary) {
        StringBuilder sql = new StringBuilder("SELECT * FROM " + getTableName() + " WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (employeeCode != null && !employeeCode.trim().isEmpty()) {
            sql.append(" AND employee_code LIKE ?");
            params.add("%" + employeeCode.trim() + "%");
        }

        if (fullName != null && !fullName.trim().isEmpty()) {
            sql.append(" AND full_name LIKE ?");
            params.add("%" + fullName.trim() + "%");
        }

        if (departmentId != null && departmentId > 0) {
            sql.append(" AND department_id = ?");
            params.add(departmentId);
        }

        if (shiftId != null && shiftId > 0) {
            sql.append(" AND shift_id = ?");
            params.add(shiftId);
        }

        if (status != null) {
            sql.append(" AND status = ?");
            params.add(status.toString());
        }

        if (minSalary != null) {
            sql.append(" AND base_salary >= ?");
            params.add(minSalary);
        }

        if (maxSalary != null) {
            sql.append(" AND base_salary <= ?");
            params.add(maxSalary);
        }

        sql.append(" ORDER BY full_name");

        return executeQuery(sql.toString(), params.toArray());
    }

    /**
     * Lay thong ke nhan vien
     */
    @Override
    public String getEmployeeStatistics() {
        StringBuilder stats = new StringBuilder();

        try {
            // Tong so nhan vien
            String totalSql = "SELECT COUNT(*) FROM " + getTableName();
            long totalEmployees = 0;
            try (PreparedStatement stmt = connection.prepareStatement(totalSql);
                    ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    totalEmployees = rs.getLong(1);
                }
            }

            // So nhan vien hoat dong
            String activeSql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE status = 'ACTIVE'";
            long activeEmployees = 0;
            try (PreparedStatement stmt = connection.prepareStatement(activeSql);
                    ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    activeEmployees = rs.getLong(1);
                }
            }

            // Luong trung binh
            String avgSalarySql = "SELECT AVG(base_salary) FROM " + getTableName() + " WHERE status = 'ACTIVE'";
            BigDecimal avgSalary = BigDecimal.ZERO;
            try (PreparedStatement stmt = connection.prepareStatement(avgSalarySql);
                    ResultSet rs = stmt.executeQuery()) {
                if (rs.next() && rs.getBigDecimal(1) != null) {
                    avgSalary = rs.getBigDecimal(1);
                }
            }

            // Phan bo theo phong ban
            String deptSql = "SELECT d.name, COUNT(e.id) as count " +
                    "FROM departments d LEFT JOIN employees e ON d.id = e.department_id " +
                    "GROUP BY d.id, d.name ORDER BY count DESC";

            stats.append("=== THONG KE NHAN VIEN ===\n");
            stats.append("Tong so nhan vien: ").append(totalEmployees).append("\n");
            stats.append("So nhan vien hoat dong: ").append(activeEmployees).append("\n");
            stats.append("So nhan vien ngung: ").append(totalEmployees - activeEmployees).append("\n");
            stats.append("Luong trung binh: ").append(avgSalary).append(" VND\n");
            stats.append("\nPhan bo theo phong ban:\n");

            try (PreparedStatement stmt = connection.prepareStatement(deptSql);
                    ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    stats.append("- ").append(rs.getString("name"))
                            .append(": ").append(rs.getInt("count")).append(" nhan vien\n");
                }
            }

            stats.append("========================");

        } catch (SQLException e) {
            stats.append("Loi khi lay thong ke nhan vien: ").append(e.getMessage());
        }

        return stats.toString();
    }

    /**
     * Dem so luong nhan vien theo trang thai
     */
    @Override
    public int countByStatus(Employee.EmployeeStatus status) {
        if (status == null) {
            return 0;
        }

        String sql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE status = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, status.toString());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi dem so luong nhan vien theo trang thai: " + e.getMessage());
        }

        return 0;
    }
}
