package dao.impl;

import dao.BaseDAO;
import dao.DepartmentDAO;
import model.Department;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation cua DepartmentDAO
 * Ke thua tu BaseDAO va implements DepartmentDAO interface
 */
public class DepartmentDAOImpl extends BaseDAO<Department> implements DepartmentDAO {

    @Override
    protected String getTableName() {
        return "departments";
    }

    @Override
    protected Department mapResultSetToEntity(ResultSet rs) throws SQLException {
        Department department = new Department();
        department.setId(rs.getInt("id"));
        department.setName(rs.getString("name"));
        department.setDescription(rs.getString("description"));
        department.setManagerId(rs.getInt("manager_id"));
        if (rs.wasNull()) {
            department.setManagerId(null);
        }
        department.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        department.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        return department;
    }

    @Override
    protected PreparedStatement createInsertStatement(Department entity) throws SQLException {
        String sql = "INSERT INTO " + getTableName() +
                " (name, description, manager_id, created_at, updated_at) " +
                "VALUES (?, ?, ?, ?, ?)";

        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, entity.getName());
        stmt.setString(2, entity.getDescription());
        if (entity.getManagerId() != null) {
            stmt.setInt(3, entity.getManagerId());
        } else {
            stmt.setNull(3, java.sql.Types.INTEGER);
        }
        stmt.setTimestamp(4, java.sql.Timestamp.valueOf(entity.getCreatedAt()));
        stmt.setTimestamp(5, java.sql.Timestamp.valueOf(entity.getUpdatedAt()));

        return stmt;
    }

    @Override
    protected PreparedStatement createUpdateStatement(Department entity) throws SQLException {
        String sql = "UPDATE " + getTableName() +
                " SET name=?, description=?, manager_id=?, updated_at=? WHERE id=?";

        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, entity.getName());
        stmt.setString(2, entity.getDescription());
        if (entity.getManagerId() != null) {
            stmt.setInt(3, entity.getManagerId());
        } else {
            stmt.setNull(3, java.sql.Types.INTEGER);
        }
        stmt.setTimestamp(4, java.sql.Timestamp.valueOf(entity.getUpdatedAt()));
        stmt.setInt(5, entity.getId());

        return stmt;
    }

    // ========================================
    // IMPLEMENT CAC METHOD TU DEPARTMENTDAO
    // ========================================

    /**
     * Tim phong ban theo ten
     */
    @Override
    public Department findByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return null;
        }

        String sql = "SELECT * FROM " + getTableName() + " WHERE name = ?";
        List<Department> results = executeQuery(sql, name.trim());
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Tim tat ca phong ban co quan ly
     */
    @Override
    public List<Department> findDepartmentsWithManager() {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE manager_id IS NOT NULL ORDER BY name";
        return executeQuery(sql);
    }

    /**
     * Tim tat ca phong ban chua co quan ly
     */
    @Override
    public List<Department> findDepartmentsWithoutManager() {
        String sql = "SELECT * FROM " + getTableName() +
                " WHERE manager_id IS NULL ORDER BY name";
        return executeQuery(sql);
    }

    /**
     * Tim phong ban theo quan ly
     */
    @Override
    public Department findByManager(Integer managerId) {
        if (managerId == null || managerId <= 0) {
            return null;
        }

        String sql = "SELECT * FROM " + getTableName() + " WHERE manager_id = ?";
        List<Department> results = executeQuery(sql, managerId);
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Cap nhat quan ly cho phong ban
     */
    @Override
    public boolean updateManager(Integer departmentId, Integer managerId) {
        if (departmentId == null || departmentId <= 0) {
            return false;
        }

        String sql = "UPDATE " + getTableName() +
                " SET manager_id = ?, updated_at = NOW() WHERE id = ?";

        if (managerId != null && managerId <= 0) {
            return false;
        }

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            if (managerId != null) {
                stmt.setInt(1, managerId);
            } else {
                stmt.setNull(1, java.sql.Types.INTEGER);
            }
            stmt.setInt(2, departmentId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat quan ly phong ban: " + e.getMessage());
            return false;
        }
    }

    /**
     * Xoa quan ly khoi phong ban
     */
    @Override
    public boolean removeManager(Integer departmentId) {
        return updateManager(departmentId, null);
    }

    /**
     * Kiem tra ten phong ban da ton tai chua
     */
    @Override
    public boolean isNameExists(String name) {
        return isNameExists(name, null);
    }

    /**
     * Kiem tra ten phong ban da ton tai chua (tru mot ID cu the)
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
            System.out.println("Loi khi kiem tra ten phong ban: " + e.getMessage());
        }

        return false;
    }

    /**
     * Dem so luong nhan vien trong phong ban
     */
    @Override
    public int countEmployees(Integer departmentId) {
        if (departmentId == null || departmentId <= 0) {
            return 0;
        }

        String sql = "SELECT COUNT(*) FROM employees WHERE department_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, departmentId);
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
