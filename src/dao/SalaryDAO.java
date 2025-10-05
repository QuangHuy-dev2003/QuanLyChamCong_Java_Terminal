package dao;

import java.math.BigDecimal;
import java.util.List;
import model.Salary;

/**
 * DAO interface cho Salary
 * Dinh nghia cac phuong thuc truy van du lieu cho luong
 */
public interface SalaryDAO {

    /**
     * Tim luong theo nhan vien va thang/nam
     * 
     * @param employeeId  ID nhan vien
     * @param salaryMonth Thang luong (1-12)
     * @param salaryYear  Nam luong
     * @return Luong neu tim thay, null neu khong
     */
    Salary findByEmployeeAndPeriod(Integer employeeId, Integer salaryMonth, Integer salaryYear);

    /**
     * Tim tat ca luong cua mot nhan vien
     * 
     * @param employeeId ID nhan vien
     * @return Danh sach luong cua nhan vien
     */
    List<Salary> findByEmployee(Integer employeeId);

    /**
     * Tim luong cua nhan vien trong khoang thoi gian
     * 
     * @param employeeId ID nhan vien
     * @param startMonth Thang bat dau
     * @param startYear  Nam bat dau
     * @param endMonth   Thang ket thuc
     * @param endYear    Nam ket thuc
     * @return Danh sach luong trong khoang thoi gian
     */
    List<Salary> findByEmployeeAndPeriodRange(Integer employeeId, Integer startMonth, Integer startYear,
            Integer endMonth, Integer endYear);

    /**
     * Tim luong theo thang/nam
     * 
     * @param salaryMonth Thang luong (1-12)
     * @param salaryYear  Nam luong
     * @return Danh sach luong trong thang/nam
     */
    List<Salary> findByPeriod(Integer salaryMonth, Integer salaryYear);

    /**
     * Tim luong trong khoang thoi gian
     * 
     * @param startMonth Thang bat dau
     * @param startYear  Nam bat dau
     * @param endMonth   Thang ket thuc
     * @param endYear    Nam ket thuc
     * @return Danh sach luong trong khoang thoi gian
     */
    List<Salary> findByPeriodRange(Integer startMonth, Integer startYear, Integer endMonth, Integer endYear);

    /**
     * Tim luong theo trang thai
     * 
     * @param status Trang thai luong
     * @return Danh sach luong theo trang thai
     */
    List<Salary> findByStatus(Salary.SalaryStatus status);

    /**
     * Tim luong theo trang thai trong khoang thoi gian
     * 
     * @param status     Trang thai luong
     * @param startMonth Thang bat dau
     * @param startYear  Nam bat dau
     * @param endMonth   Thang ket thuc
     * @param endYear    Nam ket thuc
     * @return Danh sach luong theo trang thai trong khoang thoi gian
     */
    List<Salary> findByStatusAndPeriodRange(Salary.SalaryStatus status, Integer startMonth, Integer startYear,
            Integer endMonth, Integer endYear);

    /**
     * Tim luong cho duyet
     * 
     * @return Danh sach luong cho duyet
     */
    List<Salary> findPendingSalaries();

    /**
     * Tim luong da duoc duyet
     * 
     * @return Danh sach luong da duoc duyet
     */
    List<Salary> findApprovedSalaries();

    /**
     * Tim luong da thanh toan
     * 
     * @return Danh sach luong da thanh toan
     */
    List<Salary> findPaidSalaries();

    /**
     * Tim luong theo muc luong
     * 
     * @param minSalary Muc luong toi thieu
     * @param maxSalary Muc luong toi da
     * @return Danh sach luong trong khoang muc luong
     */
    List<Salary> findBySalaryRange(BigDecimal minSalary, BigDecimal maxSalary);

    /**
     * Tim luong co phu cap
     * 
     * @param minAllowance Muc phu cap toi thieu
     * @return Danh sach luong co phu cap >= minAllowance
     */
    List<Salary> findByAllowance(BigDecimal minAllowance);

    /**
     * Tim luong co thuong
     * 
     * @param minBonus Muc thuong toi thieu
     * @return Danh sach luong co thuong >= minBonus
     */
    List<Salary> findByBonus(BigDecimal minBonus);

    /**
     * Tim luong co khau tru
     * 
     * @param minDeduction Muc khau tru toi thieu
     * @return Danh sach luong co khau tru >= minDeduction
     */
    List<Salary> findByDeduction(BigDecimal minDeduction);

    /**
     * Tim luong co lam them gio
     * 
     * @param minOvertimeHours So gio lam them toi thieu
     * @return Danh sach luong co lam them gio >= minOvertimeHours
     */
    List<Salary> findByOvertimeHours(BigDecimal minOvertimeHours);

    /**
     * Tim luong theo so gio lam viec
     * 
     * @param minHours So gio toi thieu
     * @param maxHours So gio toi da
     * @return Danh sach luong theo khoang so gio lam viec
     */
    List<Salary> findByWorkHoursRange(BigDecimal minHours, BigDecimal maxHours);

    /**
     * Tim luong theo nam
     * 
     * @param salaryYear Nam luong
     * @return Danh sach luong trong nam
     */
    List<Salary> findByYear(Integer salaryYear);

    /**
     * Tim luong theo thang
     * 
     * @param salaryMonth Thang luong (1-12)
     * @return Danh sach luong trong thang (tat ca cac nam)
     */
    List<Salary> findByMonth(Integer salaryMonth);

    /**
     * Dem so luong theo trang thai
     * 
     * @param status Trang thai luong
     * @return So luong luong theo trang thai
     */
    long countByStatus(Salary.SalaryStatus status);

    /**
     * Dem so luong trong thang/nam
     * 
     * @param salaryMonth Thang luong
     * @param salaryYear  Nam luong
     * @return So luong luong trong thang/nam
     */
    long countByPeriod(Integer salaryMonth, Integer salaryYear);

    /**
     * Dem so luong trong nam
     * 
     * @param salaryYear Nam luong
     * @return So luong luong trong nam
     */
    long countByYear(Integer salaryYear);

    /**
     * Tinh tong luong theo thang/nam
     * 
     * @param salaryMonth Thang luong
     * @param salaryYear  Nam luong
     * @return Tong luong trong thang/nam
     */
    BigDecimal calculateTotalSalaryByPeriod(Integer salaryMonth, Integer salaryYear);

    /**
     * Tinh tong luong theo nam
     * 
     * @param salaryYear Nam luong
     * @return Tong luong trong nam
     */
    BigDecimal calculateTotalSalaryByYear(Integer salaryYear);

    /**
     * Tinh luong trung binh theo thang/nam
     * 
     * @param salaryMonth Thang luong
     * @param salaryYear  Nam luong
     * @return Luong trung binh trong thang/nam
     */
    BigDecimal calculateAverageSalaryByPeriod(Integer salaryMonth, Integer salaryYear);

    /**
     * Tinh tong phu cap theo thang/nam
     * 
     * @param salaryMonth Thang luong
     * @param salaryYear  Nam luong
     * @return Tong phu cap trong thang/nam
     */
    BigDecimal calculateTotalAllowanceByPeriod(Integer salaryMonth, Integer salaryYear);

    /**
     * Tinh tong thuong theo thang/nam
     * 
     * @param salaryMonth Thang luong
     * @param salaryYear  Nam luong
     * @return Tong thuong trong thang/nam
     */
    BigDecimal calculateTotalBonusByPeriod(Integer salaryMonth, Integer salaryYear);

    /**
     * Tinh tong khau tru theo thang/nam
     * 
     * @param salaryMonth Thang luong
     * @param salaryYear  Nam luong
     * @return Tong khau tru trong thang/nam
     */
    BigDecimal calculateTotalDeductionByPeriod(Integer salaryMonth, Integer salaryYear);

    /**
     * Kiem tra nhan vien da co luong trong thang/nam chua
     * 
     * @param employeeId  ID nhan vien
     * @param salaryMonth Thang luong
     * @param salaryYear  Nam luong
     * @return true neu da co luong, false neu chua
     */
    boolean hasSalaryRecord(Integer employeeId, Integer salaryMonth, Integer salaryYear);

    /**
     * Cap nhat trang thai luong
     * 
     * @param salaryId ID luong
     * @param status   Trang thai moi
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateStatus(Integer salaryId, Salary.SalaryStatus status);

    /**
     * Cap nhat phu cap
     * 
     * @param salaryId  ID luong
     * @param allowance Phu cap moi
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateAllowance(Integer salaryId, BigDecimal allowance);

    /**
     * Cap nhat thuong
     * 
     * @param salaryId ID luong
     * @param bonus    Thuong moi
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateBonus(Integer salaryId, BigDecimal bonus);

    /**
     * Cap nhat khau tru
     * 
     * @param salaryId  ID luong
     * @param deduction Khau tru moi
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateDeduction(Integer salaryId, BigDecimal deduction);

    /**
     * Cap nhat luong co ban
     * 
     * @param salaryId   ID luong
     * @param baseSalary Luong co ban moi
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateBaseSalary(Integer salaryId, BigDecimal baseSalary);

    /**
     * Cap nhat so gio lam viec
     * 
     * @param salaryId      ID luong
     * @param totalHours    Tong so gio lam viec
     * @param overtimeHours So gio lam them
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateWorkHours(Integer salaryId, BigDecimal totalHours, BigDecimal overtimeHours);

    /**
     * Cap nhat muc luong theo gio
     * 
     * @param salaryId     ID luong
     * @param hourlyRate   Muc luong theo gio
     * @param overtimeRate Muc luong lam them
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateHourlyRates(Integer salaryId, BigDecimal hourlyRate, BigDecimal overtimeRate);

    /**
     * Tinh toan lai luong
     * 
     * @param salaryId ID luong
     * @return true neu tinh toan thanh cong, false neu that bai
     */
    boolean recalculateSalary(Integer salaryId);

    /**
     * Tim kiem luong theo nhieu tieu chi
     * 
     * @param employeeId  ID nhan vien (co the null)
     * @param status      Trang thai (co the null)
     * @param salaryMonth Thang luong (co the null)
     * @param salaryYear  Nam luong (co the null)
     * @param minSalary   Muc luong toi thieu (co the null)
     * @param maxSalary   Muc luong toi da (co the null)
     * @return Danh sach luong thoa man dieu kien
     */
    List<Salary> searchSalaries(Integer employeeId, Salary.SalaryStatus status,
            Integer salaryMonth, Integer salaryYear,
            BigDecimal minSalary, BigDecimal maxSalary);

    /**
     * Lay bao cao luong theo thang
     * 
     * @param salaryMonth Thang luong
     * @param salaryYear  Nam luong
     * @return Chuoi bao cao luong theo thang
     */
    String getMonthlySalaryReport(Integer salaryMonth, Integer salaryYear);

    /**
     * Lay bao cao luong theo nam
     * 
     * @param salaryYear Nam luong
     * @return Chuoi bao cao luong theo nam
     */
    String getYearlySalaryReport(Integer salaryYear);

    /**
     * Lay thong ke luong
     * 
     * @param startMonth Thang bat dau
     * @param startYear  Nam bat dau
     * @param endMonth   Thang ket thuc
     * @param endYear    Nam ket thuc
     * @return Chuoi thong ke luong
     */
    String getSalaryStatistics(Integer startMonth, Integer startYear, Integer endMonth, Integer endYear);
}
