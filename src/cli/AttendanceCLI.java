package cli;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import model.Attendance;
import model.Employee;
import service.AttendanceService;
import service.EmployeeService;
import utils.ConsoleUI;

/**
 * CLI cho chức năng Quản lý Chấm công
 */
public class AttendanceCLI {

    private final AttendanceService attendanceService; // Inject
    private final EmployeeService employeeService; // De hien danh sach nhan vien

    public AttendanceCLI(AttendanceService attendanceService, EmployeeService employeeService) {
        this.attendanceService = attendanceService;
        this.employeeService = employeeService;
    }

    public void start() {
        while (true) {
            int c = ConsoleUI.displayMenu(
                    "Quan ly cham cong",
                    "Tao cham cong",
                    "Cap nhat cham cong",
                    "Xoa cham cong",
                    "Tim theo ID",
                    "Danh sach tat ca",
                    "Cham cong vao",
                    "Cham cong ra");
            if (c == 0)
                break;
            switch (c) {
                case 1:
                    create();
                    break;
                case 2:
                    update();
                    break;
                case 3:
                    deleteById();
                    break;
                case 4:
                    getById();
                    break;
                case 5:
                    listAll();
                    break;
                case 6:
                    updateCheckIn();
                    break;
                case 7:
                    updateCheckOut();
                    break;
                default:
                    ConsoleUI.displayError("Lua chon khong hop le!");
            }
            ConsoleUI.waitForEnter();
        }
    }

    private void create() {
        // Hien danh sach nhan vien de chon
        List<Employee> emps = employeeService.getAllEmployees();
        employeeService.displayEmployeeList(emps);
        Integer empId = ConsoleUI.readPositiveInteger("Nhap ID nhan vien", "ID nhan vien");
        LocalDate date = ConsoleUI.readDate("Nhap ngay cham cong");
        Attendance a = new Attendance(empId, date);
        boolean ok = attendanceService.createAttendance(a);
        if (ok) {
            ConsoleUI.displaySuccess("Da tao cham cong!");
            attendanceService.displayAttendanceInfo(a);
        }
    }

    private void update() {
        // Hien danh sach cham cong de chon
        attendanceService.displayAttendanceList(attendanceService.getAllAttendances());
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID cham cong", "ID cham cong");
        Attendance a = attendanceService.getAttendanceById(id);
        if (a == null) {
            ConsoleUI.displayWarning("Khong tim thay!");
            return;
        }
        // Nhap gio voi validate: in<out, break trong khoang lam viec
        LocalTime in;
        LocalTime out;
        while (true) {
            in = ConsoleUI.readTime("Nhap gio vao (bo trong neu khong doi)");
            out = ConsoleUI.readTime("Nhap gio ra (bo trong neu khong doi)");
            LocalTime curIn = (in != null) ? in : a.getCheckInTime();
            LocalTime curOut = (out != null) ? out : a.getCheckOutTime();
            if (curIn != null && curOut != null && curOut.isBefore(curIn)) {
                ConsoleUI.displayError("Gio ra phai sau gio vao!");
                continue;
            }
            break;
        }
        LocalTime bStart;
        LocalTime bEnd;
        while (true) {
            bStart = ConsoleUI.readTime("Nhap gio bat dau nghi (bo trong neu khong doi)");
            bEnd = ConsoleUI.readTime("Nhap gio ket thuc nghi (bo trong neu khong doi)");
            LocalTime curIn = (in != null) ? in : a.getCheckInTime();
            LocalTime curOut = (out != null) ? out : a.getCheckOutTime();
            LocalTime curBStart = (bStart != null) ? bStart : a.getBreakStart();
            LocalTime curBEnd = (bEnd != null) ? bEnd : a.getBreakEnd();
            if (curBStart != null && curBEnd != null) {
                if (curOut != null && (curBEnd.isBefore(curBStart) || curBStart.isBefore(curIn)
                        || curBEnd.isAfter(curOut))) {
                    ConsoleUI.displayError("Khoang nghi phai nam trong khoang lam viec va ket thuc sau bat dau!");
                    continue;
                }
            }
            break;
        }
        if (in != null)
            a.setCheckInTime(in);
        if (out != null)
            a.setCheckOutTime(out);
        if (bStart != null)
            a.setBreakStart(bStart);
        if (bEnd != null)
            a.setBreakEnd(bEnd);
        boolean ok = attendanceService.updateAttendance(a);
        if (ok) {
            ConsoleUI.displaySuccess("Da cap nhat cham cong!");
            attendanceService.displayAttendanceInfo(a);
        }
    }

    private void deleteById() {
        attendanceService.displayAttendanceList(attendanceService.getAllAttendances());
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID cham cong", "ID cham cong");
        boolean ok = attendanceService.deleteAttendance(id);
        if (ok)
            ConsoleUI.displaySuccess("Da xoa cham cong!");
    }

    private void getById() {
        attendanceService.displayAttendanceList(attendanceService.getAllAttendances());
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID cham cong", "ID cham cong");
        Attendance a = attendanceService.getAttendanceById(id);
        if (a == null) {
            ConsoleUI.displayWarning("Khong tim thay!");
            return;
        }
        attendanceService.displayAttendanceInfo(a);
    }

    private void listAll() {
        List<Attendance> list = attendanceService.getAllAttendances();
        attendanceService.displayAttendanceList(list);
    }

    private void updateCheckIn() {
        attendanceService.displayAttendanceList(attendanceService.getAllAttendances());
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID cham cong", "ID cham cong");
        LocalTime in = ConsoleUI.readTime("Nhap gio vao moi");
        boolean ok = attendanceService.updateCheckInTime(id, in);
        if (ok) {
            ConsoleUI.displaySuccess("Da cap nhat gio vao!");
            Attendance a = attendanceService.getAttendanceById(id);
            if (a != null)
                attendanceService.displayAttendanceInfo(a);
        }
    }

    private void updateCheckOut() {
        attendanceService.displayAttendanceList(attendanceService.getAllAttendances());
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID cham cong", "ID cham cong");
        LocalTime out = ConsoleUI.readTime("Nhap gio ra moi");
        boolean ok = attendanceService.updateCheckOutTime(id, out);
        if (ok) {
            ConsoleUI.displaySuccess("Da cap nhat gio ra!");
            Attendance a = attendanceService.getAttendanceById(id);
            if (a != null)
                attendanceService.displayAttendanceInfo(a);
        }
    }
}
