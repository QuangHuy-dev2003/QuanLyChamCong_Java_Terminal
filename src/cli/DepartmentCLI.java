package cli;

import java.util.List;
import model.Department;
import model.Employee;
import service.DepartmentService;
import service.EmployeeService;
import utils.ConsoleUI;

/**
 * CLI cho chức năng Quản lý Phòng ban
 */
public class DepartmentCLI {

    private final DepartmentService departmentService; // Inject
    private final EmployeeService employeeService; // De hien danh sach nhan vien khi chon truong phong

    public DepartmentCLI(DepartmentService departmentService, EmployeeService employeeService) {
        this.departmentService = departmentService;
        this.employeeService = employeeService;
    }

    public void start() {
        while (true) {
            int c = ConsoleUI.displayMenu(
                    "Quan ly phong ban",
                    "Them phong ban",
                    "Cap nhat phong ban",
                    "Xoa phong ban",
                    "Tim theo ID",
                    "Danh sach tat ca",
                    "Tim theo ten",
                    "Cap nhat truong phong");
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
                    searchByName();
                    break;
                case 7:
                    updateManager();
                    break;
                default:
                    ConsoleUI.displayError("Lua chon khong hop le!");
            }
            ConsoleUI.waitForEnter();
        }
    }

    private void create() {
        // Hien danh sach phong ban hien co de tham chieu
        departmentService.displayDepartmentList(departmentService.getAllDepartments());
        String name = ConsoleUI.readRequiredName("Nhap ten phong ban");
        String desc = ConsoleUI.readString("Nhap mo ta (bo trong neu khong co)");
        Department d = new Department();
        d.setName(name);
        d.setDescription(desc);
        boolean ok = departmentService.createDepartment(d);
        if (ok) {
            ConsoleUI.displaySuccess("Da them phong ban!");
            Department saved = departmentService.getDepartmentByName(name);
            if (saved != null)
                departmentService.displayDepartmentInfo(saved);
        }
    }

    private void update() {
        // Hien danh sach phong ban de chon
        departmentService.displayDepartmentList(departmentService.getAllDepartments());
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID phong ban", "ID phong ban");
        Department d = departmentService.getDepartmentById(id);
        if (d == null) {
            ConsoleUI.displayWarning("Khong tim thay!");
            return;
        }
        String name = ConsoleUI.readName("Nhap ten moi (bo trong neu giu nguyen)");
        String desc = ConsoleUI.readString("Nhap mo ta moi (bo trong neu giu nguyen)");
        if (!name.isEmpty())
            d.setName(name);
        if (!desc.isEmpty())
            d.setDescription(desc);
        boolean ok = departmentService.updateDepartment(d);
        if (ok) {
            ConsoleUI.displaySuccess("Da cap nhat phong ban!");
            Department refreshed = departmentService.getDepartmentById(d.getId());
            if (refreshed != null)
                departmentService.displayDepartmentInfo(refreshed);
        }
    }

    private void deleteById() {
        // Hien danh sach phong ban truoc khi xoa
        departmentService.displayDepartmentList(departmentService.getAllDepartments());
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID phong ban", "ID phong ban");
        // Kiem tra co the xoa khong
        if (!departmentService.canDeleteDepartment(id)) {
            ConsoleUI.displayWarning("Phong ban dang co nhan vien, khong the xoa!");
            return;
        }
        boolean ok = departmentService.deleteDepartment(id);
        if (ok)
            ConsoleUI.displaySuccess("Da xoa phong ban!");
    }

    private void getById() {
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID phong ban", "ID phong ban");
        Department d = departmentService.getDepartmentById(id);
        if (d == null) {
            ConsoleUI.displayWarning("Khong tim thay!");
            return;
        }
        departmentService.displayDepartmentInfo(d);
    }

    private void listAll() {
        List<Department> list = departmentService.getAllDepartments();
        departmentService.displayDepartmentList(list);
    }

    private void searchByName() {
        String name = ConsoleUI.readRequiredName("Nhap ten can tim");
        List<Department> list = departmentService.searchDepartmentsByName(name);
        departmentService.displayDepartmentList(list);
    }

    private void updateManager() {
        // Buoc 1: chon phong ban
        departmentService.displayDepartmentList(departmentService.getAllDepartments());
        Integer deptId = ConsoleUI.readPositiveInteger("Nhap ID phong ban", "ID phong ban");

        // Buoc 2: chon thao tac - gan moi hoac xoa truong phong hien tai
        boolean remove = ConsoleUI.readYesNo("Ban co muon xoa truong phong hien tai?");
        if (remove) {
            boolean removed = departmentService.removeManager(deptId);
            if (removed) {
                ConsoleUI.displaySuccess("Da xoa truong phong!");
                Department d = departmentService.getDepartmentById(deptId);
                if (d != null)
                    departmentService.displayDepartmentInfo(d);
            }
            return;
        }

        // Buoc 3: gan truong phong moi - chi hien thi nhan vien thuoc phong ban
        List<Employee> deptEmployees = employeeService.getEmployeesByDepartment(deptId);
        if (deptEmployees == null || deptEmployees.isEmpty()) {
            ConsoleUI.displayWarning("Phong ban chua co nhan vien de chon lam truong phong!");
            return;
        }
        employeeService.displayEmployeeList(deptEmployees);
        Integer managerId = ConsoleUI.readPositiveInteger("Nhap ID nhan vien lam truong phong", "ID nhan vien");

        // Kiem tra hop le: nhan vien phai thuoc phong ban
        Employee emp = employeeService.getEmployeeById(managerId);
        if (emp == null || emp.getDepartmentId() == null || !emp.getDepartmentId().equals(deptId)) {
            ConsoleUI.displayError("Nhan vien khong thuoc phong ban nay!");
            return;
        }

        boolean ok = departmentService.updateManager(deptId, managerId);
        if (ok) {
            ConsoleUI.displaySuccess("Da cap nhat truong phong!");
            Department d = departmentService.getDepartmentById(deptId);
            if (d != null)
                departmentService.displayDepartmentInfo(d);
        }
    }
}
