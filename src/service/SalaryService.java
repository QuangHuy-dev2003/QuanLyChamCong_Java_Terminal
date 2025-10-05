package service;

import java.math.BigDecimal;
import java.util.List;
import model.Salary;

/**
 * Interface Service cho Salary
 * Định nghĩa các phương thức business logic cho quản lý lương
 */
public interface SalaryService {

    /**
     * Tạo mới bản ghi lương với validation và thông báo kết quả
     * 
     * @param salary Bản ghi lương cần tạo
     * @return true nếu tạo thành công
     */
    boolean createSalary(Salary salary);

    /**
     * Cập nhật bản ghi lương với validation và thông báo kết quả
     * 
     * @param salary Bản ghi lương cần cập nhật
     * @return true nếu cập nhật thành công
     */
    boolean updateSalary(Salary salary);

    /**
     * Xóa bản ghi lương với thông báo kết quả
     * 
     * @param salaryId ID bản ghi lương cần xóa
     * @return true nếu xóa thành công
     */
    boolean deleteSalary(Integer salaryId);

    /**
     * Lấy bản ghi lương theo ID
     * 
     * @param id ID bản ghi lương
     * @return Bản ghi lương nếu tìm thấy, null nếu không
     */
    Salary getSalaryById(Integer id);

    /**
     * Lấy tất cả bản ghi lương
     * 
     * @return Danh sách tất cả bản ghi lương
     */
    List<Salary> getAllSalaries();

    /**
     * Tìm bản ghi lương theo nhân viên và tháng/năm
     * 
     * @param employeeId ID nhân viên
     * @param month      Tháng
     * @param year       Năm
     * @return Bản ghi lương nếu tìm thấy, null nếu không
     */
    Salary getSalaryByEmployeeAndMonthYear(Integer employeeId, int month, int year);

    /**
     * Lấy bản ghi lương theo nhân viên
     * 
     * @param employeeId ID nhân viên
     * @return Danh sách bản ghi lương của nhân viên
     */
    List<Salary> getSalariesByEmployee(Integer employeeId);

    /**
     * Lấy bản ghi lương theo tháng
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Danh sách bản ghi lương trong tháng
     */
    List<Salary> getSalariesByMonth(int month, int year);

    /**
     * Lấy bản ghi lương theo năm
     * 
     * @param year Năm
     * @return Danh sách bản ghi lương trong năm
     */
    List<Salary> getSalariesByYear(int year);

    /**
     * Lấy bản ghi lương theo trạng thái
     * 
     * @param status Trạng thái lương
     * @return Danh sách bản ghi lương theo trạng thái
     */
    List<Salary> getSalariesByStatus(Salary.SalaryStatus status);

    /**
     * Lấy bản ghi lương chưa thanh toán
     * 
     * @return Danh sách bản ghi lương chưa thanh toán
     */
    List<Salary> getUnpaidSalaries();

    /**
     * Lấy bản ghi lương đã thanh toán
     * 
     * @return Danh sách bản ghi lương đã thanh toán
     */
    List<Salary> getPaidSalaries();

    /**
     * Lấy bản ghi lương theo khoảng lương
     * 
     * @param minSalary Lương tối thiểu
     * @param maxSalary Lương tối đa
     * @return Danh sách bản ghi lương trong khoảng
     */
    List<Salary> getSalariesBySalaryRange(BigDecimal minSalary, BigDecimal maxSalary);

    /**
     * Lấy bản ghi lương có phụ cấp
     * 
     * @return Danh sách bản ghi lương có phụ cấp
     */
    List<Salary> getSalariesWithAllowance();

    /**
     * Lấy bản ghi lương có thưởng
     * 
     * @return Danh sách bản ghi lương có thưởng
     */
    List<Salary> getSalariesWithBonus();

    /**
     * Lấy bản ghi lương có khấu trừ
     * 
     * @return Danh sách bản ghi lương có khấu trừ
     */
    List<Salary> getSalariesWithDeduction();

    /**
     * Cập nhật trạng thái lương
     * 
     * @param salaryId ID bản ghi lương
     * @param status   Trạng thái mới
     * @return true nếu cập nhật thành công
     */
    boolean updateSalaryStatus(Integer salaryId, Salary.SalaryStatus status);

    /**
     * Cập nhật phụ cấp
     * 
     * @param salaryId  ID bản ghi lương
     * @param allowance Phụ cấp mới
     * @return true nếu cập nhật thành công
     */
    boolean updateAllowance(Integer salaryId, BigDecimal allowance);

    /**
     * Cập nhật thưởng
     * 
     * @param salaryId ID bản ghi lương
     * @param bonus    Thưởng mới
     * @return true nếu cập nhật thành công
     */
    boolean updateBonus(Integer salaryId, BigDecimal bonus);

    /**
     * Cập nhật khấu trừ
     * 
     * @param salaryId  ID bản ghi lương
     * @param deduction Khấu trừ mới
     * @return true nếu cập nhật thành công
     */
    boolean updateDeduction(Integer salaryId, BigDecimal deduction);

    /**
     * Cập nhật ghi chú
     * 
     * @param salaryId ID bản ghi lương
     * @param notes    Ghi chú mới
     * @return true nếu cập nhật thành công
     */
    boolean updateNotes(Integer salaryId, String notes);

    /**
     * Tính lại lương
     * 
     * @param salaryId ID bản ghi lương
     * @return true nếu tính lại thành công
     */
    boolean recalculateSalary(Integer salaryId);

    /**
     * Tính lương cho nhân viên trong tháng
     * 
     * @param employeeId ID nhân viên
     * @param month      Tháng
     * @param year       Năm
     * @return true nếu tính lương thành công
     */
    boolean calculateSalaryForEmployee(Integer employeeId, int month, int year);

    /**
     * Tính lương cho tất cả nhân viên trong tháng
     * 
     * @param month Tháng
     * @param year  Năm
     * @return true nếu tính lương thành công
     */
    boolean calculateSalaryForAllEmployees(int month, int year);

    /**
     * Tính tổng lương thô trong tháng
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Tổng lương thô
     */
    BigDecimal calculateTotalGrossSalary(int month, int year);

    /**
     * Tính tổng lương thực nhận trong tháng
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Tổng lương thực nhận
     */
    BigDecimal calculateTotalNetSalary(int month, int year);

    /**
     * Tính tổng phụ cấp trong tháng
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Tổng phụ cấp
     */
    BigDecimal calculateTotalAllowance(int month, int year);

    /**
     * Tính tổng thưởng trong tháng
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Tổng thưởng
     */
    BigDecimal calculateTotalBonus(int month, int year);

    /**
     * Tính tổng khấu trừ trong tháng
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Tổng khấu trừ
     */
    BigDecimal calculateTotalDeduction(int month, int year);

    /**
     * Tính lương trung bình trong tháng
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Lương trung bình
     */
    BigDecimal calculateAverageSalary(int month, int year);

    /**
     * Tính lương cao nhất trong tháng
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Lương cao nhất
     */
    BigDecimal calculateHighestSalary(int month, int year);

    /**
     * Tính lương thấp nhất trong tháng
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Lương thấp nhất
     */
    BigDecimal calculateLowestSalary(int month, int year);

    /**
     * Kiểm tra lương đã được tính chưa
     * 
     * @param employeeId ID nhân viên
     * @param month      Tháng
     * @param year       Năm
     * @return true nếu đã được tính
     */
    boolean isSalaryCalculated(Integer employeeId, int month, int year);

    /**
     * Kiểm tra lương đã được thanh toán chưa
     * 
     * @param salaryId ID bản ghi lương
     * @return true nếu đã được thanh toán
     */
    boolean isSalaryPaid(Integer salaryId);

    /**
     * Lấy số lượng bản ghi lương
     * 
     * @return Tổng số bản ghi lương
     */
    long getSalaryCount();

    /**
     * Lấy số lượng bản ghi lương theo nhân viên
     * 
     * @param employeeId ID nhân viên
     * @return Số lượng bản ghi lương
     */
    int getSalaryCountByEmployee(Integer employeeId);

    /**
     * Lấy số lượng bản ghi lương theo tháng
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Số lượng bản ghi lương
     */
    int getSalaryCountByMonth(int month, int year);

    /**
     * Lấy số lượng bản ghi lương chưa thanh toán
     * 
     * @return Số lượng bản ghi lương chưa thanh toán
     */
    int getUnpaidSalaryCount();

    /**
     * Lấy số lượng bản ghi lương đã thanh toán
     * 
     * @return Số lượng bản ghi lương đã thanh toán
     */
    int getPaidSalaryCount();

    /**
     * Lấy báo cáo lương
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Thông tin báo cáo lương
     */
    String getSalaryReport(int month, int year);

    /**
     * Lấy báo cáo lương theo năm
     * 
     * @param year Năm
     * @return Thông tin báo cáo lương
     */
    String getYearlySalaryReport(int year);

    /**
     * Lấy báo cáo lương theo nhân viên
     * 
     * @param employeeId ID nhân viên
     * @param year       Năm
     * @return Thông tin báo cáo lương
     */
    String getEmployeeSalaryReport(Integer employeeId, int year);

    /**
     * Lấy báo cáo lương chưa thanh toán
     * 
     * @return Thông tin báo cáo lương chưa thanh toán
     */
    String getUnpaidSalaryReport();

    /**
     * Lấy báo cáo thống kê lương
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Thông tin thống kê lương
     */
    String getSalaryStatistics(int month, int year);

    /**
     * Hiển thị thông tin bản ghi lương
     * 
     * @param salary Bản ghi lương cần hiển thị
     */
    void displaySalaryInfo(Salary salary);

    /**
     * Hiển thị danh sách bản ghi lương
     * 
     * @param salaries Danh sách bản ghi lương
     */
    void displaySalaryList(List<Salary> salaries);

    /**
     * Hiển thị thống kê lương
     */
    void displaySalaryStatistics();

    /**
     * Tìm kiếm bản ghi lương theo nhiều tiêu chí
     * 
     * @param employeeId ID nhân viên (null = tất cả)
     * @param month      Tháng (null = tất cả)
     * @param year       Năm (null = tất cả)
     * @param status     Trạng thái (null = tất cả)
     * @param minSalary  Lương tối thiểu (null = không giới hạn)
     * @param maxSalary  Lương tối đa (null = không giới hạn)
     * @return Danh sách bản ghi lương thỏa mãn
     */
    List<Salary> searchSalaries(Integer employeeId, Integer month, Integer year,
            Salary.SalaryStatus status, BigDecimal minSalary, BigDecimal maxSalary);

    /**
     * Sắp xếp bản ghi lương theo tháng
     * 
     * @param salaries Danh sách bản ghi lương
     * @return Danh sách bản ghi lương đã sắp xếp
     */
    List<Salary> sortSalariesByMonth(List<Salary> salaries);

    /**
     * Sắp xếp bản ghi lương theo lương thực nhận
     * 
     * @param salaries Danh sách bản ghi lương
     * @return Danh sách bản ghi lương đã sắp xếp
     */
    List<Salary> sortSalariesByNetSalary(List<Salary> salaries);

    /**
     * Lấy nhân viên có lương cao nhất
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Nhân viên có lương cao nhất
     */
    String getEmployeeWithHighestSalary(int month, int year);

    /**
     * Lấy nhân viên có lương thấp nhất
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Nhân viên có lương thấp nhất
     */
    String getEmployeeWithLowestSalary(int month, int year);

    /**
     * Lấy nhân viên có phụ cấp cao nhất
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Nhân viên có phụ cấp cao nhất
     */
    String getEmployeeWithHighestAllowance(int month, int year);

    /**
     * Lấy nhân viên có thưởng cao nhất
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Nhân viên có thưởng cao nhất
     */
    String getEmployeeWithHighestBonus(int month, int year);

    /**
     * Xuất báo cáo lương ra file
     * 
     * @param month    Tháng
     * @param year     Năm
     * @param filePath Đường dẫn file
     * @return true nếu xuất thành công
     */
    boolean exportSalaryReport(int month, int year, String filePath);

    /**
     * Xuất báo cáo lương theo nhân viên ra file
     * 
     * @param employeeId ID nhân viên
     * @param year       Năm
     * @param filePath   Đường dẫn file
     * @return true nếu xuất thành công
     */
    boolean exportEmployeeSalaryReport(Integer employeeId, int year, String filePath);
}

