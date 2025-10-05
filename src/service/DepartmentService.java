package service;

import java.util.List;
import model.Department;

/**
 * Interface Service cho Department
 * Định nghĩa các phương thức business logic cho quản lý phòng ban
 */
public interface DepartmentService {

    /**
     * Tạo mới phòng ban với validation và thông báo kết quả
     * 
     * @param department Phòng ban cần tạo
     * @return true nếu tạo thành công
     */
    boolean createDepartment(Department department);

    /**
     * Cập nhật phòng ban với validation và thông báo kết quả
     * 
     * @param department Phòng ban cần cập nhật
     * @return true nếu cập nhật thành công
     */
    boolean updateDepartment(Department department);

    /**
     * Xóa phòng ban với thông báo kết quả
     * 
     * @param departmentId ID phòng ban cần xóa
     * @return true nếu xóa thành công
     */
    boolean deleteDepartment(Integer departmentId);

    /**
     * Lấy phòng ban theo ID
     * 
     * @param id ID phòng ban
     * @return Phòng ban nếu tìm thấy, null nếu không
     */
    Department getDepartmentById(Integer id);

    /**
     * Lấy tất cả phòng ban
     * 
     * @return Danh sách tất cả phòng ban
     */
    List<Department> getAllDepartments();

    /**
     * Tìm phòng ban theo tên
     * 
     * @param name Tên phòng ban cần tìm
     * @return Phòng ban nếu tìm thấy, null nếu không
     */
    Department getDepartmentByName(String name);

    /**
     * Tìm kiếm phòng ban theo tên (partial match)
     * 
     * @param name Tên phòng ban cần tìm
     * @return Danh sách phòng ban khớp
     */
    List<Department> searchDepartmentsByName(String name);

    /**
     * Lấy phòng ban có trưởng phòng
     * 
     * @return Danh sách phòng ban có trưởng phòng
     */
    List<Department> getDepartmentsWithManager();

    /**
     * Lấy phòng ban chưa có trưởng phòng
     * 
     * @return Danh sách phòng ban chưa có trưởng phòng
     */
    List<Department> getDepartmentsWithoutManager();

    /**
     * Cập nhật trưởng phòng
     * 
     * @param departmentId ID phòng ban
     * @param managerId    ID nhân viên trưởng phòng
     * @return true nếu cập nhật thành công
     */
    boolean updateManager(Integer departmentId, Integer managerId);

    /**
     * Xóa trưởng phòng
     * 
     * @param departmentId ID phòng ban
     * @return true nếu xóa thành công
     */
    boolean removeManager(Integer departmentId);

    /**
     * Kiểm tra tên phòng ban có trùng không
     * 
     * @param name      Tên phòng ban cần kiểm tra
     * @param excludeId ID phòng ban cần loại trừ (khi cập nhật)
     * @return true nếu đã tồn tại
     */
    boolean isNameExists(String name, Integer excludeId);

    /**
     * Kiểm tra phòng ban có nhân viên không
     * 
     * @param departmentId ID phòng ban
     * @return true nếu có nhân viên
     */
    boolean hasEmployees(Integer departmentId);

    /**
     * Lấy số lượng nhân viên trong phòng ban
     * 
     * @param departmentId ID phòng ban
     * @return Số lượng nhân viên
     */
    int getEmployeeCount(Integer departmentId);

    /**
     * Lấy số lượng phòng ban
     * 
     * @return Tổng số phòng ban
     */
    long getDepartmentCount();

    /**
     * Lấy số lượng phòng ban có trưởng phòng
     * 
     * @return Số lượng phòng ban có trưởng phòng
     */
    int getDepartmentsWithManagerCount();

    /**
     * Lấy số lượng phòng ban chưa có trưởng phòng
     * 
     * @return Số lượng phòng ban chưa có trưởng phòng
     */
    int getDepartmentsWithoutManagerCount();

    /**
     * Kiểm tra phòng ban có thể xóa không (không có nhân viên)
     * 
     * @param departmentId ID phòng ban
     * @return true nếu có thể xóa
     */
    boolean canDeleteDepartment(Integer departmentId);

    /**
     * Lấy danh sách phòng ban có thể xóa
     * 
     * @return Danh sách phòng ban không có nhân viên
     */
    List<Department> getDeletableDepartments();

    /**
     * Hiển thị thông tin phòng ban
     * 
     * @param department Phòng ban cần hiển thị
     */
    void displayDepartmentInfo(Department department);

    /**
     * Hiển thị danh sách phòng ban
     * 
     * @param departments Danh sách phòng ban
     */
    void displayDepartmentList(List<Department> departments);

    /**
     * Hiển thị thống kê phòng ban
     */
    void displayDepartmentStatistics();

    /**
     * Tìm kiếm phòng ban theo nhiều tiêu chí
     * 
     * @param name         Tên phòng ban
     * @param hasManager   Có trưởng phòng hay không (null = tất cả)
     * @param hasEmployees Có nhân viên hay không (null = tất cả)
     * @return Danh sách phòng ban thỏa mãn
     */
    List<Department> searchDepartments(String name, Boolean hasManager, Boolean hasEmployees);

    /**
     * Lấy phòng ban có nhiều nhân viên nhất
     * 
     * @return Phòng ban có nhiều nhân viên nhất
     */
    Department getDepartmentWithMostEmployees();

    /**
     * Lấy phòng ban có ít nhân viên nhất
     * 
     * @return Phòng ban có ít nhân viên nhất
     */
    Department getDepartmentWithLeastEmployees();
}

