package cli;

import service.AttendanceService;
import service.DepartmentService;
import service.EmployeeService;
import service.SalaryPaymentService;
import service.SalaryService;
import service.ShiftService;
import utils.ConsoleUI;

/**
 * Giao diện CLI gốc cho hệ thống chấm công và tính lương
 * Điều hướng tới các menu chức năng con: Nhân viên, Phòng ban, Ca làm, Chấm
 * công, Lương, Thanh toán lương
 * Yêu cầu: Tất cả System.out phải không dấu; comment chi tiết tiếng Việt có dấu
 */
public class TimekeepingManagementCLI {

    // Các CLI con, được tiêm qua constructor (constructor injection)
    private final EmployeeCLI employeeCLI;
    private final DepartmentCLI departmentCLI;
    private final ShiftCLI shiftCLI;
    private final AttendanceCLI attendanceCLI;
    private final SalaryCLI salaryCLI;
    private final SalaryPaymentCLI salaryPaymentCLI; // Có thể null nếu chưa có implementation
    private final StatisticsCLI statisticsCLI;

    /**
     * Khởi tạo CLI gốc với các service được cung cấp từ bên ngoài
     * Mỗi CLI con sẽ sử dụng đúng interface service tương ứng để gọi method, tránh
     * gọi sai
     */
    public TimekeepingManagementCLI(
            EmployeeService employeeService,
            DepartmentService departmentService,
            ShiftService shiftService,
            AttendanceService attendanceService,
            SalaryService salaryService,
            SalaryPaymentService salaryPaymentService) {

        this.employeeCLI = new EmployeeCLI(employeeService, departmentService, shiftService);
        this.departmentCLI = new DepartmentCLI(departmentService, employeeService);
        this.shiftCLI = new ShiftCLI(shiftService);
        this.attendanceCLI = new AttendanceCLI(attendanceService, employeeService);
        this.salaryCLI = new SalaryCLI(salaryService, employeeService);
        // SalaryPaymentService có thể chưa có implementation → cho phép null
        this.salaryPaymentCLI = salaryPaymentService != null ? new SalaryPaymentCLI(salaryPaymentService, salaryService)
                : null;
        this.statisticsCLI = new StatisticsCLI(employeeService, departmentService, shiftService, attendanceService,
                salaryService, salaryPaymentService);
    }

    /**
     * Hiển thị menu gốc và điều hướng lựa chọn của người dùng
     */
    public void start() {
        ConsoleUI.displayHeader("HE THONG QUAN LY CHAM CONG VA TINH LUONG");

        while (true) {
            int choice = ConsoleUI.displayMenu(
                    "Menu chinh",
                    "Quan ly nhan vien",
                    "Quan ly phong ban",
                    "Quan ly ca lam viec",
                    "Quan ly cham cong",
                    "Quan ly luong"
                            + (salaryPaymentCLI != null ? "" : " (khong co thanh toan luong)"),
                    (salaryPaymentCLI != null ? "Quan ly thanh toan luong" : ""),
                    "Thong ke");

            // Lưu ý: Nếu salaryPaymentCLI == null, menu sẽ có ít hơn 6 mục. Ta xử lý động
            // theo số mục thực tế.
            if (choice == 0) {
                ConsoleUI.displayMessage("Tam biet!");
                break;
            }

            // Xác định số lượng mục menu thực tế
            boolean hasSalaryPayment = salaryPaymentCLI != null;
            switch (choice) {
                case 1:
                    employeeCLI.start();
                    break;
                case 2:
                    departmentCLI.start();
                    break;
                case 3:
                    shiftCLI.start();
                    break;
                case 4:
                    attendanceCLI.start();
                    break;
                case 5:
                    salaryCLI.start();
                    break;
                case 6:
                    if (hasSalaryPayment) {
                        salaryPaymentCLI.start();
                    } else {
                        ConsoleUI.displayWarning("Chuc nang chua san sang!");
                        ConsoleUI.waitForEnter();
                    }
                    break;
                case 7:
                    statisticsCLI.start();
                    break;
                default:
                    ConsoleUI.displayError("Lua chon khong hop le!");
            }
        }
    }
}
