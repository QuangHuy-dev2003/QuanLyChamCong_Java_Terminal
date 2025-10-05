package cli;

import java.time.LocalDate;
import service.AttendanceService;
import service.DepartmentService;
import service.EmployeeService;
import service.SalaryPaymentService;
import service.SalaryService;
import service.ShiftService;
import utils.ConsoleUI;

/**
 * CLI tong hop chuc nang thong ke
 * Gom thong ke nhan su, ca lam, cham cong, luong, thanh toan luong
 */
public class StatisticsCLI {

    private final EmployeeService employeeService;
    private final DepartmentService departmentService;
    private final ShiftService shiftService;
    private final AttendanceService attendanceService;
    private final SalaryService salaryService;
    private final SalaryPaymentService salaryPaymentService;

    public StatisticsCLI(EmployeeService employeeService,
            DepartmentService departmentService,
            ShiftService shiftService,
            AttendanceService attendanceService,
            SalaryService salaryService,
            SalaryPaymentService salaryPaymentService) {
        this.employeeService = employeeService;
        this.departmentService = departmentService;
        this.shiftService = shiftService;
        this.attendanceService = attendanceService;
        this.salaryService = salaryService;
        this.salaryPaymentService = salaryPaymentService;
    }

    public void start() {
        while (true) {
            int c = ConsoleUI.displayMenu(
                    "Thong ke",
                    "Thong ke nhan su",
                    "Thong ke ca lam",
                    "Thong ke cham cong (30 ngay)",
                    "Thong ke luong theo thang",
                    "Thong ke thanh toan (30 ngay)");
            if (c == 0)
                break;
            switch (c) {
                case 1:
                    employeeService.displayEmployeeStatistics();
                    departmentService.displayDepartmentStatistics();
                    break;
                case 2:
                    shiftService.displayShiftStatistics();
                    break;
                case 3:
                    attendanceService.displayAttendanceStatistics();
                    break;
                case 4:
                    Integer m = utils.ConsoleUI.readMonth("Nhap thang");
                    Integer y = utils.ConsoleUI.readYear("Nhap nam");
                    if (m == null || y == null) {
                        ConsoleUI.displayError("Thang/nam khong hop le!");
                        break;
                    }
                    String report = salaryService.getSalaryStatistics(m, y);
                    ConsoleUI.displayMessage(report);
                    break;
                case 5:
                    LocalDate end = LocalDate.now();
                    LocalDate start = end.minusDays(30);
                    String payStats = salaryPaymentService.getPaymentStatistics(start, end);
                    ConsoleUI.displayMessage(payStats);
                    break;
                default:
                    ConsoleUI.displayError("Lua chon khong hop le!");
            }
            ConsoleUI.waitForEnter();
        }
    }
}
