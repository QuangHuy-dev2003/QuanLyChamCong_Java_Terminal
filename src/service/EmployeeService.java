package service;

import java.util.List;
import model.Employee;

/**
 * Interface Service cho Employee
 * Định nghĩa các phương thức business logic cho quản lý nhân viên
 */
public interface EmployeeService {

    /**
     * Tạo mới nhân viên với validation và thông báo kết quả
     * 
     * @param employee Nhân viên cần tạo
     * @return true nếu tạo thành công
     */
    boolean createEmployee(Employee employee);

    /**
     * Cập nhật nhân viên với validation và thông báo kết quả
     * 
     * @param employee Nhân viên cần cập nhật
     * @return true nếu cập nhật thành công
     */
    boolean updateEmployee(Employee employee);

    /**
     * Xóa nhân viên với thông báo kết quả
     * 
     * @param employeeId ID nhân viên cần xóa
     * @return true nếu xóa thành công
     */
    boolean deleteEmployee(Integer employeeId);

    /**
     * Lấy nhân viên theo ID
     * 
     * @param id ID nhân viên
     * @return Nhân viên nếu tìm thấy, null nếu không
     */
    Employee getEmployeeById(Integer id);

    /**
     * Lấy tất cả nhân viên
     * 
     * @return Danh sách tất cả nhân viên
     */
    List<Employee> getAllEmployees();

    /**
     * Tìm nhân viên theo mã nhân viên
     * 
     * @param employeeCode Mã nhân viên
     * @return Nhân viên nếu tìm thấy, null nếu không
     */
    Employee getEmployeeByCode(String employeeCode);

    /**
     * Tìm nhân viên theo email
     * 
     * @param email Email
     * @return Nhân viên nếu tìm thấy, null nếu không
     */
    Employee getEmployeeByEmail(String email);

    /**
     * Tìm nhân viên theo số điện thoại
     * 
     * @param phone Số điện thoại
     * @return Nhân viên nếu tìm thấy, null nếu không
     */
    Employee getEmployeeByPhone(String phone);

    /**
     * Tìm kiếm nhân viên theo tên
     * 
     * @param name Tên nhân viên
     * @return Danh sách nhân viên khớp
     */
    List<Employee> searchEmployeesByName(String name);

    /**
     * Lấy nhân viên theo phòng ban
     * 
     * @param departmentId ID phòng ban
     * @return Danh sách nhân viên trong phòng ban
     */
    List<Employee> getEmployeesByDepartment(Integer departmentId);

    /**
     * Lấy nhân viên theo ca làm việc
     * 
     * @param shiftId ID ca làm việc
     * @return Danh sách nhân viên trong ca
     */
    List<Employee> getEmployeesByShift(Integer shiftId);

    /**
     * Lấy nhân viên theo chức vụ
     * 
     * @param position Chức vụ
     * @return Danh sách nhân viên theo chức vụ
     */
    List<Employee> getEmployeesByPosition(String position);

    /**
     * Lấy nhân viên theo trạng thái
     * 
     * @param status Trạng thái nhân viên
     * @return Danh sách nhân viên theo trạng thái
     */
    List<Employee> getEmployeesByStatus(Employee.EmployeeStatus status);

    /**
     * Lấy nhân viên đang hoạt động
     * 
     * @return Danh sách nhân viên đang hoạt động
     */
    List<Employee> getActiveEmployees();

    /**
     * Lấy nhân viên đã nghỉ việc
     * 
     * @return Danh sách nhân viên đã nghỉ việc
     */
    List<Employee> getInactiveEmployees();

    /**
     * Lấy nhân viên theo khoảng tuổi
     * 
     * @param minAge Tuổi tối thiểu
     * @param maxAge Tuổi tối đa
     * @return Danh sách nhân viên trong khoảng tuổi
     */
    List<Employee> getEmployeesByAgeRange(int minAge, int maxAge);

    /**
     * Lấy nhân viên theo khoảng lương
     * 
     * @param minSalary Lương tối thiểu
     * @param maxSalary Lương tối đa
     * @return Danh sách nhân viên trong khoảng lương
     */
    List<Employee> getEmployeesBySalaryRange(double minSalary, double maxSalary);

    /**
     * Lấy nhân viên theo năm tuyển dụng
     * 
     * @param year Năm tuyển dụng
     * @return Danh sách nhân viên tuyển trong năm
     */
    List<Employee> getEmployeesByHireYear(int year);

    /**
     * Lấy nhân viên có thâm niên cao nhất
     * 
     * @param limit Số lượng nhân viên
     * @return Danh sách nhân viên có thâm niên cao nhất
     */
    List<Employee> getEmployeesWithMostSeniority(int limit);

    /**
     * Lấy nhân viên mới nhất
     * 
     * @param limit Số lượng nhân viên
     * @return Danh sách nhân viên mới nhất
     */
    List<Employee> getNewestEmployees(int limit);

    /**
     * Cập nhật trạng thái nhân viên
     * 
     * @param employeeId ID nhân viên
     * @param status     Trạng thái mới
     * @return true nếu cập nhật thành công
     */
    boolean updateEmployeeStatus(Integer employeeId, Employee.EmployeeStatus status);

    /**
     * Cập nhật lương cơ bản
     * 
     * @param employeeId ID nhân viên
     * @param baseSalary Lương cơ bản mới
     * @return true nếu cập nhật thành công
     */
    boolean updateBaseSalary(Integer employeeId, double baseSalary);

    /**
     * Cập nhật phòng ban
     * 
     * @param employeeId   ID nhân viên
     * @param departmentId ID phòng ban mới
     * @return true nếu cập nhật thành công
     */
    boolean updateDepartment(Integer employeeId, Integer departmentId);

    /**
     * Cập nhật ca làm việc
     * 
     * @param employeeId ID nhân viên
     * @param shiftId    ID ca làm việc mới
     * @return true nếu cập nhật thành công
     */
    boolean updateShift(Integer employeeId, Integer shiftId);

    /**
     * Cập nhật chức vụ
     * 
     * @param employeeId ID nhân viên
     * @param position   Chức vụ mới
     * @return true nếu cập nhật thành công
     */
    boolean updatePosition(Integer employeeId, String position);

    /**
     * Cập nhật thông tin liên lạc
     * 
     * @param employeeId ID nhân viên
     * @param email      Email mới
     * @param phone      Số điện thoại mới
     * @param address    Địa chỉ mới
     * @return true nếu cập nhật thành công
     */
    boolean updateContactInfo(Integer employeeId, String email, String phone, String address);

    /**
     * Kiểm tra mã nhân viên có trùng không
     * 
     * @param employeeCode Mã nhân viên
     * @param excludeId    ID nhân viên cần loại trừ
     * @return true nếu đã tồn tại
     */
    boolean isEmployeeCodeExists(String employeeCode, Integer excludeId);

    /**
     * Kiểm tra email có trùng không
     * 
     * @param email     Email
     * @param excludeId ID nhân viên cần loại trừ
     * @return true nếu đã tồn tại
     */
    boolean isEmailExists(String email, Integer excludeId);

    /**
     * Kiểm tra số điện thoại có trùng không
     * 
     * @param phone     Số điện thoại
     * @param excludeId ID nhân viên cần loại trừ
     * @return true nếu đã tồn tại
     */
    boolean isPhoneExists(String phone, Integer excludeId);

    /**
     * Lấy số lượng nhân viên
     * 
     * @return Tổng số nhân viên
     */
    long getEmployeeCount();

    /**
     * Lấy số lượng nhân viên theo phòng ban
     * 
     * @param departmentId ID phòng ban
     * @return Số lượng nhân viên
     */
    int getEmployeeCountByDepartment(Integer departmentId);

    /**
     * Lấy số lượng nhân viên theo ca làm việc
     * 
     * @param shiftId ID ca làm việc
     * @return Số lượng nhân viên
     */
    int getEmployeeCountByShift(Integer shiftId);

    /**
     * Lấy số lượng nhân viên theo trạng thái
     * 
     * @param status Trạng thái nhân viên
     * @return Số lượng nhân viên
     */
    int getEmployeeCountByStatus(Employee.EmployeeStatus status);

    /**
     * Lấy số lượng nhân viên đang hoạt động
     * 
     * @return Số lượng nhân viên đang hoạt động
     */
    int getActiveEmployeeCount();

    /**
     * Lấy số lượng nhân viên đã nghỉ việc
     * 
     * @return Số lượng nhân viên đã nghỉ việc
     */
    int getInactiveEmployeeCount();

    /**
     * Tính tuổi nhân viên
     * 
     * @param employeeId ID nhân viên
     * @return Tuổi nhân viên
     */
    int calculateAge(Integer employeeId);

    /**
     * Tính thâm niên làm việc
     * 
     * @param employeeId ID nhân viên
     * @return Số năm thâm niên
     */
    double calculateSeniority(Integer employeeId);

    /**
     * Kiểm tra nhân viên có thể xóa không (không có dữ liệu chấm công)
     * 
     * @param employeeId ID nhân viên
     * @return true nếu có thể xóa
     */
    boolean canDeleteEmployee(Integer employeeId);

    /**
     * Lấy danh sách nhân viên có thể xóa
     * 
     * @return Danh sách nhân viên không có dữ liệu chấm công
     */
    List<Employee> getDeletableEmployees();

    /**
     * Lấy nhân viên có lương cao nhất
     * 
     * @return Nhân viên có lương cao nhất
     */
    Employee getHighestPaidEmployee();

    /**
     * Lấy nhân viên có lương thấp nhất
     * 
     * @return Nhân viên có lương thấp nhất
     */
    Employee getLowestPaidEmployee();

    /**
     * Lấy nhân viên có thâm niên cao nhất
     * 
     * @return Nhân viên có thâm niên cao nhất
     */
    Employee getMostSeniorEmployee();

    /**
     * Lấy nhân viên mới nhất
     * 
     * @return Nhân viên mới nhất
     */
    Employee getNewestEmployee();

    /**
     * Tạo mã nhân viên tự động
     * 
     * @return Mã nhân viên mới
     */
    String generateEmployeeCode();

    /**
     * Hiển thị thông tin nhân viên
     * 
     * @param employee Nhân viên cần hiển thị
     */
    void displayEmployeeInfo(Employee employee);

    /**
     * Hiển thị danh sách nhân viên
     * 
     * @param employees Danh sách nhân viên
     */
    void displayEmployeeList(List<Employee> employees);

    /**
     * Hiển thị thống kê nhân viên
     */
    void displayEmployeeStatistics();

    /**
     * Tìm kiếm nhân viên theo nhiều tiêu chí
     * 
     * @param name         Tên nhân viên
     * @param departmentId ID phòng ban (null = tất cả)
     * @param shiftId      ID ca làm việc (null = tất cả)
     * @param status       Trạng thái (null = tất cả)
     * @param minSalary    Lương tối thiểu (null = không giới hạn)
     * @param maxSalary    Lương tối đa (null = không giới hạn)
     * @return Danh sách nhân viên thỏa mãn
     */
    List<Employee> searchEmployees(String name, Integer departmentId, Integer shiftId,
            Employee.EmployeeStatus status, Double minSalary, Double maxSalary);

    /**
     * Sắp xếp nhân viên theo tên
     * 
     * @param employees Danh sách nhân viên
     * @return Danh sách nhân viên đã sắp xếp
     */
    List<Employee> sortEmployeesByName(List<Employee> employees);

    /**
     * Sắp xếp nhân viên theo lương
     * 
     * @param employees Danh sách nhân viên
     * @return Danh sách nhân viên đã sắp xếp
     */
    List<Employee> sortEmployeesBySalary(List<Employee> employees);

    /**
     * Sắp xếp nhân viên theo thâm niên
     * 
     * @param employees Danh sách nhân viên
     * @return Danh sách nhân viên đã sắp xếp
     */
    List<Employee> sortEmployeesBySeniority(List<Employee> employees);

    /**
     * Lấy báo cáo nhân viên theo phòng ban
     * 
     * @param departmentId ID phòng ban
     * @return Thông tin báo cáo
     */
    String getDepartmentReport(Integer departmentId);

    /**
     * Lấy báo cáo nhân viên theo ca làm việc
     * 
     * @param shiftId ID ca làm việc
     * @return Thông tin báo cáo
     */
    String getShiftReport(Integer shiftId);
}
