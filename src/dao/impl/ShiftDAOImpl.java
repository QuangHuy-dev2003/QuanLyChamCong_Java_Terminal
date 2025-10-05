package dao.impl;

import dao.BaseDAO;
import dao.ShiftDAO;
import model.Shift;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation cua ShiftDAO
 * Ke thua tu BaseDAO va implements ShiftDAO interface
 */
public class ShiftDAOImpl extends BaseDAO<Shift> implements ShiftDAO {

    @Override
    protected String getTableName() {
        return "shifts";
    }

    @Override
    protected Shift mapResultSetToEntity(ResultSet rs) throws SQLException {
        Shift shift = new Shift();
        shift.setId(rs.getInt("id"));
        shift.setName(rs.getString("name"));
        shift.setStartTime(rs.getTime("start_time").toLocalTime());
        shift.setEndTime(rs.getTime("end_time").toLocalTime());
        shift.setBreakDuration(rs.getInt("break_duration"));
        shift.setHourlyRate(rs.getBigDecimal("hourly_rate"));
        shift.setIsActive(rs.getBoolean("is_active"));
        shift.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        shift.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        return shift;
    }

    @Override
    protected PreparedStatement createInsertStatement(Shift entity) throws SQLException {
        String sql = "INSERT INTO " + getTableName() +
                " (name, start_time, end_time, break_duration, hourly_rate, is_active, created_at, updated_at) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, entity.getName());
        stmt.setTime(2, java.sql.Time.valueOf(entity.getStartTime()));
        stmt.setTime(3, java.sql.Time.valueOf(entity.getEndTime()));
        stmt.setInt(4, entity.getBreakDuration());
        stmt.setBigDecimal(5, entity.getHourlyRate());
        stmt.setBoolean(6, entity.getIsActive());
        stmt.setTimestamp(7, java.sql.Timestamp.valueOf(entity.getCreatedAt()));
        stmt.setTimestamp(8, java.sql.Timestamp.valueOf(entity.getUpdatedAt()));

        return stmt;
    }

    @Override
    protected PreparedStatement createUpdateStatement(Shift entity) throws SQLException {
        String sql = "UPDATE " + getTableName() +
                " SET name=?, start_time=?, end_time=?, break_duration=?, hourly_rate=?, " +
                "is_active=?, updated_at=? WHERE id=?";

        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, entity.getName());
        stmt.setTime(2, java.sql.Time.valueOf(entity.getStartTime()));
        stmt.setTime(3, java.sql.Time.valueOf(entity.getEndTime()));
        stmt.setInt(4, entity.getBreakDuration());
        stmt.setBigDecimal(5, entity.getHourlyRate());
        stmt.setBoolean(6, entity.getIsActive());
        stmt.setTimestamp(7, java.sql.Timestamp.valueOf(entity.getUpdatedAt()));
        stmt.setInt(8, entity.getId());

        return stmt;
    }

    // ========================================
    // IMPLEMENT CAC METHOD TU SHIFTDAO
    // ========================================

    /**
     * Tim ca lam viec theo ten
     */
    @Override
    public Shift findByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return null;
        }

        String sql = "SELECT * FROM " + getTableName() + " WHERE name = ?";
        List<Shift> results = executeQuery(sql, name.trim());
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Tim tat ca ca lam viec dang hoat dong
     */
    @Override
    public List<Shift> findActiveShifts() {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE is_active = TRUE ORDER BY start_time";
        return executeQuery(sql);
    }

    /**
     * Tim tat ca ca lam viec da ngung hoat dong
     */
    @Override
    public List<Shift> findInactiveShifts() {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE is_active = FALSE ORDER BY name";
        return executeQuery(sql);
    }

    /**
     * Tim ca lam viec theo thoi gian bat dau
     */
    @Override
    public List<Shift> findByStartTime(LocalTime startTime) {
        if (startTime == null) {
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM " + getTableName() + " WHERE start_time = ? ORDER BY name";
        return executeQuery(sql, startTime);
    }

    /**
     * Tim ca lam viec theo muc luong theo gio
     */
    @Override
    public List<Shift> findByHourlyRateRange(BigDecimal minRate, BigDecimal maxRate) {
        if (minRate == null && maxRate == null) {
            return new ArrayList<>();
        }

        StringBuilder sql = new StringBuilder("SELECT * FROM " + getTableName() + " WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (minRate != null) {
            sql.append(" AND hourly_rate >= ?");
            params.add(minRate);
        }

        if (maxRate != null) {
            sql.append(" AND hourly_rate <= ?");
            params.add(maxRate);
        }

        sql.append(" ORDER BY hourly_rate");

        return executeQuery(sql.toString(), params.toArray());
    }

    /**
     * Tim ca lam viec co thoi gian lam viec lon hon mot so gio nhat dinh
     */
    @Override
    public List<Shift> findByMinWorkHours(double minHours) {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE (TIME_TO_SEC(end_time) - TIME_TO_SEC(start_time) - break_duration * 60) / 3600 >= ? " +
                "ORDER BY start_time";
        return executeQuery(sql, minHours);
    }

    /**
     * Tim ca lam viec co thoi gian lam viec nho hon mot so gio nhat dinh
     */
    @Override
    public List<Shift> findByMaxWorkHours(double maxHours) {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE (TIME_TO_SEC(end_time) - TIME_TO_SEC(start_time) - break_duration * 60) / 3600 <= ? " +
                "ORDER BY start_time";
        return executeQuery(sql, maxHours);
    }

    /**
     * Tim ca lam viec theo khoang thoi gian lam viec
     */
    @Override
    public List<Shift> findByWorkHoursRange(double minHours, double maxHours) {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE (TIME_TO_SEC(end_time) - TIME_TO_SEC(start_time) - break_duration * 60) / 3600 " +
                "BETWEEN ? AND ? ORDER BY start_time";
        return executeQuery(sql, minHours, maxHours);
    }

    /**
     * Tim ca lam viec co thoi gian nghi trong khoang nhat dinh
     */
    @Override
    public List<Shift> findByBreakDurationRange(int minBreakDuration, int maxBreakDuration) {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE break_duration BETWEEN ? AND ? ORDER BY break_duration";
        return executeQuery(sql, minBreakDuration, maxBreakDuration);
    }

    /**
     * Kiem tra ten ca da ton tai chua
     */
    @Override
    public boolean isNameExists(String name) {
        return isNameExists(name, null);
    }

    /**
     * Kiem tra ten ca da ton tai chua (tru mot ID cu the)
     */
    @Override
    public boolean isNameExists(String name, Integer excludeId) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        String sql;
        List<Object> params = new ArrayList<>();

        if (excludeId != null && excludeId > 0) {
            sql = "SELECT COUNT(*) FROM " + getTableName() +
                    " WHERE name = ? AND id != ?";
            params.add(name.trim());
            params.add(excludeId);
        } else {
            sql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE name = ?";
            params.add(name.trim());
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
            System.out.println("Loi khi kiem tra ten ca lam viec: " + e.getMessage());
        }

        return false;
    }

    /**
     * Kiem tra co ca nao dang hoat dong khong
     */
    @Override
    public boolean hasActiveShifts() {
        String sql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE is_active = TRUE";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi kiem tra ca hoat dong: " + e.getMessage());
        }
        return false;
    }

    /**
     * Dem so ca lam viec dang hoat dong
     */
    @Override
    public long countActiveShifts() {
        String sql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE is_active = TRUE";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi dem ca hoat dong: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Cap nhat trang thai hoat dong cua ca
     */
    @Override
    public boolean updateActiveStatus(Integer shiftId, boolean isActive) {
        if (shiftId == null || shiftId <= 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET is_active = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBoolean(1, isActive);
            stmt.setInt(2, shiftId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat trang thai ca: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat muc luong theo gio cua ca
     */
    @Override
    public boolean updateHourlyRate(Integer shiftId, BigDecimal hourlyRate) {
        if (shiftId == null || shiftId <= 0 || hourlyRate == null || hourlyRate.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET hourly_rate = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBigDecimal(1, hourlyRate);
            stmt.setInt(2, shiftId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat muc luong ca: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat thoi gian nghi cua ca
     */
    @Override
    public boolean updateBreakDuration(Integer shiftId, int breakDuration) {
        if (shiftId == null || shiftId <= 0 || breakDuration < 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET break_duration = ?, updated_at = NOW() WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, breakDuration);
            stmt.setInt(2, shiftId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat thoi gian nghi ca: " + e.getMessage());
            return false;
        }
    }

    /**
     * Tim kiem ca lam viec theo nhieu tieu chi
     */
    @Override
    public List<Shift> searchShifts(String name, Boolean isActive, BigDecimal minRate, BigDecimal maxRate) {
        StringBuilder sql = new StringBuilder("SELECT * FROM " + getTableName() + " WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (name != null && !name.trim().isEmpty()) {
            sql.append(" AND name LIKE ?");
            params.add("%" + name.trim() + "%");
        }

        if (isActive != null) {
            sql.append(" AND is_active = ?");
            params.add(isActive);
        }

        if (minRate != null) {
            sql.append(" AND hourly_rate >= ?");
            params.add(minRate);
        }

        if (maxRate != null) {
            sql.append(" AND hourly_rate <= ?");
            params.add(maxRate);
        }

        sql.append(" ORDER BY start_time");

        return executeQuery(sql.toString(), params.toArray());
    }

    /**
     * Lay thong ke ca lam viec
     */
    @Override
    public String getShiftStatistics() {
        StringBuilder stats = new StringBuilder();

        try {
            // Tong so ca
            String totalSql = "SELECT COUNT(*) FROM " + getTableName();
            long totalShifts = 0;
            try (PreparedStatement stmt = connection.prepareStatement(totalSql);
                    ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    totalShifts = rs.getLong(1);
                }
            }

            // So ca hoat dong
            String activeSql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE is_active = TRUE";
            long activeShifts = 0;
            try (PreparedStatement stmt = connection.prepareStatement(activeSql);
                    ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    activeShifts = rs.getLong(1);
                }
            }

            // Muc luong trung binh
            String avgRateSql = "SELECT AVG(hourly_rate) FROM " + getTableName() + " WHERE is_active = TRUE";
            BigDecimal avgRate = BigDecimal.ZERO;
            try (PreparedStatement stmt = connection.prepareStatement(avgRateSql);
                    ResultSet rs = stmt.executeQuery()) {
                if (rs.next() && rs.getBigDecimal(1) != null) {
                    avgRate = rs.getBigDecimal(1);
                }
            }

            stats.append("=== THONG KE CA LAM VIEC ===\n");
            stats.append("Tong so ca: ").append(totalShifts).append("\n");
            stats.append("So ca hoat dong: ").append(activeShifts).append("\n");
            stats.append("So ca ngung: ").append(totalShifts - activeShifts).append("\n");
            stats.append("Muc luong trung binh: ").append(avgRate).append(" VND/gio\n");
            stats.append("=============================");

        } catch (SQLException e) {
            stats.append("Loi khi lay thong ke ca lam viec: ").append(e.getMessage());
        }

        return stats.toString();
    }

    /**
     * Tim ca lam viec theo trang thai
     */
    @Override
    public List<Shift> findByStatus(boolean isActive) {
        String sql = "SELECT * FROM " + getTableName() + " WHERE is_active = ? ORDER BY " + getIdColumnName();
        return executeQuery(sql, isActive);
    }

    /**
     * Tim ca lam viec theo khoang thoi gian
     */
    @Override
    public List<Shift> findByTimeRange(LocalTime startTime, LocalTime endTime) {
        if (startTime == null || endTime == null) {
            return new ArrayList<>();
        }

        // Tìm ca có thời gian bắt đầu hoặc kết thúc trong khoảng
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE (start_time BETWEEN ? AND ?) OR (end_time BETWEEN ? AND ?) " +
                " ORDER BY start_time";
        return executeQuery(sql, startTime, endTime, startTime, endTime);
    }

    /**
     * Cap nhat trang thai ca lam viec
     */
    @Override
    public boolean updateStatus(Integer shiftId, boolean isActive) {
        if (shiftId == null || shiftId <= 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() + " SET is_active = ?, updated_at = NOW() WHERE id = ?";
        return executeUpdate(sql, isActive, shiftId) > 0;
    }

    /**
     * Dem so luong nhan vien trong ca lam viec
     */
    @Override
    public int countEmployees(Integer shiftId) {
        if (shiftId == null || shiftId <= 0) {
            return 0;
        }

        String sql = "SELECT COUNT(*) FROM employees WHERE shift_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, shiftId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi dem so luong nhan vien: " + e.getMessage());
        }

        return 0;
    }
}
