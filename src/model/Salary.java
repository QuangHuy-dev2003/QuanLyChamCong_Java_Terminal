package model;

import java.math.BigDecimal;

/**
 * Model class cho Salary entity
 * Ke thua tu BaseEntity va chua thong tin ve luong
 */
public class Salary extends BaseEntity {

    // Enum cho trang thai luong
    public enum SalaryStatus {
        PENDING, APPROVED, PAID
    }

    // Cac thuoc tinh cua Salary
    private Integer employeeId;
    private Integer salaryMonth; // Thang luong (1-12)
    private Integer salaryYear; // Nam luong
    private BigDecimal baseSalary;
    private BigDecimal totalHours;
    private BigDecimal overtimeHours;
    private BigDecimal hourlyRate;
    private BigDecimal overtimeRate;
    private BigDecimal grossSalary; // Tong luong truoc khau tru
    private BigDecimal allowance; // Phu cap
    private BigDecimal bonus; // Thuong
    private BigDecimal deduction; // Khau tru
    private BigDecimal netSalary; // Luong thuc nhan
    private SalaryStatus status;

    /**
     * Constructor mac dinh
     */
    public Salary() {
        super();
        this.status = SalaryStatus.PENDING;
        this.baseSalary = BigDecimal.ZERO;
        this.totalHours = BigDecimal.ZERO;
        this.overtimeHours = BigDecimal.ZERO;
        this.hourlyRate = BigDecimal.ZERO;
        this.overtimeRate = BigDecimal.ZERO;
        this.grossSalary = BigDecimal.ZERO;
        this.allowance = BigDecimal.ZERO;
        this.bonus = BigDecimal.ZERO;
        this.deduction = BigDecimal.ZERO;
        this.netSalary = BigDecimal.ZERO;
    }

    /**
     * Constructor voi nhan vien va thang/nam
     */
    public Salary(Integer employeeId, Integer salaryMonth, Integer salaryYear) {
        this();
        this.employeeId = employeeId;
        this.salaryMonth = salaryMonth;
        this.salaryYear = salaryYear;
    }

    /**
     * Constructor day du
     */
    public Salary(Integer employeeId, Integer salaryMonth, Integer salaryYear,
            BigDecimal baseSalary, BigDecimal totalHours, BigDecimal overtimeHours,
            BigDecimal hourlyRate, BigDecimal overtimeRate, BigDecimal grossSalary,
            BigDecimal allowance, BigDecimal bonus, BigDecimal deduction,
            BigDecimal netSalary, SalaryStatus status) {
        this();
        this.employeeId = employeeId;
        this.salaryMonth = salaryMonth;
        this.salaryYear = salaryYear;
        this.baseSalary = baseSalary;
        this.totalHours = totalHours;
        this.overtimeHours = overtimeHours;
        this.hourlyRate = hourlyRate;
        this.overtimeRate = overtimeRate;
        this.grossSalary = grossSalary;
        this.allowance = allowance;
        this.bonus = bonus;
        this.deduction = deduction;
        this.netSalary = netSalary;
        this.status = status;
    }

    // Getter va Setter
    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public Integer getSalaryMonth() {
        return salaryMonth;
    }

    public void setSalaryMonth(Integer salaryMonth) {
        this.salaryMonth = salaryMonth;
    }

    public Integer getSalaryYear() {
        return salaryYear;
    }

    public void setSalaryYear(Integer salaryYear) {
        this.salaryYear = salaryYear;
    }

    public BigDecimal getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(BigDecimal baseSalary) {
        this.baseSalary = baseSalary;
    }

    public BigDecimal getTotalHours() {
        return totalHours;
    }

    public void setTotalHours(BigDecimal totalHours) {
        this.totalHours = totalHours;
    }

    public BigDecimal getOvertimeHours() {
        return overtimeHours;
    }

    public void setOvertimeHours(BigDecimal overtimeHours) {
        this.overtimeHours = overtimeHours;
    }

    public BigDecimal getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(BigDecimal hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public BigDecimal getOvertimeRate() {
        return overtimeRate;
    }

    public void setOvertimeRate(BigDecimal overtimeRate) {
        this.overtimeRate = overtimeRate;
    }

    public BigDecimal getGrossSalary() {
        return grossSalary;
    }

    public void setGrossSalary(BigDecimal grossSalary) {
        this.grossSalary = grossSalary;
    }

    public BigDecimal getAllowance() {
        return allowance;
    }

    public void setAllowance(BigDecimal allowance) {
        this.allowance = allowance;
    }

    public BigDecimal getBonus() {
        return bonus;
    }

    public void setBonus(BigDecimal bonus) {
        this.bonus = bonus;
    }

    public BigDecimal getDeduction() {
        return deduction;
    }

    public void setDeduction(BigDecimal deduction) {
        this.deduction = deduction;
    }

    public BigDecimal getNetSalary() {
        return netSalary;
    }

    public void setNetSalary(BigDecimal netSalary) {
        this.netSalary = netSalary;
    }

    public SalaryStatus getStatus() {
        return status;
    }

    public void setStatus(SalaryStatus status) {
        this.status = status;
    }

    /**
     * Kiem tra luong co dang cho duyet khong
     * 
     * @return true neu dang cho duyet, false neu khong
     */
    public boolean isPending() {
        return status == SalaryStatus.PENDING;
    }

    /**
     * Kiem tra luong da duoc duyet chua
     * 
     * @return true neu da duoc duyet, false neu chua
     */
    public boolean isApproved() {
        return status == SalaryStatus.APPROVED;
    }

    /**
     * Kiem tra luong da thanh toan chua
     * 
     * @return true neu da thanh toan, false neu chua
     */
    public boolean isPaid() {
        return status == SalaryStatus.PAID;
    }

    /**
     * Lay chuoi thang/nam luong
     * 
     * @return Chuoi thang/nam (VD: "01/2024")
     */
    public String getPeriodString() {
        if (salaryMonth == null || salaryYear == null) {
            return "Chua cau hinh";
        }
        return String.format("%02d/%04d", salaryMonth, salaryYear);
    }

    /**
     * Tinh luong theo gio
     * 
     * @return Luong theo gio = so gio lam viec × muc luong theo gio
     */
    public BigDecimal calculateHourlySalary() {
        if (totalHours == null || hourlyRate == null) {
            return BigDecimal.ZERO;
        }
        return totalHours.multiply(hourlyRate);
    }

    /**
     * Tinh luong lam them
     * 
     * @return Luong lam them = so gio lam them × muc luong lam them
     */
    public BigDecimal calculateOvertimeSalary() {
        if (overtimeHours == null || overtimeRate == null) {
            return BigDecimal.ZERO;
        }
        return overtimeHours.multiply(overtimeRate);
    }

    /**
     * Tinh tong luong truoc khau tru
     * 
     * @return Tong luong = luong co ban + luong theo gio + luong lam them + phu cap
     *         + thuong
     */
    public BigDecimal calculateGrossSalary() {
        BigDecimal hourlySalary = calculateHourlySalary();
        BigDecimal overtimeSalary = calculateOvertimeSalary();

        BigDecimal total = baseSalary != null ? baseSalary : BigDecimal.ZERO;
        total = total.add(hourlySalary);
        total = total.add(overtimeSalary);
        total = total.add(allowance != null ? allowance : BigDecimal.ZERO);
        total = total.add(bonus != null ? bonus : BigDecimal.ZERO);

        return total;
    }

    /**
     * Tinh luong thuc nhan
     * 
     * @return Luong thuc nhan = tong luong - khau tru
     */
    public BigDecimal calculateNetSalary() {
        BigDecimal gross = calculateGrossSalary();
        BigDecimal deduct = deduction != null ? deduction : BigDecimal.ZERO;
        return gross.subtract(deduct);
    }

    /**
     * Cap nhat cac gia tri tinh toan
     * Goi method nay sau khi thay doi cac gia tri thanh phan
     */
    public void recalculate() {
        this.grossSalary = calculateGrossSalary();
        this.netSalary = calculateNetSalary();
    }

    /**
     * Kiem tra luong co hop le khong
     * 
     * @return true neu hop le, false neu khong
     */
    public boolean isValidSalary() {
        // Luong thuc nhan khong the am
        if (netSalary != null && netSalary.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        // Tong luong truoc khau tru khong the am
        if (grossSalary != null && grossSalary.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        return true;
    }

    /**
     * Implement method abstract tu BaseEntity
     * Validate du lieu luong
     * 
     * @return true neu du lieu hop le, false neu khong
     */
    @Override
    public boolean isValid() {
        // Kiem tra ID nhan vien
        if (employeeId == null || employeeId <= 0) {
            return false;
        }

        // Kiem tra thang luong
        if (salaryMonth == null || salaryMonth < 1 || salaryMonth > 12) {
            return false;
        }

        // Kiem tra nam luong
        if (salaryYear == null || salaryYear < 2000 || salaryYear > 2100) {
            return false;
        }

        // Kiem tra cac gia tri tien te khong duoc am
        if (baseSalary != null && baseSalary.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        if (totalHours != null && totalHours.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        if (overtimeHours != null && overtimeHours.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        if (hourlyRate != null && hourlyRate.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        if (overtimeRate != null && overtimeRate.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        if (allowance != null && allowance.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        if (bonus != null && bonus.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        if (deduction != null && deduction.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        // Kiem tra luong hop le
        if (!isValidSalary()) {
            return false;
        }

        return true;
    }

    @Override
    public String toString() {
        return "Salary{" +
                "id=" + id +
                ", employeeId=" + employeeId +
                ", salaryMonth=" + salaryMonth +
                ", salaryYear=" + salaryYear +
                ", baseSalary=" + baseSalary +
                ", totalHours=" + totalHours +
                ", overtimeHours=" + overtimeHours +
                ", hourlyRate=" + hourlyRate +
                ", overtimeRate=" + overtimeRate +
                ", grossSalary=" + grossSalary +
                ", allowance=" + allowance +
                ", bonus=" + bonus +
                ", deduction=" + deduction +
                ", netSalary=" + netSalary +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
