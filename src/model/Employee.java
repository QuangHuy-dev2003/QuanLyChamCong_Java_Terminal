package model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Model class cho Employee entity
 * Ke thua tu BaseEntity va chua thong tin ve nhan vien
 */
public class Employee extends BaseEntity {

    // Enum cho trang thai nhan vien
    public enum EmployeeStatus {
        ACTIVE, INACTIVE, SUSPENDED
    }

    // Cac thuoc tinh cua Employee
    private String employeeCode;
    private String fullName;
    private String email;
    private String phone;
    private String address;
    private LocalDate dateOfBirth;
    private LocalDate hireDate;
    private String position;
    private Integer departmentId;
    private Integer shiftId;
    private BigDecimal baseSalary;
    private EmployeeStatus status;

    /**
     * Constructor mac dinh
     */
    public Employee() {
        super();
        this.status = EmployeeStatus.ACTIVE;
        this.baseSalary = BigDecimal.ZERO;
    }

    /**
     * Constructor voi thong tin co ban
     */
    public Employee(String employeeCode, String fullName, String email, String phone) {
        this();
        this.employeeCode = employeeCode;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
    }

    /**
     * Constructor day du
     */
    public Employee(String employeeCode, String fullName, String email, String phone,
            String address, LocalDate dateOfBirth, LocalDate hireDate,
            String position, Integer departmentId, Integer shiftId,
            BigDecimal baseSalary, EmployeeStatus status) {
        this();
        this.employeeCode = employeeCode;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.dateOfBirth = dateOfBirth;
        this.hireDate = hireDate;
        this.position = position;
        this.departmentId = departmentId;
        this.shiftId = shiftId;
        this.baseSalary = baseSalary;
        this.status = status;
    }

    // Getter va Setter
    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Integer getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Integer departmentId) {
        this.departmentId = departmentId;
    }

    public Integer getShiftId() {
        return shiftId;
    }

    public void setShiftId(Integer shiftId) {
        this.shiftId = shiftId;
    }

    public BigDecimal getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(BigDecimal baseSalary) {
        this.baseSalary = baseSalary;
    }

    public EmployeeStatus getStatus() {
        return status;
    }

    public void setStatus(EmployeeStatus status) {
        this.status = status;
    }

    /**
     * Kiem tra nhan vien co dang hoat dong khong
     * 
     * @return true neu nhan vien dang hoat dong, false neu khong
     */
    public boolean isActive() {
        return status == EmployeeStatus.ACTIVE;
    }

    /**
     * Tinh so nam lam viec
     * 
     * @return So nam lam viec
     */
    public int getYearsOfService() {
        if (hireDate == null) {
            return 0;
        }

        LocalDate currentDate = LocalDate.now();
        return currentDate.getYear() - hireDate.getYear();
    }

    /**
     * Tinh tuoi
     * 
     * @return Tuoi hien tai
     */
    public int getAge() {
        if (dateOfBirth == null) {
            return 0;
        }

        LocalDate currentDate = LocalDate.now();
        return currentDate.getYear() - dateOfBirth.getYear();
    }

    /**
     * Kiem tra nhan vien co du thong tin lien he khong
     * 
     * @return true neu co du thong tin, false neu khong
     */
    public boolean hasContactInfo() {
        return (email != null && !email.trim().isEmpty()) ||
                (phone != null && !phone.trim().isEmpty());
    }

    /**
     * Kiem tra nhan vien co thuoc phong ban khong
     * 
     * @return true neu co phong ban, false neu chua co
     */
    public boolean hasDepartment() {
        return departmentId != null && departmentId > 0;
    }

    /**
     * Kiem tra nhan vien co ca lam viec khong
     * 
     * @return true neu co ca lam viec, false neu chua co
     */
    public boolean hasShift() {
        return shiftId != null && shiftId > 0;
    }

    /**
     * Implement method abstract tu BaseEntity
     * Validate du lieu nhan vien
     * 
     * @return true neu du lieu hop le, false neu khong
     */
    @Override
    public boolean isValid() {
        // Kiem tra ma nhan vien
        if (employeeCode == null || employeeCode.trim().isEmpty()) {
            return false;
        }

        // Ma nhan vien phai it nhat 3 ky tu
        if (employeeCode.trim().length() < 3) {
            return false;
        }

        // Kiem tra ho ten
        if (fullName == null || fullName.trim().isEmpty()) {
            return false;
        }

        // Ho ten phai it nhat 5 ky tu
        if (fullName.trim().length() < 5) {
            return false;
        }

        // Kiem tra email neu co
        if (email != null && !email.trim().isEmpty()) {
            if (!email.contains("@") || email.length() < 5) {
                return false;
            }
        }

        // Kiem tra so dien thoai neu co
        if (phone != null && !phone.trim().isEmpty()) {
            if (phone.trim().length() < 10) {
                return false;
            }
        }

        // Kiem tra ngay sinh neu co
        if (dateOfBirth != null) {
            if (dateOfBirth.isAfter(LocalDate.now())) {
                return false; // Ngay sinh khong the o tuong lai
            }
        }

        // Kiem tra ngay vao lam
        if (hireDate == null) {
            return false; // Ngay vao lam la bat buoc
        }

        // Ngay vao lam khong the o tuong lai
        if (hireDate.isAfter(LocalDate.now())) {
            return false;
        }

        // Kiem tra chuc vu
        if (position != null && position.trim().isEmpty()) {
            return false;
        }

        // Kiem tra phong ban va ca lam viec
        if (departmentId == null || departmentId <= 0) {
            return false;
        }

        if (shiftId == null || shiftId <= 0) {
            return false;
        }

        // Kiem tra luong co ban
        if (baseSalary == null || baseSalary.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        return true;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", employeeCode='" + employeeCode + '\'' +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", hireDate=" + hireDate +
                ", position='" + position + '\'' +
                ", departmentId=" + departmentId +
                ", shiftId=" + shiftId +
                ", baseSalary=" + baseSalary +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
