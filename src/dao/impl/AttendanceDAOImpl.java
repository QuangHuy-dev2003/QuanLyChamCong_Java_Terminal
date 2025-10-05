package dao.impl;

import dao.BaseDAO;
import dao.AttendanceDAO;
import model.Attendance;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation cua AttendanceDAO
 * Ke thua tu BaseDAO va implements AttendanceDAO interface
 */
public class AttendanceDAOImpl extends BaseDAO<Attendance> implements AttendanceDAO {

    @Override
    protected String getTableName() {
        return "attendance";
    }

    @Override
    protected Attendance mapResultSetToEntity(ResultSet rs) throws SQLException {
        Attendance attendance = new Attendance();
        attendance.setId(rs.getInt("id"));
        attendance.setEmployeeId(rs.getInt("employee_id"));
        attendance.setAttendanceDate(rs.getDate("attendance_date").toLocalDate());

        java.sql.Time checkInTime = rs.getTime("check_in_time");
        if (checkInTime != null) {
            attendance.setCheckInTime(checkInTime.toLocalTime());
        }

        java.sql.Time checkOutTime = rs.getTime("check_out_time");
        if (checkOutTime != null) {
            attendance.setCheckOutTime(checkOutTime.toLocalTime());
        }

        java.sql.Time breakStart = rs.getTime("break_start");
        if (breakStart != null) {
            attendance.setBreakStart(breakStart.toLocalTime());
        }

        java.sql.Time breakEnd = rs.getTime("break_end");
        if (breakEnd != null) {
            attendance.setBreakEnd(breakEnd.toLocalTime());
        }

        attendance.setTotalHours(rs.getBigDecimal("total_hours"));
        attendance.setOvertimeHours(rs.getBigDecimal("overtime_hours"));
        attendance.setStatus(Attendance.AttendanceStatus.valueOf(rs.getString("status")));
        attendance.setNotes(rs.getString("notes"));
        attendance.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        attendance.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        return attendance;
    }

    @Override
    protected PreparedStatement createInsertStatement(Attendance entity) throws SQLException {
        String sql = "INSERT INTO " + getTableName() +
                " (employee_id, attendance_date, check_in_time, check_out_time, break_start, " +
                "break_end, total_hours, overtime_hours, status, notes, created_at, updated_at) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setInt(1, entity.getEmployeeId());
        stmt.setDate(2, java.sql.Date.valueOf(entity.getAttendanceDate()));

        if (entity.getCheckInTime() != null) {
            stmt.setTime(3, java.sql.Time.valueOf(entity.getCheckInTime()));
        } else {
            stmt.setNull(3, java.sql.Types.TIME);
        }

        if (entity.getCheckOutTime() != null) {
            stmt.setTime(4, java.sql.Time.valueOf(entity.getCheckOutTime()));
        } else {
            stmt.setNull(4, java.sql.Types.TIME);
        }

        if (entity.getBreakStart() != null) {
            stmt.setTime(5, java.sql.Time.valueOf(entity.getBreakStart()));
        } else {
            stmt.setNull(5, java.sql.Types.TIME);
        }

        if (entity.getBreakEnd() != null) {
            stmt.setTime(6, java.sql.Time.valueOf(entity.getBreakEnd()));
        } else {
            stmt.setNull(6, java.sql.Types.TIME);
        }

        stmt.setBigDecimal(7, entity.getTotalHours());
        stmt.setBigDecimal(8, entity.getOvertimeHours());
        stmt.setString(9, entity.getStatus().toString());
        stmt.setString(10, entity.getNotes());
        stmt.setTimestamp(11, java.sql.Timestamp.valueOf(entity.getCreatedAt()));
        stmt.setTimestamp(12, java.sql.Timestamp.valueOf(entity.getUpdatedAt()));

        return stmt;
    }

    @Override
    protected PreparedStatement createUpdateStatement(Attendance entity) throws SQLException {
        String sql = "UPDATE " + getTableName() +
                " SET employee_id=?, attendance_date=?, check_in_time=?, check_out_time=?, " +
                "break_start=?, break_end=?, total_hours=?, overtime_hours=?, status=?, notes=?, " +
                "updated_at=? WHERE id=?";

        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setInt(1, entity.getEmployeeId());
        stmt.setDate(2, java.sql.Date.valueOf(entity.getAttendanceDate()));

        if (entity.getCheckInTime() != null) {
            stmt.setTime(3, java.sql.Time.valueOf(entity.getCheckInTime()));
        } else {
            stmt.setNull(3, java.sql.Types.TIME);
        }

        if (entity.getCheckOutTime() != null) {
            stmt.setTime(4, java.sql.Time.valueOf(entity.getCheckOutTime()));
        } else {
            stmt.setNull(4, java.sql.Types.TIME);
        }

        if (entity.getBreakStart() != null) {
            stmt.setTime(5, java.sql.Time.valueOf(entity.getBreakStart()));
        } else {
            stmt.setNull(5, java.sql.Types.TIME);
        }

        if (entity.getBreakEnd() != null) {
            stmt.setTime(6, java.sql.Time.valueOf(entity.getBreakEnd()));
        } else {
            stmt.setNull(6, java.sql.Types.TIME);
        }

        stmt.setBigDecimal(7, entity.getTotalHours());
        stmt.setBigDecimal(8, entity.getOvertimeHours());
        stmt.setString(9, entity.getStatus().toString());
        stmt.setString(10, entity.getNotes());
        stmt.setTimestamp(11, java.sql.Timestamp.valueOf(entity.getUpdatedAt()));
        stmt.setInt(12, entity.getId());

        return stmt;
    }

    // ========================================
    // IMPLEMENT CAC METHOD TU ATTENDANCEDAO
    // ========================================

    /**
     * Tim cham cong theo nhan vien va ngay
     */
    @Override
    public Attendance findByEmployeeAndDate(Integer employeeId, LocalDate attendanceDate) {
        if (employeeId == null || employeeId <= 0 || attendanceDate == null) {
            return null;
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE employee_id = ? AND attendance_date = ?";
        List<Attendance> results = executeQuery(sql, employeeId, attendanceDate);
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Tim tat ca cham cong cua mot nhan vien
     */
    @Override
    public List<Attendance> findByEmployee(Integer employeeId) {
        if (employeeId == null || employeeId <= 0) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE employee_id = ? ORDER BY attendance_date DESC";
        return executeQuery(sql, employeeId);
    }

    /**
     * Tim cham cong cua nhan vien trong khoang thoi gian
     */
    @Override
    public List<Attendance> findByEmployeeAndDateRange(Integer employeeId, LocalDate startDate, LocalDate endDate) {
        if (employeeId == null || employeeId <= 0 || startDate == null || endDate == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE employee_id = ? AND attendance_date BETWEEN ? AND ? " +
                "ORDER BY attendance_date DESC";
        return executeQuery(sql, employeeId, startDate, endDate);
    }

    /**
     * Tim cham cong theo ngay
     */
    @Override
    public List<Attendance> findByDate(LocalDate attendanceDate) {
        if (attendanceDate == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE attendance_date = ? ORDER BY employee_id";
        return executeQuery(sql, attendanceDate);
    }

    /**
     * Tim cham cong trong khoang thoi gian
     */
    @Override
    public List<Attendance> findByDateRange(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE attendance_date BETWEEN ? AND ? ORDER BY attendance_date DESC, employee_id";
        return executeQuery(sql, startDate, endDate);
    }

    /**
     * Tim cham cong theo trang thai
     */
    @Override
    public List<Attendance> findByStatus(Attendance.AttendanceStatus status) {
        if (status == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE status = ? ORDER BY attendance_date DESC";
        return executeQuery(sql, status.toString());
    }

    /**
     * Tim cham cong theo trang thai trong khoang thoi gian
     */
    @Override
    public List<Attendance> findByStatusAndDateRange(Attendance.AttendanceStatus status,
            LocalDate startDate, LocalDate endDate) {
        if (status == null || startDate == null || endDate == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE status = ? AND attendance_date BETWEEN ? AND ? " +
                "ORDER BY attendance_date DESC";
        return executeQuery(sql, status.toString(), startDate, endDate);
    }

    /**
     * Tim nhan vien co mat trong ngay
     */
    @Override
    public List<Attendance> findPresentEmployees(LocalDate attendanceDate) {
        if (attendanceDate == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE attendance_date = ? AND status = 'PRESENT' ORDER BY employee_id";
        return executeQuery(sql, attendanceDate);
    }

    /**
     * Tim nhan vien vang mat trong ngay
     */
    @Override
    public List<Attendance> findAbsentEmployees(LocalDate attendanceDate) {
        if (attendanceDate == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE attendance_date = ? AND status = 'ABSENT' ORDER BY employee_id";
        return executeQuery(sql, attendanceDate);
    }

    /**
     * Tim nhan vien muon trong ngay
     */
    @Override
    public List<Attendance> findLateEmployees(LocalDate attendanceDate) {
        if (attendanceDate == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE attendance_date = ? AND status = 'LATE' ORDER BY employee_id";
        return executeQuery(sql, attendanceDate);
    }

    /**
     * Tim nhan vien ve som trong ngay
     */
    @Override
    public List<Attendance> findEarlyLeaveEmployees(LocalDate attendanceDate) {
        if (attendanceDate == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE attendance_date = ? AND status = 'EARLY_LEAVE' ORDER BY employee_id";
        return executeQuery(sql, attendanceDate);
    }

    /**
     * Tim cham cong co lam them gio
     */
    @Override
    public List<Attendance> findOvertimeAttendance(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE attendance_date BETWEEN ? AND ? AND overtime_hours > 0 " +
                "ORDER BY attendance_date DESC, overtime_hours DESC";
        return executeQuery(sql, startDate, endDate);
    }

    /**
     * Tim cham cong theo so gio lam viec
     */
    @Override
    public List<Attendance> findByWorkHoursRange(BigDecimal minHours, BigDecimal maxHours,
            LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            return new ArrayList<>();
        }

        StringBuilder sql = new StringBuilder("SELECT * FROM " + getTableName() +
                " WHERE attendance_date BETWEEN ? AND ?");
        List<Object> params = new ArrayList<>();
        params.add(startDate);
        params.add(endDate);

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
     * Tim cham cong theo thoi gian vao lam
     */
    @Override
    public List<Attendance> findByCheckInTime(LocalTime checkInTime, LocalDate attendanceDate) {
        if (checkInTime == null || attendanceDate == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE check_in_time = ? AND attendance_date = ? ORDER BY employee_id";
        return executeQuery(sql, checkInTime, attendanceDate);
    }

    /**
     * Tim cham cong vao muon (sau thoi gian nhat dinh)
     */
    @Override
    public List<Attendance> findLateCheckIn(LocalTime lateTime, LocalDate attendanceDate) {
        if (lateTime == null || attendanceDate == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE check_in_time > ? AND attendance_date = ? ORDER BY check_in_time";
        return executeQuery(sql, lateTime, attendanceDate);
    }

    /**
     * Tim cham cong ve som (truoc thoi gian nhat dinh)
     */
    @Override
    public List<Attendance> findEarlyCheckOut(LocalTime earlyTime, LocalDate attendanceDate) {
        if (earlyTime == null || attendanceDate == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() +
                " WHERE check_out_time < ? AND attendance_date = ? ORDER BY check_out_time";
        return executeQuery(sql, earlyTime, attendanceDate);
    }

    /**
     * Dem so ngay lam viec cua nhan vien trong khoang thoi gian
     */
    @Override
    public long countWorkDays(Integer employeeId, LocalDate startDate, LocalDate endDate) {
        if (employeeId == null || employeeId <= 0 || startDate == null || endDate == null) {
            return 0;
        }

        String sql = "SELECT COUNT(*) FROM " + getTableName() +
                " WHERE employee_id = ? AND attendance_date BETWEEN ? AND ? " +
                "AND status = 'PRESENT'";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, employeeId);
            stmt.setDate(2, java.sql.Date.valueOf(startDate));
            stmt.setDate(3, java.sql.Date.valueOf(endDate));

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi dem so ngay lam viec: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Dem so ngay vang mat cua nhan vien trong khoang thoi gian
     */
    @Override
    public long countAbsentDays(Integer employeeId, LocalDate startDate, LocalDate endDate) {
        if (employeeId == null || employeeId <= 0 || startDate == null || endDate == null) {
            return 0;
        }

        String sql = "SELECT COUNT(*) FROM " + getTableName() +
                " WHERE employee_id = ? AND attendance_date BETWEEN ? AND ? " +
                "AND status = 'ABSENT'";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, employeeId);
            stmt.setDate(2, java.sql.Date.valueOf(startDate));
            stmt.setDate(3, java.sql.Date.valueOf(endDate));

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi dem so ngay vang mat: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Dem so ngay muon cua nhan vien trong khoang thoi gian
     */
    @Override
    public long countLateDays(Integer employeeId, LocalDate startDate, LocalDate endDate) {
        if (employeeId == null || employeeId <= 0 || startDate == null || endDate == null) {
            return 0;
        }

        String sql = "SELECT COUNT(*) FROM " + getTableName() +
                " WHERE employee_id = ? AND attendance_date BETWEEN ? AND ? " +
                "AND status = 'LATE'";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, employeeId);
            stmt.setDate(2, java.sql.Date.valueOf(startDate));
            stmt.setDate(3, java.sql.Date.valueOf(endDate));

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi dem so ngay muon: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Tinh tong so gio lam viec cua nhan vien trong khoang thoi gian
     */
    @Override
    public BigDecimal calculateTotalWorkHours(Integer employeeId, LocalDate startDate, LocalDate endDate) {
        if (employeeId == null || employeeId <= 0 || startDate == null || endDate == null) {
            return BigDecimal.ZERO;
        }

        String sql = "SELECT COALESCE(SUM(total_hours), 0) FROM " + getTableName() +
                " WHERE employee_id = ? AND attendance_date BETWEEN ? AND ? " +
                "AND status = 'PRESENT'";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, employeeId);
            stmt.setDate(2, java.sql.Date.valueOf(startDate));
            stmt.setDate(3, java.sql.Date.valueOf(endDate));

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi tinh tong so gio lam viec: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    /**
     * Tinh tong so gio lam them cua nhan vien trong khoang thoi gian
     */
    @Override
    public BigDecimal calculateTotalOvertimeHours(Integer employeeId, LocalDate startDate, LocalDate endDate) {
        if (employeeId == null || employeeId <= 0 || startDate == null || endDate == null) {
            return BigDecimal.ZERO;
        }

        String sql = "SELECT COALESCE(SUM(overtime_hours), 0) FROM " + getTableName() +
                " WHERE employee_id = ? AND attendance_date BETWEEN ? AND ? " +
                "AND status = 'PRESENT'";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, employeeId);
            stmt.setDate(2, java.sql.Date.valueOf(startDate));
            stmt.setDate(3, java.sql.Date.valueOf(endDate));

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi tinh tong so gio lam them: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    /**
     * Tinh so gio lam viec trung binh cua nhan vien trong khoang thoi gian
     */
    @Override
    public BigDecimal calculateAverageWorkHours(Integer employeeId, LocalDate startDate, LocalDate endDate) {
        if (employeeId == null || employeeId <= 0 || startDate == null || endDate == null) {
            return BigDecimal.ZERO;
        }

        String sql = "SELECT COALESCE(AVG(total_hours), 0) FROM " + getTableName() +
                " WHERE employee_id = ? AND attendance_date BETWEEN ? AND ? " +
                "AND status = 'PRESENT'";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, employeeId);
            stmt.setDate(2, java.sql.Date.valueOf(startDate));
            stmt.setDate(3, java.sql.Date.valueOf(endDate));

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi tinh so gio lam viec trung binh: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    /**
     * Kiem tra nhan vien da cham cong trong ngay chua
     */
    @Override
    public boolean hasAttendanceRecord(Integer employeeId, LocalDate attendanceDate) {
        if (employeeId == null || employeeId <= 0 || attendanceDate == null) {
            return false;
        }

        String sql = "SELECT COUNT(*) FROM " + getTableName() +
                " WHERE employee_id = ? AND attendance_date = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, employeeId);
            stmt.setDate(2, java.sql.Date.valueOf(attendanceDate));

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi kiem tra cham cong: " + e.getMessage());
        }
        return false;
    }

    /**
     * Kiem tra nhan vien da cham cong vao chua
     */
    @Override
    public boolean hasCheckedIn(Integer employeeId, LocalDate attendanceDate) {
        if (employeeId == null || employeeId <= 0 || attendanceDate == null) {
            return false;
        }

        String sql = "SELECT COUNT(*) FROM " + getTableName() +
                " WHERE employee_id = ? AND attendance_date = ? AND check_in_time IS NOT NULL";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, employeeId);
            stmt.setDate(2, java.sql.Date.valueOf(attendanceDate));

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi kiem tra cham cong vao: " + e.getMessage());
        }
        return false;
    }

    /**
     * Kiem tra nhan vien da cham cong ra chua
     */
    @Override
    public boolean hasCheckedOut(Integer employeeId, LocalDate attendanceDate) {
        if (employeeId == null || employeeId <= 0 || attendanceDate == null) {
            return false;
        }

        String sql = "SELECT COUNT(*) FROM " + getTableName() +
                " WHERE employee_id = ? AND attendance_date = ? AND check_out_time IS NOT NULL";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, employeeId);
            stmt.setDate(2, java.sql.Date.valueOf(attendanceDate));

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi kiem tra cham cong ra: " + e.getMessage());
        }
        return false;
    }

    /**
     * Cap nhat thoi gian vao lam
     */
    @Override
    public boolean updateCheckInTime(Integer employeeId, LocalDate attendanceDate, LocalTime checkInTime) {
        if (employeeId == null || employeeId <= 0 || attendanceDate == null || checkInTime == null) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET check_in_time = ?, updated_at = NOW() " +
                "WHERE employee_id = ? AND attendance_date = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setTime(1, java.sql.Time.valueOf(checkInTime));
            stmt.setInt(2, employeeId);
            stmt.setDate(3, java.sql.Date.valueOf(attendanceDate));

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat thoi gian vao lam: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat thoi gian tan lam
     */
    @Override
    public boolean updateCheckOutTime(Integer employeeId, LocalDate attendanceDate, LocalTime checkOutTime) {
        if (employeeId == null || employeeId <= 0 || attendanceDate == null || checkOutTime == null) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET check_out_time = ?, updated_at = NOW() " +
                "WHERE employee_id = ? AND attendance_date = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setTime(1, java.sql.Time.valueOf(checkOutTime));
            stmt.setInt(2, employeeId);
            stmt.setDate(3, java.sql.Date.valueOf(attendanceDate));

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat thoi gian tan lam: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat trang thai cham cong
     */
    @Override
    public boolean updateStatus(Integer employeeId, LocalDate attendanceDate, Attendance.AttendanceStatus status) {
        if (employeeId == null || employeeId <= 0 || attendanceDate == null || status == null) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET status = ?, updated_at = NOW() " +
                "WHERE employee_id = ? AND attendance_date = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, status.toString());
            stmt.setInt(2, employeeId);
            stmt.setDate(3, java.sql.Date.valueOf(attendanceDate));

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat trang thai cham cong: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat ghi chu cham cong
     */
    @Override
    public boolean updateNotes(Integer employeeId, LocalDate attendanceDate, String notes) {
        if (employeeId == null || employeeId <= 0 || attendanceDate == null) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET notes = ?, updated_at = NOW() " +
                "WHERE employee_id = ? AND attendance_date = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, notes);
            stmt.setInt(2, employeeId);
            stmt.setDate(3, java.sql.Date.valueOf(attendanceDate));

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat ghi chu cham cong: " + e.getMessage());
            return false;
        }
    }

    /**
     * Tim kiem cham cong theo nhieu tieu chi
     */
    @Override
    public List<Attendance> searchAttendance(Integer employeeId, Attendance.AttendanceStatus status,
            LocalDate startDate, LocalDate endDate, Boolean hasOvertime) {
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

        if (startDate != null) {
            sql.append(" AND attendance_date >= ?");
            params.add(startDate);
        }

        if (endDate != null) {
            sql.append(" AND attendance_date <= ?");
            params.add(endDate);
        }

        if (hasOvertime != null) {
            if (hasOvertime) {
                sql.append(" AND overtime_hours > 0");
            } else {
                sql.append(" AND (overtime_hours IS NULL OR overtime_hours = 0)");
            }
        }

        sql.append(" ORDER BY attendance_date DESC, employee_id");

        return executeQuery(sql.toString(), params.toArray());
    }

    /**
     * Lay bao cao cham cong theo ngay
     */
    @Override
    public String getDailyAttendanceReport(LocalDate attendanceDate) {
        if (attendanceDate == null) {
            return "Ngay cham cong khong hop le";
        }

        StringBuilder report = new StringBuilder();

        try {
            // Tong so nhan vien
            String totalSql = "SELECT COUNT(DISTINCT e.id) FROM employees e " +
                    "LEFT JOIN attendance a ON e.id = a.employee_id AND a.attendance_date = ? " +
                    "WHERE e.status = 'ACTIVE'";
            long totalEmployees = 0;
            try (PreparedStatement stmt = connection.prepareStatement(totalSql)) {
                stmt.setDate(1, java.sql.Date.valueOf(attendanceDate));
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        totalEmployees = rs.getLong(1);
                    }
                }
            }

            // So nhan vien co mat
            String presentSql = "SELECT COUNT(*) FROM " + getTableName() +
                    " WHERE attendance_date = ? AND status = 'PRESENT'";
            long presentCount = 0;
            try (PreparedStatement stmt = connection.prepareStatement(presentSql)) {
                stmt.setDate(1, java.sql.Date.valueOf(attendanceDate));
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        presentCount = rs.getLong(1);
                    }
                }
            }

            // So nhan vien vang mat
            String absentSql = "SELECT COUNT(*) FROM " + getTableName() +
                    " WHERE attendance_date = ? AND status = 'ABSENT'";
            long absentCount = 0;
            try (PreparedStatement stmt = connection.prepareStatement(absentSql)) {
                stmt.setDate(1, java.sql.Date.valueOf(attendanceDate));
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        absentCount = rs.getLong(1);
                    }
                }
            }

            // So nhan vien muon
            String lateSql = "SELECT COUNT(*) FROM " + getTableName() +
                    " WHERE attendance_date = ? AND status = 'LATE'";
            long lateCount = 0;
            try (PreparedStatement stmt = connection.prepareStatement(lateSql)) {
                stmt.setDate(1, java.sql.Date.valueOf(attendanceDate));
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        lateCount = rs.getLong(1);
                    }
                }
            }

            report.append("=== BAO CAO CHAM CONG NGAY ").append(attendanceDate).append(" ===\n");
            report.append("Tong so nhan vien: ").append(totalEmployees).append("\n");
            report.append("So nhan vien co mat: ").append(presentCount).append("\n");
            report.append("So nhan vien vang mat: ").append(absentCount).append("\n");
            report.append("So nhan vien muon: ").append(lateCount).append("\n");
            report.append("Ti le co mat: ").append(totalEmployees > 0 ? (presentCount * 100 / totalEmployees) : 0)
                    .append("%\n");
            report.append("=====================================");

        } catch (SQLException e) {
            report.append("Loi khi tao bao cao cham cong: ").append(e.getMessage());
        }

        return report.toString();
    }

    /**
     * Lay bao cao cham cong theo thang
     */
    @Override
    public String getMonthlyAttendanceReport(int year, int month) {
        StringBuilder report = new StringBuilder();

        try {
            // Tong so ngay lam viec trong thang
            String workDaysSql = "SELECT COUNT(DISTINCT attendance_date) FROM " + getTableName() +
                    " WHERE YEAR(attendance_date) = ? AND MONTH(attendance_date) = ?";
            long workDays = 0;
            try (PreparedStatement stmt = connection.prepareStatement(workDaysSql)) {
                stmt.setInt(1, year);
                stmt.setInt(2, month);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        workDays = rs.getLong(1);
                    }
                }
            }

            // Tong so gio lam viec
            String totalHoursSql = "SELECT COALESCE(SUM(total_hours), 0) FROM " + getTableName() +
                    " WHERE YEAR(attendance_date) = ? AND MONTH(attendance_date) = ? " +
                    "AND status = 'PRESENT'";
            BigDecimal totalHours = BigDecimal.ZERO;
            try (PreparedStatement stmt = connection.prepareStatement(totalHoursSql)) {
                stmt.setInt(1, year);
                stmt.setInt(2, month);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        totalHours = rs.getBigDecimal(1);
                    }
                }
            }

            // Tong so gio lam them
            String overtimeHoursSql = "SELECT COALESCE(SUM(overtime_hours), 0) FROM " + getTableName() +
                    " WHERE YEAR(attendance_date) = ? AND MONTH(attendance_date) = ? " +
                    "AND status = 'PRESENT'";
            BigDecimal overtimeHours = BigDecimal.ZERO;
            try (PreparedStatement stmt = connection.prepareStatement(overtimeHoursSql)) {
                stmt.setInt(1, year);
                stmt.setInt(2, month);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        overtimeHours = rs.getBigDecimal(1);
                    }
                }
            }

            report.append("=== BAO CAO CHAM CONG THANG ").append(month).append("/").append(year).append(" ===\n");
            report.append("So ngay lam viec: ").append(workDays).append("\n");
            report.append("Tong so gio lam viec: ").append(totalHours).append(" gio\n");
            report.append("Tong so gio lam them: ").append(overtimeHours).append(" gio\n");
            report.append("Gio lam viec trung binh/ngay: ")
                    .append(workDays > 0 ? totalHours.divide(BigDecimal.valueOf(workDays), 2, BigDecimal.ROUND_HALF_UP)
                            : BigDecimal.ZERO)
                    .append(" gio\n");
            report.append("==========================================");

        } catch (SQLException e) {
            report.append("Loi khi tao bao cao cham cong thang: ").append(e.getMessage());
        }

        return report.toString();
    }

    /**
     * Lay thong ke cham cong
     */
    @Override
    public String getAttendanceStatistics(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            return "Khoang thoi gian khong hop le";
        }

        StringBuilder stats = new StringBuilder();

        try {
            // Tong so ban ghi cham cong
            String totalSql = "SELECT COUNT(*) FROM " + getTableName() +
                    " WHERE attendance_date BETWEEN ? AND ?";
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

            // Phan bo theo trang thai
            String statusSql = "SELECT status, COUNT(*) as count FROM " + getTableName() +
                    " WHERE attendance_date BETWEEN ? AND ? " +
                    "GROUP BY status ORDER BY count DESC";

            stats.append("=== THONG KE CHAM CONG ").append(startDate).append(" - ").append(endDate).append(" ===\n");
            stats.append("Tong so ban ghi: ").append(totalRecords).append("\n");
            stats.append("\nPhan bo theo trang thai:\n");

            try (PreparedStatement stmt = connection.prepareStatement(statusSql)) {
                stmt.setDate(1, java.sql.Date.valueOf(startDate));
                stmt.setDate(2, java.sql.Date.valueOf(endDate));
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        stats.append("- ").append(rs.getString("status"))
                                .append(": ").append(rs.getInt("count")).append(" ban ghi\n");
                    }
                }
            }

            stats.append("==========================================");

        } catch (SQLException e) {
            stats.append("Loi khi lay thong ke cham cong: ").append(e.getMessage());
        }

        return stats.toString();
    }
}
