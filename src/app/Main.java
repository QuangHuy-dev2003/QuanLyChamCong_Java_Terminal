package app;

import cli.TimekeepingManagementCLI;
import service.AttendanceService;
import service.DepartmentService;
import service.EmployeeService;
import service.SalaryPaymentService;
import service.SalaryService;
import service.ShiftService;
import service.impl.AttendanceServiceImpl;
import service.impl.DepartmentServiceImpl;
import service.impl.EmployeeServiceImpl;
import service.impl.SalaryServiceImpl;
import service.impl.SalaryPaymentServiceImpl;
import service.impl.ShiftServiceImpl;

/**
 * 1
 * Điểm vào chương trình: khởi tạo các service impl và chạy menu CLI gốc
 */
public class Main {
    public static void main(String[] args) {
        // Khoi tao cac service implementation
        EmployeeService employeeService = new EmployeeServiceImpl();
        DepartmentService departmentService = new DepartmentServiceImpl();
        ShiftService shiftService = new ShiftServiceImpl();
        AttendanceService attendanceService = new AttendanceServiceImpl();
        SalaryService salaryService = new SalaryServiceImpl();
        SalaryPaymentService salaryPaymentService = new SalaryPaymentServiceImpl();
        // Khoi tao menu goc
        TimekeepingManagementCLI root = new TimekeepingManagementCLI(
                employeeService,
                departmentService,
                shiftService,
                attendanceService,
                salaryService,
                salaryPaymentService);

        // Chay chuong trinh
        root.start();
    }
}
