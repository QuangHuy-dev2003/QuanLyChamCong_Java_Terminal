package cli;

import java.time.LocalDate;
import java.util.List;
import model.Department;
import model.Employee;
import model.Shift;
import service.DepartmentService;
import service.EmployeeService;
import service.ShiftService;
import utils.ConsoleUI;
import utils.Positions;

/**
 * CLI cho chức năng Quản lý Nhân viên
 * Gọi đúng các phương thức trong EmployeeService để tránh sai lệch
 */
public class EmployeeCLI {

    private final EmployeeService employeeService; // Inject qua constructor
    private final DepartmentService departmentService; // De hien danh sach phong ban
    private final ShiftService shiftService; // De hien danh sach ca lam viec

    public EmployeeCLI(EmployeeService employeeService, DepartmentService departmentService,
            ShiftService shiftService) {
        this.employeeService = employeeService;
        this.departmentService = departmentService;
        this.shiftService = shiftService;
    }

    /**
     * Vòng lặp menu chính cho Nhân viên
     */
    public void start() {
        while (true) {
            int choice = ConsoleUI.displayMenu(
                    "Quan ly nhan vien",
                    "Them nhan vien",
                    "Cap nhat nhan vien",
                    "Xoa nhan vien",
                    "Tim theo ID",
                    "Danh sach tat ca",
                    "Tim theo ten");

            if (choice == 0) {
                break;
            }

            switch (choice) {
                case 1:
                    createEmployee();
                    break;
                case 2:
                    updateEmployee();
                    break;
                case 3:
                    deleteEmployee();
                    break;
                case 4:
                    getById();
                    break;
                case 5:
                    listAll();
                    break;
                case 6:
                    searchByName();
                    break;
                default:
                    ConsoleUI.displayError("Lua chon khong hop le!");
            }

            ConsoleUI.waitForEnter();
        }
    }

    /**
     * Thu thập dữ liệu và gọi EmployeeService.createEmployee
     */
    private void createEmployee() {
        ConsoleUI.displayHeader("Them nhan vien");

        // Hien thi danh sach phong ban va ca lam viec de nguoi dung chon dung ID
        List<Department> departments = departmentService.getAllDepartments();
        departmentService.displayDepartmentList(departments);
        List<Shift> shifts = shiftService.getAllShifts();
        shiftService.displayShiftList(shifts);

        String code = ConsoleUI.readRequiredEmployeeCode("Nhap ma nhan vien (VD: NV1234)");
        String name;
        do {
            name = ConsoleUI.readRequiredName("Nhap ho ten");
            if (name.trim().length() < 5) {
                ConsoleUI.displayError("Ho ten phai tu 5 ky tu tro len!");
            }
        } while (name.trim().length() < 5);
        String email = ConsoleUI.readEmail("Nhap email (bo trong neu khong co)");
        String phone = ConsoleUI.readPhone("Nhap so dien thoai (bo trong neu khong co)");
        String address = ConsoleUI.readString("Nhap dia chi (bo trong neu khong co)");
        // Ngay sinh (optional) nhung neu nhap thi phai khong o tuong lai
        LocalDate dob;
        do {
            dob = ConsoleUI.readDate("Nhap ngay sinh");
            if (dob != null && dob.isAfter(LocalDate.now())) {
                ConsoleUI.displayError("Ngay sinh khong duoc o tuong lai!");
            }
        } while (dob != null && dob.isAfter(LocalDate.now()));
        // Bat buoc nhap ngay vao lam va khong duoc trong tuong lai
        LocalDate hireDate;
        do {
            hireDate = ConsoleUI.readDate("Nhap ngay vao lam");
            if (hireDate == null || hireDate.isAfter(LocalDate.now())) {
                ConsoleUI.displayError("Ngay vao lam khong hop le!");
            }
        } while (hireDate == null || hireDate.isAfter(LocalDate.now()));
        // Goi y danh sach chuc vu hien co (thu thap tu du lieu hien tai)
        List<Employee> existingEmps = employeeService.getAllEmployees();
        java.util.Set<String> positions = new java.util.TreeSet<>();
        for (Employee e : existingEmps) {
            if (e != null && e.getPosition() != null && !e.getPosition().trim().isEmpty()) {
                positions.add(e.getPosition().trim());
            }
        }
        // Hien bang chuc vu co dinh (ID - Ten) de chon nhanh
        ConsoleUI.displayTable(Positions.getHeaders(), Positions.getRows());
        Integer positionId = ConsoleUI.readInteger("Nhap ID chuc vu (bo trong neu khong co)");
        String position = null;
        if (positionId != null) {
            String posName = Positions.getNameById(positionId);
            if (posName == null) {
                ConsoleUI.displayWarning("ID chuc vu khong hop le, bo qua!");
            } else {
                position = posName;
            }
        }
        Integer departmentId = ConsoleUI.readPositiveInteger("Nhap ID phong ban", "ID phong ban");
        Integer shiftId = ConsoleUI.readPositiveInteger("Nhap ID ca lam viec", "ID ca lam viec");

        Employee emp = new Employee();
        emp.setEmployeeCode(code);
        emp.setFullName(name);
        emp.setEmail(email != null && !email.isEmpty() ? email : null);
        emp.setPhone(phone != null && !phone.isEmpty() ? phone : null);
        emp.setAddress(address != null && !address.isEmpty() ? address : null);
        emp.setDateOfBirth(dob);
        emp.setHireDate(hireDate);
        // Truong chuc vu neu bo trong thi de null de khong vi pham validate isValid()
        emp.setPosition(position != null && !position.trim().isEmpty() ? position : null);
        emp.setDepartmentId(departmentId);
        emp.setShiftId(shiftId);
        // Luong co ban khong nhap luc tao moi; su dung luong theo gio cua ca lam viec
        // Employee() da dat baseSalary = 0 mac dinh

        boolean ok = employeeService.createEmployee(emp);
        if (ok) {
            // Sau khi tao, fetch lai de hien thi ID (co the tim theo code duy nhat)
            Employee saved = employeeService.getEmployeeByCode(code);
            if (saved != null) {
                employeeService.displayEmployeeInfo(saved);
            } else {
                ConsoleUI.displaySuccess("Da them nhan vien!");
            }
        } else {
            // Goi y ly do that bai de nguoi dung biet cach sua nhanh
            ConsoleUI.displayWarning(
                    "Tao that bai. Vui long kiem tra: Ten >= 5 ky tu, ngay vao lam khong o tuong lai, ID phong ban/ca > 0.");
        }
    }

    /**
     * Cập nhật thông tin nhân viên (gọi EmployeeService.updateEmployee)
     */
    private void updateEmployee() {
        ConsoleUI.displayHeader("Cap nhat nhan vien");
        // Hien danh sach nhan vien de chon ID
        List<Employee> all = employeeService.getAllEmployees();
        employeeService.displayEmployeeList(all);
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID nhan vien", "ID nhan vien");

        Employee existing = employeeService.getEmployeeById(id);
        if (existing == null) {
            ConsoleUI.displayError("Khong tim thay nhan vien!");
            return;
        }

        String name;
        while (true) {
            name = ConsoleUI.readName("Nhap ho ten moi (bo trong neu giu nguyen)");
            if (name.isEmpty() || name.trim().length() >= 5)
                break;
            ConsoleUI.displayError("Ho ten phai tu 5 ky tu tro len!");
        }
        String email = ConsoleUI.readEmail("Nhap email moi (bo trong neu giu nguyen)");
        String phone = ConsoleUI.readPhone("Nhap so dien thoai moi (bo trong neu giu nguyen)");
        String address = ConsoleUI.readString("Nhap dia chi moi (bo trong neu giu nguyen)");
        // Goi y chuc vu hien co truoc khi nhap
        List<Employee> existingAll = employeeService.getAllEmployees();
        java.util.Set<String> positionsAll = new java.util.TreeSet<>();
        for (Employee e : existingAll) {
            if (e != null && e.getPosition() != null && !e.getPosition().trim().isEmpty()) {
                positionsAll.add(e.getPosition().trim());
            }
        }
        ConsoleUI.displayTable(Positions.getHeaders(), Positions.getRows());
        Integer positionId = ConsoleUI.readInteger("Nhap ID chuc vu moi (bo trong neu giu nguyen)");
        String position = null;
        if (positionId != null) {
            String posName = Positions.getNameById(positionId);
            if (posName == null) {
                ConsoleUI.displayWarning("ID chuc vu khong hop le, bo qua cap nhat!");
            } else {
                position = posName;
            }
        }

        // Cho phep cap nhat phong ban/ca lam viec
        departmentService.displayDepartmentList(departmentService.getAllDepartments());
        Integer newDeptId = ConsoleUI.readInteger("Nhap ID phong ban moi (bo trong neu giu nguyen)");
        shiftService.displayShiftList(shiftService.getAllShifts());
        Integer newShiftId = ConsoleUI.readInteger("Nhap ID ca lam viec moi (bo trong neu giu nguyen)");

        if (!name.isEmpty()) {
            if (name.trim().length() < 5) {
                ConsoleUI.displayError("Ho ten phai tu 5 ky tu tro len! Bo qua cap nhat ten.");
            } else {
                existing.setFullName(name);
            }
        }
        if (!email.isEmpty())
            existing.setEmail(email);
        if (!phone.isEmpty())
            existing.setPhone(phone);
        if (!address.isEmpty())
            existing.setAddress(address);
        if (position != null && !position.trim().isEmpty())
            existing.setPosition(position);
        if (newDeptId != null)
            existing.setDepartmentId(newDeptId);
        if (newShiftId != null)
            existing.setShiftId(newShiftId);

        boolean ok = employeeService.updateEmployee(existing);
        if (ok) {
            ConsoleUI.displaySuccess("Da cap nhat nhan vien!");
        }
    }

    /**
     * Xóa nhân viên theo ID
     */
    private void deleteEmployee() {
        ConsoleUI.displayHeader("Xoa nhan vien");
        // Hien danh sach nhan vien de chon ID xoa
        List<Employee> all = employeeService.getAllEmployees();
        employeeService.displayEmployeeList(all);
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID nhan vien", "ID nhan vien");
        boolean ok = employeeService.deleteEmployee(id);
        if (ok) {
            ConsoleUI.displaySuccess("Da xoa nhan vien!");
        }
    }

    /**
     * Lấy nhân viên theo ID và hiển thị bằng service
     */
    private void getById() {
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID nhan vien", "ID nhan vien");
        Employee emp = employeeService.getEmployeeById(id);
        if (emp == null) {
            ConsoleUI.displayWarning("Khong tim thay nhan vien!");
            return;
        }
        employeeService.displayEmployeeInfo(emp);
    }

    /**
     * Liệt kê tất cả nhân viên
     */
    private void listAll() {
        List<Employee> list = employeeService.getAllEmployees();
        employeeService.displayEmployeeList(list);
    }

    /**
     * Tìm kiếm nhân viên theo tên (partial)
     */
    private void searchByName() {
        String name = ConsoleUI.readRequiredName("Nhap ten can tim");
        List<Employee> list = employeeService.searchEmployeesByName(name);
        employeeService.displayEmployeeList(list);
    }

    // Khong ho tro cap nhat luong co ban tai day vi he thong tinh theo ca lam viec
}
