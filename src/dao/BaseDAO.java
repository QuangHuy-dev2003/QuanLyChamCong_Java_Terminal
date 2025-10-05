package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.BaseEntity;

/**
 * Lop cha cho tat ca DAO implementation
 * Chua cac phuong thuc chung de ket noi database va xu ly SQL
 * 
 * @param <T> Kieu du lieu cua entity (phai extends BaseEntity)
 */
public abstract class BaseDAO<T extends BaseEntity> {

    protected Connection connection;

    /**
     * Constructor - khoi tao ket noi database
     */
    public BaseDAO() {
        this.connection = DBConnection.getConnection();
    }

    /**
     * Lay ten bang trong database
     * Moi DAO con se implement de tra ve ten bang tuong ung
     * 
     * @return Ten bang trong database
     */
    protected abstract String getTableName();

    /**
     * Lay ten cot ID
     * 
     * @return Ten cot ID (thuong la "id")
     */
    protected String getIdColumnName() {
        return "id";
    }

    /**
     * Chuyen doi ResultSet thanh Entity
     * Moi DAO con se implement theo cau truc bang rieng
     * 
     * @param rs ResultSet tu database
     * @return Entity object
     * @throws SQLException Neu co loi khi doc du lieu
     */
    protected abstract T mapResultSetToEntity(ResultSet rs) throws SQLException;

    /**
     * Tao PreparedStatement cho viec insert
     * Moi DAO con se implement theo cau truc bang rieng
     * 
     * @param entity Entity can insert
     * @return PreparedStatement
     * @throws SQLException Neu co loi khi tao statement
     */
    protected abstract PreparedStatement createInsertStatement(T entity) throws SQLException;

    /**
     * Tao PreparedStatement cho viec update
     * Moi DAO con se implement theo cau truc bang rieng
     * 
     * @param entity Entity can update
     * @return PreparedStatement
     * @throws SQLException Neu co loi khi tao statement
     */
    protected abstract PreparedStatement createUpdateStatement(T entity) throws SQLException;

    /**
     * Thuc hien cau lenh SQL va tra ve ket qua
     * 
     * @param sql    Cau lenh SQL
     * @param params Cac tham so cho PreparedStatement
     * @return Danh sach entity
     */
    protected List<T> executeQuery(String sql, Object... params) {
        List<T> results = new ArrayList<>();

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            // Set parameters
            for (int i = 0; i < params.length; i++) {
                stmt.setObject(i + 1, params[i]);
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    T entity = mapResultSetToEntity(rs);
                    results.add(entity);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi thuc hien query: " + e.getMessage());
        }

        return results;
    }

    /**
     * Thuc hien cau lenh SQL update/insert/delete
     * 
     * @param sql    Cau lenh SQL
     * @param params Cac tham so cho PreparedStatement
     * @return So dong bi anh huong
     */
    protected int executeUpdate(String sql, Object... params) {
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            // Set parameters
            for (int i = 0; i < params.length; i++) {
                stmt.setObject(i + 1, params[i]);
            }

            return stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Loi khi thuc hien update: " + e.getMessage());
            return 0;
        }
    }

    /**
     * Kiem tra ket noi database co hoat dong khong
     * 
     * @return true neu ket noi OK, false neu co loi
     */
    protected boolean isConnectionValid() {
        try {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }

    /**
     * Lay connection hien tai
     * 
     * @return Connection object
     */
    protected Connection getConnection() {
        return connection;
    }

    /**
     * Lay tat ca cac ban ghi tu bang
     * 
     * @return Danh sach tat ca entity
     */
    public List<T> findAll() {
        String sql = "SELECT * FROM " + getTableName() + " ORDER BY " + getIdColumnName();
        return executeQuery(sql);
    }

    /**
     * Tim entity theo ID
     * 
     * @param id ID can tim
     * @return Entity neu tim thay, null neu khong
     */
    public T findById(Integer id) {
        if (id == null || id <= 0) {
            return null;
        }

        String sql = "SELECT * FROM " + getTableName() + " WHERE " + getIdColumnName() + " = ?";
        List<T> results = executeQuery(sql, id);
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Kiem tra entity co ton tai theo ID khong
     * 
     * @param id ID can kiem tra
     * @return true neu ton tai, false neu khong
     */
    public boolean existsById(Integer id) {
        if (id == null || id <= 0) {
            return false;
        }

        String sql = "SELECT COUNT(*) FROM " + getTableName() + " WHERE " + getIdColumnName() + " = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi kiem tra ton tai: " + e.getMessage());
        }
        return false;
    }

    /**
     * Dem tong so ban ghi trong bang
     * 
     * @return So luong ban ghi
     */
    public long count() {
        String sql = "SELECT COUNT(*) FROM " + getTableName();
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi khi dem ban ghi: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Xoa entity theo ID
     * 
     * @param id ID can xoa
     * @return true neu xoa thanh cong, false neu that bai
     */
    public boolean deleteById(Integer id) {
        if (id == null || id <= 0) {
            return false;
        }

        String sql = "DELETE FROM " + getTableName() + " WHERE " + getIdColumnName() + " = ?";
        return executeUpdate(sql, id) > 0;
    }

    /**
     * Tao moi entity
     * 
     * @param entity Entity can tao
     * @return true neu tao thanh cong, false neu that bai
     */
    public boolean create(T entity) {
        if (entity == null || !entity.isValid()) {
            System.out.println("Entity khong hop le hoac null");
            return false;
        }

        try (PreparedStatement stmt = createInsertStatement(entity)) {
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi tao moi: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cap nhat entity
     * 
     * @param entity Entity can cap nhat
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    public boolean update(T entity) {
        if (entity == null || !entity.isValid() || entity.isNew()) {
            System.out.println("Entity khong hop le, null hoac chua co ID");
            return false;
        }

        entity.updateTimestamp();

        try (PreparedStatement stmt = createUpdateStatement(entity)) {
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat: " + e.getMessage());
            return false;
        }
    }
}
