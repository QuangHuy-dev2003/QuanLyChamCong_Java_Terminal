package service.impl;

import java.util.List;
import java.util.stream.Collectors;
import dao.impl.DepartmentDAOImpl;
import model.Department;
import service.DepartmentService;
import utils.ConsoleUI;
import utils.ValidationUtils;

/**
 * Implementation của DepartmentService
 * Cung cấp các phương thức business logic cho quản lý phòng ban
 */
public class DepartmentServiceImpl implements DepartmentService {

    private DepartmentDAOImpl departmentDAO;

    /**
     * Constructor - khởi tạo DAO
     */
    public DepartmentServiceImpl() {
        this.departmentDAO = new DepartmentDAOImpl();
    }

    @Override
    public boolean createDepartment(Department department) {
        try {
            // Kiểm tra dữ liệu đầu vào
            if (department == null) {
                ConsoleUI.displayError("Phong ban khong duoc rong!");
                return false;
            }

            // Validate dữ liệu
            if (!department.isValid()) {
                ConsoleUI.displayError("Du lieu phong ban khong hop le!");
                return false;
            }

            // Kiểm tra tên phòng ban đã tồn tại chưa
            if (isNameExists(department.getName(), null)) {
                ConsoleUI.displayError("Ten phong ban da ton tai!");
                return false;
            }

            // Chuẩn hóa dữ liệu
            department.setName(ValidationUtils.trimString(department.getName()));
            if (department.getDescription() != null) {
                department.setDescription(ValidationUtils.trimString(department.getDescription()));
            }

            // Tạo phòng ban
            boolean result = departmentDAO.create(department);
            if (result) {
                ConsoleUI.displaySuccess("Tao phong ban thanh cong!");
                displayDepartmentInfo(department);
            } else {
                ConsoleUI.displayError("Tao phong ban that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tao phong ban: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateDepartment(Department department) {
        try {
            // Kiểm tra dữ liệu đầu vào
            if (department == null) {
                ConsoleUI.displayError("Phong ban khong duoc rong!");
                return false;
            }

            if (!ValidationUtils.isValidId(department.getId())) {
                ConsoleUI.displayError("ID phong ban khong hop le!");
                return false;
            }

            // Validate dữ liệu
            if (!department.isValid()) {
                ConsoleUI.displayError("Du lieu phong ban khong hop le!");
                return false;
            }

            // Kiểm tra phòng ban có tồn tại không
            Department existingDepartment = departmentDAO.findById(department.getId());
            if (existingDepartment == null) {
                ConsoleUI.displayError("Phong ban khong ton tai!");
                return false;
            }

            // Kiểm tra tên phòng ban đã tồn tại chưa (trừ phòng ban hiện tại)
            if (isNameExists(department.getName(), department.getId())) {
                ConsoleUI.displayError("Ten phong ban da ton tai!");
                return false;
            }

            // Chuẩn hóa dữ liệu
            department.setName(ValidationUtils.trimString(department.getName()));
            if (department.getDescription() != null) {
                department.setDescription(ValidationUtils.trimString(department.getDescription()));
            }

            // Cập nhật phòng ban
            boolean result = departmentDAO.update(department);
            if (result) {
                ConsoleUI.displaySuccess("Cap nhat phong ban thanh cong!");
                displayDepartmentInfo(department);
            } else {
                ConsoleUI.displayError("Cap nhat phong ban that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat phong ban: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteDepartment(Integer departmentId) {
        try {
            // Kiểm tra ID
            if (!ValidationUtils.isValidId(departmentId)) {
                ConsoleUI.displayError("ID phong ban khong hop le!");
                return false;
            }

            // Kiểm tra phòng ban có tồn tại không
            Department department = departmentDAO.findById(departmentId);
            if (department == null) {
                ConsoleUI.displayError("Phong ban khong ton tai!");
                return false;
            }

            // Kiểm tra có thể xóa không
            if (!canDeleteDepartment(departmentId)) {
                ConsoleUI.displayError("Khong the xoa phong ban co nhan vien!");
                return false;
            }

            // Xóa phòng ban
            boolean result = departmentDAO.deleteById(departmentId);
            if (result) {
                ConsoleUI.displaySuccess("Xoa phong ban thanh cong!");
            } else {
                ConsoleUI.displayError("Xoa phong ban that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi xoa phong ban: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Department getDepartmentById(Integer id) {
        try {
            if (!ValidationUtils.isValidId(id)) {
                return null;
            }
            return departmentDAO.findById(id);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay phong ban: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Department> getAllDepartments() {
        try {
            return departmentDAO.findAll();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay danh sach phong ban: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public Department getDepartmentByName(String name) {
        try {
            if (ValidationUtils.isEmpty(name)) {
                return null;
            }
            return departmentDAO.findByName(ValidationUtils.trimString(name));
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim phong ban theo ten: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Department> searchDepartmentsByName(String name) {
        try {
            if (ValidationUtils.isEmpty(name)) {
                return getAllDepartments();
            }
            String searchName = ValidationUtils.normalizeString(name);
            return getAllDepartments().stream()
                    .filter(dept -> ValidationUtils.normalizeString(dept.getName()).contains(searchName))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim kiem phong ban: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Department> getDepartmentsWithManager() {
        try {
            return departmentDAO.findDepartmentsWithManager();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay phong ban co quan ly: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Department> getDepartmentsWithoutManager() {
        try {
            return departmentDAO.findDepartmentsWithoutManager();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay phong ban chua co quan ly: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public boolean updateManager(Integer departmentId, Integer managerId) {
        try {
            // Kiểm tra ID phòng ban
            if (!ValidationUtils.isValidId(departmentId)) {
                ConsoleUI.displayError("ID phong ban khong hop le!");
                return false;
            }

            // Kiểm tra ID quản lý (có thể null để xóa quản lý)
            if (managerId != null && !ValidationUtils.isValidId(managerId)) {
                ConsoleUI.displayError("ID quan ly khong hop le!");
                return false;
            }

            // Kiểm tra phòng ban có tồn tại không
            Department department = departmentDAO.findById(departmentId);
            if (department == null) {
                ConsoleUI.displayError("Phong ban khong ton tai!");
                return false;
            }

            // Cập nhật quản lý
            boolean result = departmentDAO.updateManager(departmentId, managerId);
            if (result) {
                if (managerId != null) {
                    ConsoleUI.displaySuccess("Cap nhat quan ly phong ban thanh cong!");
                } else {
                    ConsoleUI.displaySuccess("Xoa quan ly phong ban thanh cong!");
                }
            } else {
                ConsoleUI.displayError("Cap nhat quan ly phong ban that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat quan ly phong ban: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean removeManager(Integer departmentId) {
        return updateManager(departmentId, null);
    }

    @Override
    public boolean isNameExists(String name, Integer excludeId) {
        try {
            if (ValidationUtils.isEmpty(name)) {
                return false;
            }

            String trimmedName = ValidationUtils.trimString(name);
            Department existingDepartment = departmentDAO.findByName(trimmedName);

            if (existingDepartment == null) {
                return false;
            }

            // Nếu có excludeId, kiểm tra xem có phải cùng phòng ban không
            if (excludeId != null && existingDepartment.getId().equals(excludeId)) {
                return false;
            }

            return true;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi kiem tra ten phong ban: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean hasEmployees(Integer departmentId) {
        try {
            if (!ValidationUtils.isValidId(departmentId)) {
                return false;
            }
            return departmentDAO.countEmployees(departmentId) > 0;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi kiem tra nhan vien phong ban: " + e.getMessage());
            return false;
        }
    }

    @Override
    public int getEmployeeCount(Integer departmentId) {
        try {
            if (!ValidationUtils.isValidId(departmentId)) {
                return 0;
            }
            return departmentDAO.countEmployees(departmentId);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem so luong nhan vien: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public long getDepartmentCount() {
        try {
            return departmentDAO.count();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem so luong phong ban: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getDepartmentsWithManagerCount() {
        try {
            return getDepartmentsWithManager().size();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem phong ban co quan ly: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getDepartmentsWithoutManagerCount() {
        try {
            return getDepartmentsWithoutManager().size();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem phong ban chua co quan ly: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public boolean canDeleteDepartment(Integer departmentId) {
        return !hasEmployees(departmentId);
    }

    @Override
    public List<Department> getDeletableDepartments() {
        try {
            return getAllDepartments().stream()
                    .filter(dept -> canDeleteDepartment(dept.getId()))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay phong ban co the xoa: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public void displayDepartmentInfo(Department department) {
        if (department == null) {
            ConsoleUI.displayWarning("Khong co thong tin phong ban!");
            return;
        }

        ConsoleUI.displayHeader("THONG TIN PHONG BAN");
        ConsoleUI.displayInfoBox("Chi tiet phong ban",
                "ID: " + department.getId(),
                "Ten: " + department.getName(),
                "Mo ta: " + (department.getDescription() != null ? department.getDescription() : "Khong co"),
                "Quan ly: " + (department.hasManager() ? "ID " + department.getManagerId() : "Chua co"),
                "So nhan vien: " + getEmployeeCount(department.getId()),
                "Ngay tao: " + ConsoleUI.formatDate(department.getCreatedAt()),
                "Ngay cap nhat: " + ConsoleUI.formatDate(department.getUpdatedAt()));
    }

    @Override
    public void displayDepartmentList(List<Department> departments) {
        if (departments == null || departments.isEmpty()) {
            ConsoleUI.displayWarning("Khong co phong ban nao!");
            return;
        }

        ConsoleUI.displayHeader("DANH SACH PHONG BAN");

        String[] headers = { "ID", "Ten", "Quan ly", "So NV", "Ngay tao" };
        String[][] rows = new String[departments.size()][];

        for (int i = 0; i < departments.size(); i++) {
            Department dept = departments.get(i);
            rows[i] = new String[] {
                    dept.getId().toString(),
                    dept.getName(),
                    dept.hasManager() ? "ID " + dept.getManagerId() : "Chua co",
                    String.valueOf(getEmployeeCount(dept.getId())),
                    ConsoleUI.formatDate(dept.getCreatedAt())
            };
        }

        ConsoleUI.displayTable(headers, rows);
    }

    @Override
    public void displayDepartmentStatistics() {
        try {
            ConsoleUI.displayHeader("THONG KE PHONG BAN");

            long totalDepartments = getDepartmentCount();
            int departmentsWithManager = getDepartmentsWithManagerCount();
            int departmentsWithoutManager = getDepartmentsWithoutManagerCount();
            int deletableDepartments = getDeletableDepartments().size();

            ConsoleUI.displayInfoBox("Thong ke tong quan",
                    "Tong so phong ban: " + totalDepartments,
                    "Phong ban co quan ly: " + departmentsWithManager,
                    "Phong ban chua co quan ly: " + departmentsWithoutManager,
                    "Phong ban co the xoa: " + deletableDepartments);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi hien thi thong ke: " + e.getMessage());
        }
    }

    @Override
    public List<Department> searchDepartments(String name, Boolean hasManager, Boolean hasEmployees) {
        try {
            List<Department> departments = getAllDepartments();

            // Lọc theo tên
            if (!ValidationUtils.isEmpty(name)) {
                String searchName = ValidationUtils.normalizeString(name);
                departments = departments.stream()
                        .filter(dept -> ValidationUtils.normalizeString(dept.getName()).contains(searchName))
                        .collect(Collectors.toList());
            }

            // Lọc theo có quản lý
            if (hasManager != null) {
                if (hasManager) {
                    departments = departments.stream()
                            .filter(Department::hasManager)
                            .collect(Collectors.toList());
                } else {
                    departments = departments.stream()
                            .filter(dept -> !dept.hasManager())
                            .collect(Collectors.toList());
                }
            }

            // Lọc theo có nhân viên
            if (hasEmployees != null) {
                if (hasEmployees) {
                    departments = departments.stream()
                            .filter(dept -> hasEmployees(dept.getId()))
                            .collect(Collectors.toList());
                } else {
                    departments = departments.stream()
                            .filter(dept -> !hasEmployees(dept.getId()))
                            .collect(Collectors.toList());
                }
            }

            return departments;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim kiem phong ban: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public Department getDepartmentWithMostEmployees() {
        try {
            List<Department> departments = getAllDepartments();
            if (departments.isEmpty()) {
                return null;
            }

            return departments.stream()
                    .max((d1, d2) -> Integer.compare(getEmployeeCount(d1.getId()), getEmployeeCount(d2.getId())))
                    .orElse(null);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim phong ban co nhieu nhan vien nhat: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Department getDepartmentWithLeastEmployees() {
        try {
            List<Department> departments = getAllDepartments();
            if (departments.isEmpty()) {
                return null;
            }

            return departments.stream()
                    .min((d1, d2) -> Integer.compare(getEmployeeCount(d1.getId()), getEmployeeCount(d2.getId())))
                    .orElse(null);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim phong ban co it nhan vien nhat: " + e.getMessage());
            return null;
        }
    }
}
