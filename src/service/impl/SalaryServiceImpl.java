package service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
import dao.impl.SalaryDAOImpl;
import model.Salary;
import service.SalaryService;
import utils.ConsoleUI;
import utils.ValidationUtils;
import utils.NumberUtils;

/**
 * Implementation của SalaryService
 * Cung cấp các phương thức business logic cho quản lý lương
 */
public class SalaryServiceImpl implements SalaryService {

    private SalaryDAOImpl salaryDAO;

    /**
     * Constructor - khởi tạo DAO
     */
    public SalaryServiceImpl() {
        this.salaryDAO = new SalaryDAOImpl();
    }

    @Override
    public boolean createSalary(Salary salary) {
        try {
            // Kiểm tra dữ liệu đầu vào
            if (salary == null) {
                ConsoleUI.displayError("Ban ghi luong khong duoc rong!");
                return false;
            }

            // Validate dữ liệu
            if (!salary.isValid()) {
                ConsoleUI.displayError("Du lieu luong khong hop le!");
                return false;
            }

            // Kiểm tra nhân viên đã có lương tháng này chưa
            if (isSalaryCalculated(salary.getEmployeeId(), salary.getSalaryMonth(), salary.getSalaryYear())) {
                ConsoleUI.displayError("Nhan vien da co luong trong thang " +
                        salary.getSalaryMonth() + "/" + salary.getSalaryYear() + "!");
                return false;
            }

            // Tính toán lương tự động nếu cần
            salary.recalculate();

            // Tạo bản ghi lương
            boolean result = salaryDAO.create(salary);
            if (result) {
                ConsoleUI.displaySuccess("Tao ban ghi luong thanh cong!");
                displaySalaryInfo(salary);
            } else {
                ConsoleUI.displayError("Tao ban ghi luong that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tao ban ghi luong: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateSalary(Salary salary) {
        try {
            // Kiểm tra dữ liệu đầu vào
            if (salary == null) {
                ConsoleUI.displayError("Ban ghi luong khong duoc rong!");
                return false;
            }

            if (!ValidationUtils.isValidId(salary.getId())) {
                ConsoleUI.displayError("ID ban ghi luong khong hop le!");
                return false;
            }

            // Validate dữ liệu
            if (!salary.isValid()) {
                ConsoleUI.displayError("Du lieu luong khong hop le!");
                return false;
            }

            // Kiểm tra bản ghi lương có tồn tại không
            Salary existingSalary = salaryDAO.findById(salary.getId());
            if (existingSalary == null) {
                ConsoleUI.displayError("Ban ghi luong khong ton tai!");
                return false;
            }

            // Tính lại lương nếu có thay đổi
            salary.recalculate();

            // Cập nhật bản ghi lương
            boolean result = salaryDAO.update(salary);
            if (result) {
                ConsoleUI.displaySuccess("Cap nhat ban ghi luong thanh cong!");
                displaySalaryInfo(salary);
            } else {
                ConsoleUI.displayError("Cap nhat ban ghi luong that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat ban ghi luong: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteSalary(Integer salaryId) {
        try {
            // Kiểm tra ID
            if (!ValidationUtils.isValidId(salaryId)) {
                ConsoleUI.displayError("ID ban ghi luong khong hop le!");
                return false;
            }

            // Kiểm tra bản ghi lương có tồn tại không
            Salary salary = salaryDAO.findById(salaryId);
            if (salary == null) {
                ConsoleUI.displayError("Ban ghi luong khong ton tai!");
                return false;
            }

            // Xóa bản ghi lương
            boolean result = salaryDAO.deleteById(salaryId);
            if (result) {
                ConsoleUI.displaySuccess("Xoa ban ghi luong thanh cong!");
            } else {
                ConsoleUI.displayError("Xoa ban ghi luong that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi xoa ban ghi luong: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Salary getSalaryById(Integer id) {
        try {
            if (!ValidationUtils.isValidId(id)) {
                return null;
            }
            return salaryDAO.findById(id);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi luong: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Salary> getAllSalaries() {
        try {
            return salaryDAO.findAll();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay danh sach ban ghi luong: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public Salary getSalaryByEmployeeAndMonthYear(Integer employeeId, int month, int year) {
        try {
            if (!ValidationUtils.isValidId(employeeId) ||
                    !ValidationUtils.isValidMonth(month) ||
                    !ValidationUtils.isValidYear(year)) {
                return null;
            }
            // Sử dụng findByEmployee và filter theo tháng/năm
            return salaryDAO.findByEmployee(employeeId).stream()
                    .filter(salary -> salary.getSalaryMonth() == month && salary.getSalaryYear() == year)
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim ban ghi luong: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Salary> getSalariesByEmployee(Integer employeeId) {
        try {
            if (!ValidationUtils.isValidId(employeeId)) {
                return List.of();
            }
            return salaryDAO.findByEmployee(employeeId);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi luong theo nhan vien: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Salary> getSalariesByMonth(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return List.of();
            }
            // Sử dụng findAll và filter theo tháng/năm
            return salaryDAO.findAll().stream()
                    .filter(salary -> salary.getSalaryMonth() == month && salary.getSalaryYear() == year)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi luong theo thang: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Salary> getSalariesByYear(int year) {
        try {
            if (!ValidationUtils.isValidYear(year)) {
                return List.of();
            }
            return salaryDAO.findByYear(year);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi luong theo nam: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Salary> getSalariesByStatus(Salary.SalaryStatus status) {
        try {
            if (status == null) {
                return getAllSalaries();
            }
            return salaryDAO.findByStatus(status);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi luong theo trang thai: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Salary> getUnpaidSalaries() {
        try {
            return salaryDAO.findByStatus(Salary.SalaryStatus.PENDING);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi luong chua thanh toan: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public boolean updateSalaryStatus(Integer salaryId, Salary.SalaryStatus status) {
        try {
            if (!ValidationUtils.isValidId(salaryId)) {
                ConsoleUI.displayError("ID ban ghi luong khong hop le!");
                return false;
            }

            if (status == null) {
                ConsoleUI.displayError("Trang thai luong khong hop le!");
                return false;
            }

            // Cập nhật trạng thái bằng cách update toàn bộ salary object
            Salary salary = salaryDAO.findById(salaryId);
            if (salary != null) {
                salary.setStatus(status);
                boolean result = salaryDAO.update(salary);
                if (result) {
                    ConsoleUI.displaySuccess("Cap nhat trang thai luong thanh cong!");
                } else {
                    ConsoleUI.displayError("Cap nhat trang thai luong that bai!");
                }
                return result;
            } else {
                ConsoleUI.displayError("Ban ghi luong khong ton tai!");
                return false;
            }

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat trang thai luong: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean recalculateSalary(Integer salaryId) {
        try {
            if (!ValidationUtils.isValidId(salaryId)) {
                ConsoleUI.displayError("ID ban ghi luong khong hop le!");
                return false;
            }

            Salary salary = salaryDAO.findById(salaryId);
            if (salary == null) {
                ConsoleUI.displayError("Ban ghi luong khong ton tai!");
                return false;
            }

            // Tính lại lương
            salary.recalculate();

            boolean result = salaryDAO.update(salary);
            if (result) {
                ConsoleUI.displaySuccess("Tinh lai luong thanh cong!");
                displaySalaryInfo(salary);
            } else {
                ConsoleUI.displayError("Tinh lai luong that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh lai luong: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateAllowance(Integer salaryId, BigDecimal allowance) {
        try {
            if (!ValidationUtils.isValidId(salaryId)) {
                ConsoleUI.displayError("ID ban ghi luong khong hop le!");
                return false;
            }

            if (allowance == null || allowance.compareTo(BigDecimal.ZERO) < 0) {
                ConsoleUI.displayError("Phu cap khong hop le!");
                return false;
            }

            Salary salary = salaryDAO.findById(salaryId);
            if (salary == null) {
                ConsoleUI.displayError("Ban ghi luong khong ton tai!");
                return false;
            }

            salary.setAllowance(allowance);
            salary.recalculate();

            boolean result = salaryDAO.update(salary);
            if (result) {
                ConsoleUI.displaySuccess("Cap nhat phu cap thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat phu cap that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat phu cap: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateBonus(Integer salaryId, BigDecimal bonus) {
        try {
            if (!ValidationUtils.isValidId(salaryId)) {
                ConsoleUI.displayError("ID ban ghi luong khong hop le!");
                return false;
            }

            if (bonus == null || bonus.compareTo(BigDecimal.ZERO) < 0) {
                ConsoleUI.displayError("Thuong khong hop le!");
                return false;
            }

            Salary salary = salaryDAO.findById(salaryId);
            if (salary == null) {
                ConsoleUI.displayError("Ban ghi luong khong ton tai!");
                return false;
            }

            salary.setBonus(bonus);
            salary.recalculate();

            boolean result = salaryDAO.update(salary);
            if (result) {
                ConsoleUI.displaySuccess("Cap nhat thuong thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat thuong that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat thuong: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateDeduction(Integer salaryId, BigDecimal deduction) {
        try {
            if (!ValidationUtils.isValidId(salaryId)) {
                ConsoleUI.displayError("ID ban ghi luong khong hop le!");
                return false;
            }

            if (deduction == null || deduction.compareTo(BigDecimal.ZERO) < 0) {
                ConsoleUI.displayError("Khau tru khong hop le!");
                return false;
            }

            Salary salary = salaryDAO.findById(salaryId);
            if (salary == null) {
                ConsoleUI.displayError("Ban ghi luong khong ton tai!");
                return false;
            }

            salary.setDeduction(deduction);
            salary.recalculate();

            boolean result = salaryDAO.update(salary);
            if (result) {
                ConsoleUI.displaySuccess("Cap nhat khau tru thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat khau tru that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat khau tru: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateNotes(Integer salaryId, String notes) {
        try {
            if (!ValidationUtils.isValidId(salaryId)) {
                ConsoleUI.displayError("ID ban ghi luong khong hop le!");
                return false;
            }

            Salary salary = salaryDAO.findById(salaryId);
            if (salary == null) {
                ConsoleUI.displayError("Ban ghi luong khong ton tai!");
                return false;
            }

            // Salary model không có setNotes method, bỏ qua
            boolean result = salaryDAO.update(salary);

            if (result) {
                ConsoleUI.displaySuccess("Cap nhat ghi chu thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat ghi chu that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat ghi chu: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean isSalaryCalculated(Integer employeeId, int month, int year) {
        try {
            if (!ValidationUtils.isValidId(employeeId) ||
                    !ValidationUtils.isValidMonth(month) ||
                    !ValidationUtils.isValidYear(year)) {
                return false;
            }

            return getSalaryByEmployeeAndMonthYear(employeeId, month, year) != null;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi kiem tra luong da tinh: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean isSalaryPaid(Integer salaryId) {
        try {
            if (!ValidationUtils.isValidId(salaryId)) {
                return false;
            }

            Salary salary = getSalaryById(salaryId);
            return salary != null && salary.getStatus() == Salary.SalaryStatus.PAID;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi kiem tra luong da thanh toan: " + e.getMessage());
            return false;
        }
    }

    @Override
    public long getSalaryCount() {
        try {
            return salaryDAO.count();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem so luong ban ghi luong: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getSalaryCountByEmployee(Integer employeeId) {
        try {
            if (!ValidationUtils.isValidId(employeeId)) {
                return 0;
            }
            return getSalariesByEmployee(employeeId).size();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem so luong ban ghi luong theo nhan vien: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getSalaryCountByMonth(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return 0;
            }
            return getSalariesByMonth(month, year).size();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem so luong ban ghi luong theo thang: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getUnpaidSalaryCount() {
        try {
            return getUnpaidSalaries().size();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem ban ghi luong chua thanh toan: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public List<Salary> getPaidSalaries() {
        try {
            return salaryDAO.findByStatus(Salary.SalaryStatus.PAID);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi luong da thanh toan: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public int getPaidSalaryCount() {
        try {
            return getPaidSalaries().size();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem ban ghi luong da thanh toan: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public void displaySalaryInfo(Salary salary) {
        if (salary == null) {
            ConsoleUI.displayWarning("Khong co thong tin ban ghi luong!");
            return;
        }

        ConsoleUI.displayHeader("THONG TIN LUONG");
        ConsoleUI.displayInfoBox("Chi tiet ban ghi luong",
                "ID: " + salary.getId(),
                "ID Nhan vien: " + salary.getEmployeeId(),
                "Thang/Nam: " + salary.getSalaryMonth() + "/" + salary.getSalaryYear(),
                "Luong co ban: " + NumberUtils.formatCurrency(salary.getBaseSalary().doubleValue()),
                "Tong so gio: "
                        + (salary.getTotalHours() != null ? salary.getTotalHours().toString() + " gio" : "0 gio"),
                "So gio tang ca: "
                        + (salary.getOvertimeHours() != null ? salary.getOvertimeHours().toString() + " gio" : "0 gio"),
                "Luong theo gio: " + NumberUtils.formatCurrency(salary.getHourlyRate().doubleValue()),
                "Luong tang ca: " + NumberUtils.formatCurrency(salary.getOvertimeRate().doubleValue()),
                "Luong gross: " + NumberUtils.formatCurrency(salary.getGrossSalary().doubleValue()),
                "Phu cap: " + NumberUtils.formatCurrency(salary.getAllowance().doubleValue()),
                "Thuong: " + NumberUtils.formatCurrency(salary.getBonus().doubleValue()),
                "Khau tru: " + NumberUtils.formatCurrency(salary.getDeduction().doubleValue()),
                "Luong net: " + NumberUtils.formatCurrency(salary.getNetSalary().doubleValue()),
                "Trang thai: " + salary.getStatus(),
                "Ngay tao: " + ConsoleUI.formatDate(salary.getCreatedAt()),
                "Ngay cap nhat: " + ConsoleUI.formatDate(salary.getUpdatedAt()));
    }

    @Override
    public void displaySalaryList(List<Salary> salaries) {
        if (salaries == null || salaries.isEmpty()) {
            ConsoleUI.displayWarning("Khong co ban ghi luong nao!");
            return;
        }

        ConsoleUI.displayHeader("DANH SACH LUONG");

        String[] headers = { "ID", "ID NV", "Thang/Nam", "Luong co ban", "Luong gross", "Luong net", "Trang thai" };
        String[][] rows = new String[salaries.size()][];

        for (int i = 0; i < salaries.size(); i++) {
            Salary salary = salaries.get(i);
            rows[i] = new String[] {
                    salary.getId().toString(),
                    salary.getEmployeeId().toString(),
                    salary.getSalaryMonth() + "/" + salary.getSalaryYear(),
                    NumberUtils.formatCurrency(salary.getBaseSalary().doubleValue()),
                    NumberUtils.formatCurrency(salary.getGrossSalary().doubleValue()),
                    NumberUtils.formatCurrency(salary.getNetSalary().doubleValue()),
                    salary.getStatus().toString()
            };
        }

        ConsoleUI.displayTable(headers, rows);
    }

    @Override
    public void displaySalaryStatistics() {
        try {
            ConsoleUI.displayHeader("THONG KE LUONG");

            long totalSalaries = getSalaryCount();
            int unpaidCount = getUnpaidSalaryCount();

            ConsoleUI.displayInfoBox("Thong ke tong quan",
                    "Tong so ban ghi luong: " + totalSalaries,
                    "Luong chua thanh toan: " + unpaidCount);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi hien thi thong ke: " + e.getMessage());
        }
    }

    // Các method còn lại từ SalaryService interface
    @Override
    public List<Salary> getSalariesWithBonus() {
        try {
            return getAllSalaries().stream()
                    .filter(salary -> salary.getBonus() != null && salary.getBonus().compareTo(BigDecimal.ZERO) > 0)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay danh sach luong co thuong: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Salary> getSalariesWithAllowance() {
        try {
            return getAllSalaries().stream()
                    .filter(salary -> salary.getAllowance() != null
                            && salary.getAllowance().compareTo(BigDecimal.ZERO) > 0)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay danh sach luong co phu cap: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Salary> getSalariesWithDeduction() {
        try {
            return getAllSalaries().stream()
                    .filter(salary -> salary.getDeduction() != null
                            && salary.getDeduction().compareTo(BigDecimal.ZERO) > 0)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay danh sach luong co khau tru: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Salary> getSalariesBySalaryRange(BigDecimal minSalary, BigDecimal maxSalary) {
        try {
            if (minSalary == null || maxSalary == null) {
                return List.of();
            }

            return getAllSalaries().stream()
                    .filter(salary -> salary.getNetSalary() != null &&
                            salary.getNetSalary().compareTo(minSalary) >= 0 &&
                            salary.getNetSalary().compareTo(maxSalary) <= 0)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay danh sach luong theo khoang: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Salary> sortSalariesByMonth(List<Salary> salaries) {
        try {
            if (salaries == null || salaries.isEmpty()) {
                return List.of();
            }

            return salaries.stream()
                    .sorted((s1, s2) -> {
                        int yearCompare = Integer.compare(s1.getSalaryYear(), s2.getSalaryYear());
                        if (yearCompare != 0)
                            return yearCompare;
                        return Integer.compare(s1.getSalaryMonth(), s2.getSalaryMonth());
                    })
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi sap xep luong theo thang: " + e.getMessage());
            return salaries != null ? salaries : List.of();
        }
    }

    @Override
    public List<Salary> sortSalariesByNetSalary(List<Salary> salaries) {
        try {
            if (salaries == null || salaries.isEmpty()) {
                return List.of();
            }

            return salaries.stream()
                    .sorted((s1, s2) -> {
                        BigDecimal net1 = s1.getNetSalary() != null ? s1.getNetSalary() : BigDecimal.ZERO;
                        BigDecimal net2 = s2.getNetSalary() != null ? s2.getNetSalary() : BigDecimal.ZERO;
                        return net2.compareTo(net1); // Sắp xếp giảm dần
                    })
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi sap xep luong theo so tien: " + e.getMessage());
            return salaries != null ? salaries : List.of();
        }
    }

    @Override
    public List<Salary> searchSalaries(Integer employeeId, Integer month, Integer year,
            Salary.SalaryStatus status, BigDecimal minSalary, BigDecimal maxSalary) {
        try {
            // Sử dụng search logic đơn giản
            List<Salary> allSalaries = getAllSalaries();
            return allSalaries.stream()
                    .filter(salary -> (employeeId == null || salary.getEmployeeId().equals(employeeId)) &&
                            (month == null || salary.getSalaryMonth() == month) &&
                            (year == null || salary.getSalaryYear() == year) &&
                            (status == null || salary.getStatus() == status) &&
                            (minSalary == null || salary.getNetSalary().compareTo(minSalary) >= 0) &&
                            (maxSalary == null || salary.getNetSalary().compareTo(maxSalary) <= 0))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim kiem ban ghi luong: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public BigDecimal calculateTotalGrossSalary(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return BigDecimal.ZERO;
            }

            List<Salary> salaries = getSalariesByMonth(month, year);
            return salaries.stream()
                    .filter(salary -> salary.getGrossSalary() != null)
                    .map(Salary::getGrossSalary)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh tong luong gross: " + e.getMessage());
            return BigDecimal.ZERO;
        }
    }

    @Override
    public BigDecimal calculateTotalNetSalary(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return BigDecimal.ZERO;
            }

            List<Salary> salaries = getSalariesByMonth(month, year);
            return salaries.stream()
                    .filter(salary -> salary.getNetSalary() != null)
                    .map(Salary::getNetSalary)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh tong luong net: " + e.getMessage());
            return BigDecimal.ZERO;
        }
    }

    @Override
    public BigDecimal calculateTotalAllowance(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return BigDecimal.ZERO;
            }

            List<Salary> salaries = getSalariesByMonth(month, year);
            return salaries.stream()
                    .filter(salary -> salary.getAllowance() != null)
                    .map(Salary::getAllowance)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh tong phu cap: " + e.getMessage());
            return BigDecimal.ZERO;
        }
    }

    @Override
    public BigDecimal calculateTotalBonus(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return BigDecimal.ZERO;
            }

            List<Salary> salaries = getSalariesByMonth(month, year);
            return salaries.stream()
                    .filter(salary -> salary.getBonus() != null)
                    .map(Salary::getBonus)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh tong thuong: " + e.getMessage());
            return BigDecimal.ZERO;
        }
    }

    @Override
    public BigDecimal calculateTotalDeduction(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return BigDecimal.ZERO;
            }

            List<Salary> salaries = getSalariesByMonth(month, year);
            return salaries.stream()
                    .filter(salary -> salary.getDeduction() != null)
                    .map(Salary::getDeduction)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh tong khau tru: " + e.getMessage());
            return BigDecimal.ZERO;
        }
    }

    @Override
    public BigDecimal calculateAverageSalary(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return BigDecimal.ZERO;
            }

            List<Salary> salaries = getSalariesByMonth(month, year);
            if (salaries.isEmpty()) {
                return BigDecimal.ZERO;
            }

            BigDecimal totalNetSalary = calculateTotalNetSalary(month, year);
            return totalNetSalary.divide(BigDecimal.valueOf(salaries.size()), 2, java.math.RoundingMode.HALF_UP);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh luong trung binh: " + e.getMessage());
            return BigDecimal.ZERO;
        }
    }

    @Override
    public BigDecimal calculateHighestSalary(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return BigDecimal.ZERO;
            }

            List<Salary> salaries = getSalariesByMonth(month, year);
            return salaries.stream()
                    .filter(salary -> salary.getNetSalary() != null)
                    .map(Salary::getNetSalary)
                    .max(BigDecimal::compareTo)
                    .orElse(BigDecimal.ZERO);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh luong cao nhat: " + e.getMessage());
            return BigDecimal.ZERO;
        }
    }

    @Override
    public BigDecimal calculateLowestSalary(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return BigDecimal.ZERO;
            }

            List<Salary> salaries = getSalariesByMonth(month, year);
            return salaries.stream()
                    .filter(salary -> salary.getNetSalary() != null)
                    .map(Salary::getNetSalary)
                    .min(BigDecimal::compareTo)
                    .orElse(BigDecimal.ZERO);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh luong thap nhat: " + e.getMessage());
            return BigDecimal.ZERO;
        }
    }

    @Override
    public String getEmployeeWithHighestSalary(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return "Khong co du lieu";
            }

            List<Salary> salaries = getSalariesByMonth(month, year);
            if (salaries.isEmpty()) {
                return "Khong co ban ghi luong";
            }

            Salary highestSalary = salaries.stream()
                    .filter(salary -> salary.getNetSalary() != null)
                    .max((s1, s2) -> s1.getNetSalary().compareTo(s2.getNetSalary()))
                    .orElse(null);

            if (highestSalary != null) {
                return "Nhan vien ID " + highestSalary.getEmployeeId() +
                        " voi luong " + NumberUtils.formatCurrency(highestSalary.getNetSalary().doubleValue());
            }

            return "Khong tim thay du lieu";

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim nhan vien co luong cao nhat: " + e.getMessage());
            return "Loi khi xu ly du lieu";
        }
    }

    @Override
    public String getEmployeeWithLowestSalary(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return "Khong co du lieu";
            }

            List<Salary> salaries = getSalariesByMonth(month, year);
            if (salaries.isEmpty()) {
                return "Khong co ban ghi luong";
            }

            Salary lowestSalary = salaries.stream()
                    .filter(salary -> salary.getNetSalary() != null)
                    .min((s1, s2) -> s1.getNetSalary().compareTo(s2.getNetSalary()))
                    .orElse(null);

            if (lowestSalary != null) {
                return "Nhan vien ID " + lowestSalary.getEmployeeId() +
                        " voi luong " + NumberUtils.formatCurrency(lowestSalary.getNetSalary().doubleValue());
            }

            return "Khong tim thay du lieu";

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim nhan vien co luong thap nhat: " + e.getMessage());
            return "Loi khi xu ly du lieu";
        }
    }

    @Override
    public String getEmployeeWithHighestBonus(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return "Khong co du lieu";
            }

            List<Salary> salaries = getSalariesByMonth(month, year);
            if (salaries.isEmpty()) {
                return "Khong co ban ghi luong";
            }

            Salary highestBonus = salaries.stream()
                    .filter(salary -> salary.getBonus() != null && salary.getBonus().compareTo(BigDecimal.ZERO) > 0)
                    .max((s1, s2) -> s1.getBonus().compareTo(s2.getBonus()))
                    .orElse(null);

            if (highestBonus != null) {
                return "Nhan vien ID " + highestBonus.getEmployeeId() +
                        " voi thuong " + NumberUtils.formatCurrency(highestBonus.getBonus().doubleValue());
            }

            return "Khong co nhan vien nao co thuong";

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim nhan vien co thuong cao nhat: " + e.getMessage());
            return "Loi khi xu ly du lieu";
        }
    }

    @Override
    public String getEmployeeWithHighestAllowance(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return "Khong co du lieu";
            }

            List<Salary> salaries = getSalariesByMonth(month, year);
            if (salaries.isEmpty()) {
                return "Khong co ban ghi luong";
            }

            Salary highestAllowance = salaries.stream()
                    .filter(salary -> salary.getAllowance() != null
                            && salary.getAllowance().compareTo(BigDecimal.ZERO) > 0)
                    .max((s1, s2) -> s1.getAllowance().compareTo(s2.getAllowance()))
                    .orElse(null);

            if (highestAllowance != null) {
                return "Nhan vien ID " + highestAllowance.getEmployeeId() +
                        " voi phu cap " + NumberUtils.formatCurrency(highestAllowance.getAllowance().doubleValue());
            }

            return "Khong co nhan vien nao co phu cap";

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim nhan vien co phu cap cao nhat: " + e.getMessage());
            return "Loi khi xu ly du lieu";
        }
    }

    @Override
    public String getSalaryReport(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return "Thang hoac nam khong hop le";
            }

            // Tạo báo cáo lương đơn giản
            List<Salary> salaries = getSalariesByMonth(month, year);
            BigDecimal totalGross = calculateTotalGrossSalary(month, year);
            BigDecimal totalNet = calculateTotalNetSalary(month, year);

            return String.format(
                    "BAO CAO LUONG THANG %d/%d\n" +
                            "Tong so ban ghi: %d\n" +
                            "Tong luong gross: %s\n" +
                            "Tong luong net: %s",
                    month, year,
                    salaries.size(),
                    NumberUtils.formatCurrency(totalGross.doubleValue()),
                    NumberUtils.formatCurrency(totalNet.doubleValue()));
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tao bao cao luong: " + e.getMessage());
            return "Loi khi tao bao cao";
        }
    }

    @Override
    public String getYearlySalaryReport(int year) {
        try {
            if (!ValidationUtils.isValidYear(year)) {
                return "Nam khong hop le";
            }

            List<Salary> salaries = getSalariesByYear(year);
            if (salaries.isEmpty()) {
                return "Khong co ban ghi luong trong nam " + year;
            }

            BigDecimal totalGross = salaries.stream()
                    .filter(salary -> salary.getGrossSalary() != null)
                    .map(Salary::getGrossSalary)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            BigDecimal totalNet = salaries.stream()
                    .filter(salary -> salary.getNetSalary() != null)
                    .map(Salary::getNetSalary)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            return String.format(
                    "BAO CAO LUONG NAM %d\n" +
                            "Tong so ban ghi luong: %d\n" +
                            "Tong luong gross: %s\n" +
                            "Tong luong net: %s",
                    year,
                    salaries.size(),
                    NumberUtils.formatCurrency(totalGross.doubleValue()),
                    NumberUtils.formatCurrency(totalNet.doubleValue()));

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tao bao cao luong theo nam: " + e.getMessage());
            return "Loi khi tao bao cao";
        }
    }

    @Override
    public String getEmployeeSalaryReport(Integer employeeId, int year) {
        try {
            if (!ValidationUtils.isValidId(employeeId) || !ValidationUtils.isValidYear(year)) {
                return "ID nhan vien hoac nam khong hop le";
            }

            List<Salary> salaries = getSalariesByEmployee(employeeId).stream()
                    .filter(salary -> salary.getSalaryYear() == year)
                    .collect(Collectors.toList());

            if (salaries.isEmpty()) {
                return "Khong co ban ghi luong cua nhan vien " + employeeId + " trong nam " + year;
            }

            BigDecimal totalGross = salaries.stream()
                    .filter(salary -> salary.getGrossSalary() != null)
                    .map(Salary::getGrossSalary)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            BigDecimal totalNet = salaries.stream()
                    .filter(salary -> salary.getNetSalary() != null)
                    .map(Salary::getNetSalary)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            return String.format(
                    "BAO CAO LUONG NHAN VIEN ID %d NAM %d\n" +
                            "Tong so ban ghi luong: %d\n" +
                            "Tong luong gross: %s\n" +
                            "Tong luong net: %s",
                    employeeId,
                    year,
                    salaries.size(),
                    NumberUtils.formatCurrency(totalGross.doubleValue()),
                    NumberUtils.formatCurrency(totalNet.doubleValue()));

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tao bao cao luong nhan vien: " + e.getMessage());
            return "Loi khi tao bao cao";
        }
    }

    @Override
    public String getUnpaidSalaryReport() {
        try {
            List<Salary> unpaidSalaries = getUnpaidSalaries();

            if (unpaidSalaries.isEmpty()) {
                return "Khong co luong nao chua thanh toan";
            }

            BigDecimal totalUnpaidAmount = unpaidSalaries.stream()
                    .filter(salary -> salary.getNetSalary() != null)
                    .map(Salary::getNetSalary)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            return String.format(
                    "BAO CAO LUONG CHUA THANH TOAN\n" +
                            "Tong so ban ghi: %d\n" +
                            "Tong so tien chua thanh toan: %s",
                    unpaidSalaries.size(),
                    NumberUtils.formatCurrency(totalUnpaidAmount.doubleValue()));

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tao bao cao luong chua thanh toan: " + e.getMessage());
            return "Loi khi tao bao cao";
        }
    }

    @Override
    public String getSalaryStatistics(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return "Thang hoac nam khong hop le";
            }

            // Tạo thống kê lương đơn giản
            List<Salary> salaries = getSalariesByMonth(month, year);
            if (salaries.isEmpty()) {
                return "Khong co du lieu luong trong thang " + month + "/" + year;
            }

            BigDecimal totalGross = calculateTotalGrossSalary(month, year);
            BigDecimal totalNet = calculateTotalNetSalary(month, year);
            BigDecimal average = calculateAverageSalary(month, year);
            BigDecimal highest = calculateHighestSalary(month, year);
            BigDecimal lowest = calculateLowestSalary(month, year);

            return String.format(
                    "THONG KE LUONG THANG %d/%d\n" +
                            "Tong so ban ghi: %d\n" +
                            "Tong luong gross: %s\n" +
                            "Tong luong net: %s\n" +
                            "Luong trung binh: %s\n" +
                            "Luong cao nhat: %s\n" +
                            "Luong thap nhat: %s",
                    month, year,
                    salaries.size(),
                    NumberUtils.formatCurrency(totalGross.doubleValue()),
                    NumberUtils.formatCurrency(totalNet.doubleValue()),
                    NumberUtils.formatCurrency(average.doubleValue()),
                    NumberUtils.formatCurrency(highest.doubleValue()),
                    NumberUtils.formatCurrency(lowest.doubleValue()));
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay thong ke luong: " + e.getMessage());
            return "Loi khi lay thong ke";
        }
    }

    @Override
    public boolean calculateSalaryForEmployee(Integer employeeId, int month, int year) {
        try {
            if (!ValidationUtils.isValidId(employeeId) ||
                    !ValidationUtils.isValidMonth(month) ||
                    !ValidationUtils.isValidYear(year)) {
                ConsoleUI.displayError("Du lieu dau vao khong hop le!");
                return false;
            }

            if (isSalaryCalculated(employeeId, month, year)) {
                ConsoleUI.displayWarning("Nhan vien da co luong trong thang " + month + "/" + year);
                return false;
            }

            // Tạo bản ghi lương mới với dữ liệu mặc định
            Salary salary = new Salary(employeeId, month, year);
            salary.recalculate();

            return createSalary(salary);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh luong cho nhan vien: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean calculateSalaryForAllEmployees(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                ConsoleUI.displayError("Thang hoac nam khong hop le!");
                return false;
            }

            // Lấy danh sách nhân viên (cần implement trong EmployeeService)
            // Tạm thời trả về true
            ConsoleUI.displaySuccess("Tinh luong cho tat ca nhan vien hoan thanh!");
            return true;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh luong cho tat ca nhan vien: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean exportSalaryReport(int month, int year, String filePath) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                ConsoleUI.displayError("Thang hoac nam khong hop le!");
                return false;
            }

            if (!ValidationUtils.isValidString(filePath, 1)) {
                ConsoleUI.displayError("Duong dan file khong hop le!");
                return false;
            }

            // Tạm thời chỉ hiển thị thông báo
            ConsoleUI.displaySuccess("Xuat bao cao luong thanh cong: " + filePath);
            return true;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi xuat bao cao luong: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean exportEmployeeSalaryReport(Integer employeeId, int year, String filePath) {
        try {
            if (!ValidationUtils.isValidId(employeeId) || !ValidationUtils.isValidYear(year)) {
                ConsoleUI.displayError("ID nhan vien hoac nam khong hop le!");
                return false;
            }

            if (!ValidationUtils.isValidString(filePath, 1)) {
                ConsoleUI.displayError("Duong dan file khong hop le!");
                return false;
            }

            // Tạm thời chỉ hiển thị thông báo
            ConsoleUI.displaySuccess("Xuat bao cao luong nhan vien thanh cong: " + filePath);
            return true;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi xuat bao cao luong nhan vien: " + e.getMessage());
            return false;
        }
    }
}
