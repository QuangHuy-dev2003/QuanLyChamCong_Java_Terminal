package dao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import model.Employee;

/**
 * DAO interface cho Employee
 * Dinh nghia cac phuong thuc truy van du lieu cho nhan vien
 */
public interface EmployeeDAO {

    /**
     * Tim nhan vien theo ma nhan vien
     * 
     * @param employeeCode Ma nhan vien can tim
     * @return Nhan vien neu tim thay, null neu khong
     */
    Employee findByEmployeeCode(String employeeCode);

    /**
     * Tim nhan vien theo email
     * 
     * @param email Email can tim
     * @return Nhan vien neu tim thay, null neu khong
     */
    Employee findByEmail(String email);

    /**
     * Tim nhan vien theo so dien thoai
     * 
     * @param phone So dien thoai can tim
     * @return Nhan vien neu tim thay, null neu khong
     */
    Employee findByPhone(String phone);

    /**
     * Tim nhan vien theo ho ten
     * 
     * @param fullName Ho ten can tim (tim kiem gan dung)
     * @return Danh sach nhan vien co ho ten tuong tu
     */
    List<Employee> findByFullName(String fullName);

    /**
     * Tim tat ca nhan vien dang hoat dong
     * 
     * @return Danh sach nhan vien dang hoat dong
     */
    List<Employee> findActiveEmployees();

    /**
     * Tim tat ca nhan vien da ngung hoat dong
     * 
     * @return Danh sach nhan vien da ngung hoat dong
     */
    List<Employee> findInactiveEmployees();

    /**
     * Tim nhan vien theo trang thai
     * 
     * @param status Trang thai nhan vien
     * @return Danh sach nhan vien theo trang thai
     */
    List<Employee> findByStatus(Employee.EmployeeStatus status);

    /**
     * Tim nhan vien theo phong ban
     * 
     * @param departmentId ID phong ban
     * @return Danh sach nhan vien trong phong ban
     */
    List<Employee> findByDepartment(Integer departmentId);

    /**
     * Tim nhan vien theo ca lam viec
     * 
     * @param shiftId ID ca lam viec
     * @return Danh sach nhan vien trong ca lam viec
     */
    List<Employee> findByShift(Integer shiftId);

    /**
     * Tim nhan vien theo chuc vu
     * 
     * @param position Chuc vu can tim
     * @return Danh sach nhan vien co chuc vu tuong tu
     */
    List<Employee> findByPosition(String position);

    /**
     * Tim nhan vien theo muc luong co ban
     * 
     * @param minSalary Muc luong toi thieu
     * @param maxSalary Muc luong toi da
     * @return Danh sach nhan vien trong khoang luong
     */
    List<Employee> findBySalaryRange(BigDecimal minSalary, BigDecimal maxSalary);

    /**
     * Tim nhan vien theo ngay vao lam
     * 
     * @param hireDate Ngay vao lam
     * @return Danh sach nhan vien vao lam trong ngay
     */
    List<Employee> findByHireDate(LocalDate hireDate);

    /**
     * Tim nhan vien vao lam trong khoang thoi gian
     * 
     * @param startDate Ngay bat dau
     * @param endDate   Ngay ket thuc
     * @return Danh sach nhan vien vao lam trong khoang thoi gian
     */
    List<Employee> findByHireDateRange(LocalDate startDate, LocalDate endDate);

    /**
     * Tim nhan vien theo so nam lam viec
     * 
     * @param minYears So nam toi thieu
     * @param maxYears So nam toi da
     * @return Danh sach nhan vien co so nam lam viec trong khoang
     */
    List<Employee> findByYearsOfService(int minYears, int maxYears);

    /**
     * Tim nhan vien theo tuoi
     * 
     * @param minAge Tuoi toi thieu
     * @param maxAge Tuoi toi da
     * @return Danh sach nhan vien trong khoang tuoi
     */
    List<Employee> findByAgeRange(int minAge, int maxAge);

    /**
     * Tim nhan vien theo ngay sinh
     * 
     * @param dateOfBirth Ngay sinh
     * @return Danh sach nhan vien sinh trong ngay
     */
    List<Employee> findByDateOfBirth(LocalDate dateOfBirth);

    /**
     * Tim nhan vien sinh trong thang
     * 
     * @param month Thang sinh (1-12)
     * @return Danh sach nhan vien sinh trong thang
     */
    List<Employee> findByBirthMonth(int month);

    /**
     * Kiem tra ma nhan vien da ton tai chua
     * 
     * @param employeeCode Ma nhan vien can kiem tra
     * @return true neu da ton tai, false neu chua
     */
    boolean isEmployeeCodeExists(String employeeCode);

    /**
     * Kiem tra ma nhan vien da ton tai chua (tru mot ID cu the)
     * 
     * @param employeeCode Ma nhan vien can kiem tra
     * @param excludeId    ID nhan vien can loai tru
     * @return true neu da ton tai, false neu chua
     */
    boolean isEmployeeCodeExists(String employeeCode, Integer excludeId);

    /**
     * Kiem tra email da ton tai chua
     * 
     * @param email Email can kiem tra
     * @return true neu da ton tai, false neu chua
     */
    boolean isEmailExists(String email);

    /**
     * Kiem tra email da ton tai chua (tru mot ID cu the)
     * 
     * @param email     Email can kiem tra
     * @param excludeId ID nhan vien can loai tru
     * @return true neu da ton tai, false neu chua
     */
    boolean isEmailExists(String email, Integer excludeId);

    /**
     * Kiem tra so dien thoai da ton tai chua
     * 
     * @param phone So dien thoai can kiem tra
     * @return true neu da ton tai, false neu chua
     */
    boolean isPhoneExists(String phone);

    /**
     * Kiem tra so dien thoai da ton tai chua (tru mot ID cu the)
     * 
     * @param phone     So dien thoai can kiem tra
     * @param excludeId ID nhan vien can loai tru
     * @return true neu da ton tai, false neu chua
     */
    boolean isPhoneExists(String phone, Integer excludeId);

    /**
     * Dem so nhan vien dang hoat dong
     * 
     * @return So luong nhan vien dang hoat dong
     */
    long countActiveEmployees();

    /**
     * Dem so nhan vien theo phong ban
     * 
     * @param departmentId ID phong ban
     * @return So luong nhan vien trong phong ban
     */
    long countByDepartment(Integer departmentId);

    /**
     * Dem so nhan vien theo ca lam viec
     * 
     * @param shiftId ID ca lam viec
     * @return So luong nhan vien trong ca lam viec
     */
    long countByShift(Integer shiftId);

    /**
     * Cap nhat trang thai nhan vien
     * 
     * @param employeeId ID nhan vien
     * @param status     Trang thai moi
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateStatus(Integer employeeId, Employee.EmployeeStatus status);

    /**
     * Cap nhat phong ban cho nhan vien
     * 
     * @param employeeId   ID nhan vien
     * @param departmentId ID phong ban moi
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateDepartment(Integer employeeId, Integer departmentId);

    /**
     * Cap nhat ca lam viec cho nhan vien
     * 
     * @param employeeId ID nhan vien
     * @param shiftId    ID ca lam viec moi
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateShift(Integer employeeId, Integer shiftId);

    /**
     * Cap nhat luong co ban cho nhan vien
     * 
     * @param employeeId ID nhan vien
     * @param baseSalary Luong co ban moi
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateBaseSalary(Integer employeeId, BigDecimal baseSalary);

    /**
     * Cap nhat thong tin lien he cho nhan vien
     * 
     * @param employeeId ID nhan vien
     * @param email      Email moi
     * @param phone      So dien thoai moi
     * @param address    Dia chi moi
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateContactInfo(Integer employeeId, String email, String phone, String address);

    /**
     * Tim kiem nhan vien theo nhieu tieu chi
     * 
     * @param employeeCode Ma nhan vien (co the null)
     * @param fullName     Ho ten (co the null)
     * @param departmentId ID phong ban (co the null)
     * @param shiftId      ID ca lam viec (co the null)
     * @param status       Trang thai (co the null)
     * @param minSalary    Muc luong toi thieu (co the null)
     * @param maxSalary    Muc luong toi da (co the null)
     * @return Danh sach nhan vien thoa man dieu kien
     */
    List<Employee> searchEmployees(String employeeCode, String fullName, Integer departmentId,
            Integer shiftId, Employee.EmployeeStatus status,
            BigDecimal minSalary, BigDecimal maxSalary);

    /**
     * Lay thong ke nhan vien
     * 
     * @return Chuoi thong ke (tong so nhan vien, so nhan vien hoat dong, phan bo
     *         theo phong ban...)
     */
    String getEmployeeStatistics();

    /**
     * Dem so luong nhan vien theo trang thai
     * 
     * @param status Trang thai nhan vien
     * @return So luong nhan vien
     */
    int countByStatus(Employee.EmployeeStatus status);
}
