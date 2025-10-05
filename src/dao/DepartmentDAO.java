package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import model.Department;

/**
 * DAO interface cho Department
 * Dinh nghia cac phuong thuc truy van du lieu cho phong ban
 */
public interface DepartmentDAO {

    /**
     * Tim phong ban theo ten
     * 
     * @param name Ten phong ban can tim
     * @return Phong ban neu tim thay, null neu khong
     */
    Department findByName(String name);

    /**
     * Tim tat ca phong ban co quan ly
     * 
     * @return Danh sach phong ban co quan ly
     */
    List<Department> findDepartmentsWithManager();

    /**
     * Tim tat ca phong ban chua co quan ly
     * 
     * @return Danh sach phong ban chua co quan ly
     */
    List<Department> findDepartmentsWithoutManager();

    /**
     * Tim phong ban theo quan ly
     * 
     * @param managerId ID cua quan ly
     * @return Phong ban neu tim thay, null neu khong
     */
    Department findByManager(Integer managerId);

    /**
     * Cap nhat quan ly cho phong ban
     * 
     * @param departmentId ID phong ban
     * @param managerId    ID quan ly moi
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateManager(Integer departmentId, Integer managerId);

    /**
     * Xoa quan ly khoi phong ban
     * 
     * @param departmentId ID phong ban
     * @return true neu xoa thanh cong, false neu that bai
     */
    boolean removeManager(Integer departmentId);

    /**
     * Kiem tra ten phong ban da ton tai chua
     * 
     * @param name Ten phong ban can kiem tra
     * @return true neu da ton tai, false neu chua
     */
    boolean isNameExists(String name);

    /**
     * Kiem tra ten phong ban da ton tai chua (tru mot ID cu the)
     * 
     * @param name      Ten phong ban can kiem tra
     * @param excludeId ID phong ban can loai tru
     * @return true neu da ton tai, false neu chua
     */
    boolean isNameExists(String name, Integer excludeId);

    /**
     * Dem so luong nhan vien trong phong ban
     * 
     * @param departmentId ID phong ban
     * @return So luong nhan vien
     */
    int countEmployees(Integer departmentId);
}
