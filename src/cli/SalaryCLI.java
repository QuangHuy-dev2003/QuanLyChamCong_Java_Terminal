package cli;

import java.math.BigDecimal;
import java.util.List;
import model.Employee;
import model.Salary;
import service.EmployeeService;
import service.SalaryService;
import utils.ConsoleUI;

/**
 * CLI cho chức năng Quản lý Lương
 */
public class SalaryCLI {

    private final SalaryService salaryService; // Inject
    private final EmployeeService employeeService; // De hien danh sach nhan vien khi can

    public SalaryCLI(SalaryService salaryService, EmployeeService employeeService) {
        this.salaryService = salaryService;
        this.employeeService = employeeService;
    }

    public void start() {
        while (true) {
            int c = ConsoleUI.displayMenu(
                    "Quan ly luong",
                    "Tinh luong toan bo thang",
                    "Tinh luong theo nhan vien",
                    "Danh sach tat ca",
                    "Tim theo thang/nam",
                    "Cap nhat phu cap",
                    "Cap nhat thuong",
                    "Cap nhat khau tru");
            if (c == 0)
                break;
            switch (c) {
                case 1:
                    calcAll();
                    break;
                case 2:
                    calcForEmployee();
                    break;
                case 3:
                    listAll();
                    break;
                case 4:
                    listByMonthYear();
                    break;
                case 5:
                    updateAllowance();
                    break;
                case 6:
                    updateBonus();
                    break;
                case 7:
                    updateDeduction();
                    break;
                default:
                    ConsoleUI.displayError("Lua chon khong hop le!");
            }
            ConsoleUI.waitForEnter();
        }
    }

    private void calcAll() {
        Integer month = ConsoleUI.readMonth("Nhap thang");
        Integer year = ConsoleUI.readYear("Nhap nam");
        if (month == null || year == null) {
            ConsoleUI.displayError("Thang/nam khong hop le!");
            return;
        }
        boolean ok = salaryService.calculateSalaryForAllEmployees(month, year);
        if (ok) {
            ConsoleUI.displaySuccess("Da tinh luong cho tat ca nhan vien!");
            // Hien bang luong thang vua tinh
            salaryService.displaySalaryList(salaryService.getSalariesByMonth(month, year));
        }
    }

    private void calcForEmployee() {
        // Hien danh sach nhan vien truoc khi chon
        List<Employee> emps = employeeService.getAllEmployees();
        employeeService.displayEmployeeList(emps);
        Integer employeeId = ConsoleUI.readPositiveInteger("Nhap ID nhan vien", "ID nhan vien");
        Integer month = ConsoleUI.readMonth("Nhap thang");
        Integer year = ConsoleUI.readYear("Nhap nam");
        if (month == null || year == null) {
            ConsoleUI.displayError("Thang/nam khong hop le!");
            return;
        }
        boolean ok = salaryService.calculateSalaryForEmployee(employeeId, month, year);
        if (ok) {
            ConsoleUI.displaySuccess("Da tinh luong cho nhan vien!");
            // Hien bang luong thang vua tinh
            salaryService.displaySalaryList(salaryService.getSalariesByMonth(month, year));
        }
    }

    private void listAll() {
        List<Salary> list = salaryService.getAllSalaries();
        salaryService.displaySalaryList(list);
    }

    private void listByMonthYear() {
        Integer month = ConsoleUI.readMonth("Nhap thang");
        Integer year = ConsoleUI.readYear("Nhap nam");
        if (month == null || year == null) {
            ConsoleUI.displayError("Thang/nam khong hop le!");
            return;
        }
        List<Salary> list = salaryService.getSalariesByMonth(month, year);
        salaryService.displaySalaryList(list);
    }

    private void updateAllowance() {
        // Hien danh sach luong de chon ID
        salaryService.displaySalaryList(salaryService.getAllSalaries());
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID luong", "ID luong");
        BigDecimal val = ConsoleUI.readPositiveBigDecimal("Nhap phu cap", "Phu cap");
        boolean ok = salaryService.updateAllowance(id, val);
        if (ok) {
            ConsoleUI.displaySuccess("Da cap nhat phu cap!");
            // Hien lai bang luong thang/nam neu can, o day hien toan bo
            salaryService.displaySalaryList(salaryService.getAllSalaries());
        }
    }

    private void updateBonus() {
        salaryService.displaySalaryList(salaryService.getAllSalaries());
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID luong", "ID luong");
        BigDecimal val = ConsoleUI.readPositiveBigDecimal("Nhap thuong", "Thuong");
        boolean ok = salaryService.updateBonus(id, val);
        if (ok) {
            ConsoleUI.displaySuccess("Da cap nhat thuong!");
            salaryService.displaySalaryList(salaryService.getAllSalaries());
        }
    }

    private void updateDeduction() {
        salaryService.displaySalaryList(salaryService.getAllSalaries());
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID luong", "ID luong");
        BigDecimal val = ConsoleUI.readPositiveBigDecimal("Nhap khau tru", "Khau tru");
        boolean ok = salaryService.updateDeduction(id, val);
        if (ok) {
            ConsoleUI.displaySuccess("Da cap nhat khau tru!");
            salaryService.displaySalaryList(salaryService.getAllSalaries());
        }
    }
}
