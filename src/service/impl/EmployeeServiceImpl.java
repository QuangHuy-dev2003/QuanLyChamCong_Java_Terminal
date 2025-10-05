package service.impl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import dao.impl.EmployeeDAOImpl;
import model.Employee;
import service.EmployeeService;
import utils.ConsoleUI;
import utils.ValidationUtils;
import utils.DateUtils;

/**
 * Implementation của EmployeeService
 * Cung cấp các phương thức business logic cho quản lý nhân viên
 */
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeDAOImpl employeeDAO;

    /**
     * Constructor - khởi tạo DAO
     */
    public EmployeeServiceImpl() {
        this.employeeDAO = new EmployeeDAOImpl();
    }

    @Override
    public boolean createEmployee(Employee employee) {
        try {
            // Kiểm tra dữ liệu đầu vào
            if (employee == null) {
                ConsoleUI.displayError("Nhan vien khong duoc rong!");
                return false;
            }

            // Validate dữ liệu
            if (!employee.isValid()) {
                ConsoleUI.displayError("Du lieu nhan vien khong hop le!");
                return false;
            }

            // Kiểm tra mã nhân viên đã tồn tại chưa
            if (isEmployeeCodeExists(employee.getEmployeeCode(), null)) {
                ConsoleUI.displayError("Ma nhan vien da ton tai!");
                return false;
            }

            // Kiểm tra email đã tồn tại chưa
            if (employee.getEmail() != null && isEmailExists(employee.getEmail(), null)) {
                ConsoleUI.displayError("Email da ton tai!");
                return false;
            }

            // Kiểm tra số điện thoại đã tồn tại chưa
            if (employee.getPhone() != null && isPhoneExists(employee.getPhone(), null)) {
                ConsoleUI.displayError("So dien thoai da ton tai!");
                return false;
            }

            // Chuẩn hóa dữ liệu
            employee.setEmployeeCode(ValidationUtils.trimString(employee.getEmployeeCode()));
            employee.setFullName(ValidationUtils.trimString(employee.getFullName()));
            if (employee.getEmail() != null) {
                employee.setEmail(ValidationUtils.trimString(employee.getEmail()));
            }
            if (employee.getPhone() != null) {
                employee.setPhone(ValidationUtils.trimString(employee.getPhone()));
            }
            if (employee.getAddress() != null) {
                employee.setAddress(ValidationUtils.trimString(employee.getAddress()));
            }
            if (employee.getPosition() != null) {
                employee.setPosition(ValidationUtils.trimString(employee.getPosition()));
            }

            // Tạo nhân viên
            boolean result = employeeDAO.create(employee);
            if (result) {
                ConsoleUI.displaySuccess("Tao nhan vien thanh cong!");
                displayEmployeeInfo(employee);
            } else {
                ConsoleUI.displayError("Tao nhan vien that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tao nhan vien: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateEmployee(Employee employee) {
        try {
            // Kiểm tra dữ liệu đầu vào
            if (employee == null) {
                ConsoleUI.displayError("Nhan vien khong duoc rong!");
                return false;
            }

            if (!ValidationUtils.isValidId(employee.getId())) {
                ConsoleUI.displayError("ID nhan vien khong hop le!");
                return false;
            }

            // Validate dữ liệu
            if (!employee.isValid()) {
                ConsoleUI.displayError("Du lieu nhan vien khong hop le!");
                return false;
            }

            // Kiểm tra nhân viên có tồn tại không
            Employee existingEmployee = employeeDAO.findById(employee.getId());
            if (existingEmployee == null) {
                ConsoleUI.displayError("Nhan vien khong ton tai!");
                return false;
            }

            // Kiểm tra mã nhân viên đã tồn tại chưa (trừ nhân viên hiện tại)
            if (isEmployeeCodeExists(employee.getEmployeeCode(), employee.getId())) {
                ConsoleUI.displayError("Ma nhan vien da ton tai!");
                return false;
            }

            // Kiểm tra email đã tồn tại chưa (trừ nhân viên hiện tại)
            if (employee.getEmail() != null && isEmailExists(employee.getEmail(), employee.getId())) {
                ConsoleUI.displayError("Email da ton tai!");
                return false;
            }

            // Kiểm tra số điện thoại đã tồn tại chưa (trừ nhân viên hiện tại)
            if (employee.getPhone() != null && isPhoneExists(employee.getPhone(), employee.getId())) {
                ConsoleUI.displayError("So dien thoai da ton tai!");
                return false;
            }

            // Chuẩn hóa dữ liệu
            employee.setEmployeeCode(ValidationUtils.trimString(employee.getEmployeeCode()));
            employee.setFullName(ValidationUtils.trimString(employee.getFullName()));
            if (employee.getEmail() != null) {
                employee.setEmail(ValidationUtils.trimString(employee.getEmail()));
            }
            if (employee.getPhone() != null) {
                employee.setPhone(ValidationUtils.trimString(employee.getPhone()));
            }
            if (employee.getAddress() != null) {
                employee.setAddress(ValidationUtils.trimString(employee.getAddress()));
            }
            if (employee.getPosition() != null) {
                employee.setPosition(ValidationUtils.trimString(employee.getPosition()));
            }

            // Cập nhật nhân viên
            boolean result = employeeDAO.update(employee);
            if (result) {
                ConsoleUI.displaySuccess("Cap nhat nhan vien thanh cong!");
                displayEmployeeInfo(employee);
            } else {
                ConsoleUI.displayError("Cap nhat nhan vien that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat nhan vien: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteEmployee(Integer employeeId) {
        try {
            // Kiểm tra ID
            if (!ValidationUtils.isValidId(employeeId)) {
                ConsoleUI.displayError("ID nhan vien khong hop le!");
                return false;
            }

            // Kiểm tra nhân viên có tồn tại không
            Employee employee = employeeDAO.findById(employeeId);
            if (employee == null) {
                ConsoleUI.displayError("Nhan vien khong ton tai!");
                return false;
            }

            // Kiểm tra có thể xóa không
            if (!canDeleteEmployee(employeeId)) {
                ConsoleUI.displayError("Khong the xoa nhan vien co du lieu cham cong!");
                return false;
            }

            // Xóa nhân viên
            boolean result = employeeDAO.deleteById(employeeId);
            if (result) {
                ConsoleUI.displaySuccess("Xoa nhan vien thanh cong!");
            } else {
                ConsoleUI.displayError("Xoa nhan vien that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi xoa nhan vien: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Employee getEmployeeById(Integer id) {
        try {
            if (!ValidationUtils.isValidId(id)) {
                return null;
            }
            return employeeDAO.findById(id);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay nhan vien: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Employee> getAllEmployees() {
        try {
            return employeeDAO.findAll();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay danh sach nhan vien: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public Employee getEmployeeByCode(String employeeCode) {
        try {
            if (ValidationUtils.isEmpty(employeeCode)) {
                return null;
            }
            return employeeDAO.findByEmployeeCode(ValidationUtils.trimString(employeeCode));
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim nhan vien theo ma: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Employee getEmployeeByEmail(String email) {
        try {
            if (ValidationUtils.isEmpty(email)) {
                return null;
            }
            return employeeDAO.findByEmail(ValidationUtils.trimString(email));
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim nhan vien theo email: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Employee getEmployeeByPhone(String phone) {
        try {
            if (ValidationUtils.isEmpty(phone)) {
                return null;
            }
            return employeeDAO.findByPhone(ValidationUtils.trimString(phone));
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim nhan vien theo so dien thoai: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Employee> searchEmployeesByName(String name) {
        try {
            if (ValidationUtils.isEmpty(name)) {
                return getAllEmployees();
            }
            String searchName = ValidationUtils.normalizeString(name);
            return getAllEmployees().stream()
                    .filter(emp -> ValidationUtils.normalizeString(emp.getFullName()).contains(searchName))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim kiem nhan vien: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Employee> getEmployeesByDepartment(Integer departmentId) {
        try {
            if (!ValidationUtils.isValidId(departmentId)) {
                return List.of();
            }
            return employeeDAO.findByDepartment(departmentId);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay nhan vien theo phong ban: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Employee> getEmployeesByShift(Integer shiftId) {
        try {
            if (!ValidationUtils.isValidId(shiftId)) {
                return List.of();
            }
            return employeeDAO.findByShift(shiftId);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay nhan vien theo ca lam viec: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Employee> getEmployeesByPosition(String position) {
        try {
            if (ValidationUtils.isEmpty(position)) {
                return List.of();
            }
            String searchPosition = ValidationUtils.normalizeString(position);
            return getAllEmployees().stream()
                    .filter(emp -> emp.getPosition() != null &&
                            ValidationUtils.normalizeString(emp.getPosition()).contains(searchPosition))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay nhan vien theo chuc vu: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Employee> getEmployeesByStatus(Employee.EmployeeStatus status) {
        try {
            if (status == null) {
                return getAllEmployees();
            }
            return employeeDAO.findByStatus(status);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay nhan vien theo trang thai: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Employee> getActiveEmployees() {
        try {
            return employeeDAO.findActiveEmployees();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay nhan vien dang hoat dong: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Employee> getInactiveEmployees() {
        try {
            return employeeDAO.findInactiveEmployees();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay nhan vien da ngung hoat dong: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Employee> getEmployeesByAgeRange(int minAge, int maxAge) {
        try {
            if (!ValidationUtils.isValidAge(minAge) || !ValidationUtils.isValidAge(maxAge)) {
                return List.of();
            }
            if (minAge > maxAge) {
                return List.of();
            }

            LocalDate currentDate = LocalDate.now();
            LocalDate maxBirthDate = currentDate.minusYears(minAge);
            LocalDate minBirthDate = currentDate.minusYears(maxAge + 1);

            return getAllEmployees().stream()
                    .filter(emp -> emp.getDateOfBirth() != null &&
                            !emp.getDateOfBirth().isAfter(maxBirthDate) &&
                            !emp.getDateOfBirth().isBefore(minBirthDate))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay nhan vien theo khoang tuoi: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Employee> getEmployeesBySalaryRange(double minSalary, double maxSalary) {
        try {
            if (!ValidationUtils.isValidSalary(minSalary) || !ValidationUtils.isValidSalary(maxSalary)) {
                return List.of();
            }
            if (minSalary > maxSalary) {
                return List.of();
            }

            BigDecimal minSal = BigDecimal.valueOf(minSalary);
            BigDecimal maxSal = BigDecimal.valueOf(maxSalary);

            return getAllEmployees().stream()
                    .filter(emp -> emp.getBaseSalary() != null &&
                            emp.getBaseSalary().compareTo(minSal) >= 0 &&
                            emp.getBaseSalary().compareTo(maxSal) <= 0)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay nhan vien theo khoang luong: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Employee> getEmployeesByHireYear(int year) {
        try {
            if (year < 1900 || year > LocalDate.now().getYear()) {
                return List.of();
            }

            return getAllEmployees().stream()
                    .filter(emp -> emp.getHireDate() != null && emp.getHireDate().getYear() == year)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay nhan vien theo nam tuyen dung: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Employee> getEmployeesWithMostSeniority(int limit) {
        try {
            if (limit <= 0) {
                return List.of();
            }

            return getAllEmployees().stream()
                    .filter(emp -> emp.getHireDate() != null)
                    .sorted((e1, e2) -> e1.getHireDate().compareTo(e2.getHireDate()))
                    .limit(limit)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay nhan vien co tham nien cao nhat: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Employee> getNewestEmployees(int limit) {
        try {
            if (limit <= 0) {
                return List.of();
            }

            return getAllEmployees().stream()
                    .filter(emp -> emp.getHireDate() != null)
                    .sorted((e1, e2) -> e2.getHireDate().compareTo(e1.getHireDate()))
                    .limit(limit)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay nhan vien moi nhat: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public boolean updateEmployeeStatus(Integer employeeId, Employee.EmployeeStatus status) {
        try {
            if (!ValidationUtils.isValidId(employeeId)) {
                ConsoleUI.displayError("ID nhan vien khong hop le!");
                return false;
            }

            if (status == null) {
                ConsoleUI.displayError("Trang thai nhan vien khong hop le!");
                return false;
            }

            boolean result = employeeDAO.updateStatus(employeeId, status);
            if (result) {
                ConsoleUI.displaySuccess("Cap nhat trang thai nhan vien thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat trang thai nhan vien that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat trang thai nhan vien: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateBaseSalary(Integer employeeId, double baseSalary) {
        try {
            if (!ValidationUtils.isValidId(employeeId)) {
                ConsoleUI.displayError("ID nhan vien khong hop le!");
                return false;
            }

            if (!ValidationUtils.isValidSalary(baseSalary)) {
                ConsoleUI.displayError("Muc luong khong hop le!");
                return false;
            }

            Employee employee = employeeDAO.findById(employeeId);
            if (employee == null) {
                ConsoleUI.displayError("Nhan vien khong ton tai!");
                return false;
            }

            employee.setBaseSalary(BigDecimal.valueOf(baseSalary));
            boolean result = employeeDAO.update(employee);

            if (result) {
                ConsoleUI.displaySuccess("Cap nhat luong co ban thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat luong co ban that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat luong co ban: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateDepartment(Integer employeeId, Integer departmentId) {
        try {
            if (!ValidationUtils.isValidId(employeeId)) {
                ConsoleUI.displayError("ID nhan vien khong hop le!");
                return false;
            }

            if (departmentId != null && !ValidationUtils.isValidId(departmentId)) {
                ConsoleUI.displayError("ID phong ban khong hop le!");
                return false;
            }

            Employee employee = employeeDAO.findById(employeeId);
            if (employee == null) {
                ConsoleUI.displayError("Nhan vien khong ton tai!");
                return false;
            }

            employee.setDepartmentId(departmentId);
            boolean result = employeeDAO.update(employee);

            if (result) {
                ConsoleUI.displaySuccess("Cap nhat phong ban thanh cong!");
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
    public boolean updateShift(Integer employeeId, Integer shiftId) {
        try {
            if (!ValidationUtils.isValidId(employeeId)) {
                ConsoleUI.displayError("ID nhan vien khong hop le!");
                return false;
            }

            if (shiftId != null && !ValidationUtils.isValidId(shiftId)) {
                ConsoleUI.displayError("ID ca lam viec khong hop le!");
                return false;
            }

            Employee employee = employeeDAO.findById(employeeId);
            if (employee == null) {
                ConsoleUI.displayError("Nhan vien khong ton tai!");
                return false;
            }

            employee.setShiftId(shiftId);
            boolean result = employeeDAO.update(employee);

            if (result) {
                ConsoleUI.displaySuccess("Cap nhat ca lam viec thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat ca lam viec that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat ca lam viec: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updatePosition(Integer employeeId, String position) {
        try {
            if (!ValidationUtils.isValidId(employeeId)) {
                ConsoleUI.displayError("ID nhan vien khong hop le!");
                return false;
            }

            if (position != null && ValidationUtils.isEmpty(position.trim())) {
                position = null; // Cho phép xóa chức vụ
            }

            Employee employee = employeeDAO.findById(employeeId);
            if (employee == null) {
                ConsoleUI.displayError("Nhan vien khong ton tai!");
                return false;
            }

            employee.setPosition(position != null ? ValidationUtils.trimString(position) : null);
            boolean result = employeeDAO.update(employee);

            if (result) {
                ConsoleUI.displaySuccess("Cap nhat chuc vu thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat chuc vu that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat chuc vu: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateContactInfo(Integer employeeId, String email, String phone, String address) {
        try {
            if (!ValidationUtils.isValidId(employeeId)) {
                ConsoleUI.displayError("ID nhan vien khong hop le!");
                return false;
            }

            // Validate email nếu có
            if (email != null && !ValidationUtils.isEmpty(email.trim())) {
                if (!ValidationUtils.isValidEmail(email)) {
                    ConsoleUI.displayError("Email khong hop le!");
                    return false;
                }
                if (isEmailExists(email, employeeId)) {
                    ConsoleUI.displayError("Email da ton tai!");
                    return false;
                }
            }

            // Validate phone nếu có
            if (phone != null && !ValidationUtils.isEmpty(phone.trim())) {
                if (!ValidationUtils.isValidPhone(phone)) {
                    ConsoleUI.displayError("So dien thoai khong hop le!");
                    return false;
                }
                if (isPhoneExists(phone, employeeId)) {
                    ConsoleUI.displayError("So dien thoai da ton tai!");
                    return false;
                }
            }

            Employee employee = employeeDAO.findById(employeeId);
            if (employee == null) {
                ConsoleUI.displayError("Nhan vien khong ton tai!");
                return false;
            }

            employee.setEmail(email != null ? ValidationUtils.trimString(email) : null);
            employee.setPhone(phone != null ? ValidationUtils.trimString(phone) : null);
            employee.setAddress(address != null ? ValidationUtils.trimString(address) : null);

            boolean result = employeeDAO.update(employee);

            if (result) {
                ConsoleUI.displaySuccess("Cap nhat thong tin lien lac thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat thong tin lien lac that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat thong tin lien lac: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean isEmployeeCodeExists(String employeeCode, Integer excludeId) {
        try {
            if (ValidationUtils.isEmpty(employeeCode)) {
                return false;
            }

            String trimmedCode = ValidationUtils.trimString(employeeCode);
            Employee existingEmployee = employeeDAO.findByEmployeeCode(trimmedCode);

            if (existingEmployee == null) {
                return false;
            }

            // Nếu có excludeId, kiểm tra xem có phải cùng nhân viên không
            if (excludeId != null && existingEmployee.getId().equals(excludeId)) {
                return false;
            }

            return true;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi kiem tra ma nhan vien: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean isEmailExists(String email, Integer excludeId) {
        try {
            if (ValidationUtils.isEmpty(email)) {
                return false;
            }

            String trimmedEmail = ValidationUtils.trimString(email);
            Employee existingEmployee = employeeDAO.findByEmail(trimmedEmail);

            if (existingEmployee == null) {
                return false;
            }

            // Nếu có excludeId, kiểm tra xem có phải cùng nhân viên không
            if (excludeId != null && existingEmployee.getId().equals(excludeId)) {
                return false;
            }

            return true;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi kiem tra email: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean isPhoneExists(String phone, Integer excludeId) {
        try {
            if (ValidationUtils.isEmpty(phone)) {
                return false;
            }

            String trimmedPhone = ValidationUtils.trimString(phone);
            Employee existingEmployee = employeeDAO.findByPhone(trimmedPhone);

            if (existingEmployee == null) {
                return false;
            }

            // Nếu có excludeId, kiểm tra xem có phải cùng nhân viên không
            if (excludeId != null && existingEmployee.getId().equals(excludeId)) {
                return false;
            }

            return true;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi kiem tra so dien thoai: " + e.getMessage());
            return false;
        }
    }

    @Override
    public long getEmployeeCount() {
        try {
            return employeeDAO.count();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem so luong nhan vien: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getEmployeeCountByDepartment(Integer departmentId) {
        try {
            if (!ValidationUtils.isValidId(departmentId)) {
                return 0;
            }
            return (int) employeeDAO.countByDepartment(departmentId);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem so luong nhan vien theo phong ban: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getEmployeeCountByShift(Integer shiftId) {
        try {
            if (!ValidationUtils.isValidId(shiftId)) {
                return 0;
            }
            return (int) employeeDAO.countByShift(shiftId);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem so luong nhan vien theo ca lam viec: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getEmployeeCountByStatus(Employee.EmployeeStatus status) {
        try {
            if (status == null) {
                return 0;
            }
            return employeeDAO.countByStatus(status);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem so luong nhan vien theo trang thai: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getActiveEmployeeCount() {
        try {
            return (int) getEmployeesByStatus(Employee.EmployeeStatus.ACTIVE).size();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem nhan vien dang hoat dong: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getInactiveEmployeeCount() {
        try {
            return (int) getEmployeesByStatus(Employee.EmployeeStatus.INACTIVE).size();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem nhan vien da ngung hoat dong: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int calculateAge(Integer employeeId) {
        try {
            Employee employee = getEmployeeById(employeeId);
            if (employee == null || employee.getDateOfBirth() == null) {
                return 0;
            }
            return employee.getAge();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh tuoi nhan vien: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public double calculateSeniority(Integer employeeId) {
        try {
            Employee employee = getEmployeeById(employeeId);
            if (employee == null || employee.getHireDate() == null) {
                return 0.0;
            }
            return employee.getYearsOfService();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh tham nien nhan vien: " + e.getMessage());
            return 0.0;
        }
    }

    @Override
    public boolean canDeleteEmployee(Integer employeeId) {
        try {
            // Kiểm tra nhân viên có dữ liệu chấm công không
            // TODO: Implement check attendance data
            return true; // Tạm thời return true
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi kiem tra nhan vien co the xoa: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Employee> getDeletableEmployees() {
        try {
            return getAllEmployees().stream()
                    .filter(emp -> canDeleteEmployee(emp.getId()))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay nhan vien co the xoa: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public Employee getHighestPaidEmployee() {
        try {
            List<Employee> employees = getAllEmployees();
            if (employees.isEmpty()) {
                return null;
            }

            return employees.stream()
                    .filter(emp -> emp.getBaseSalary() != null)
                    .max((e1, e2) -> e1.getBaseSalary().compareTo(e2.getBaseSalary()))
                    .orElse(null);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim nhan vien co luong cao nhat: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Employee getLowestPaidEmployee() {
        try {
            List<Employee> employees = getAllEmployees();
            if (employees.isEmpty()) {
                return null;
            }

            return employees.stream()
                    .filter(emp -> emp.getBaseSalary() != null)
                    .min((e1, e2) -> e1.getBaseSalary().compareTo(e2.getBaseSalary()))
                    .orElse(null);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim nhan vien co luong thap nhat: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Employee getMostSeniorEmployee() {
        try {
            List<Employee> employees = getAllEmployees();
            if (employees.isEmpty()) {
                return null;
            }

            return employees.stream()
                    .filter(emp -> emp.getHireDate() != null)
                    .min((e1, e2) -> e1.getHireDate().compareTo(e2.getHireDate()))
                    .orElse(null);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim nhan vien co tham nien cao nhat: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Employee getNewestEmployee() {
        try {
            List<Employee> employees = getAllEmployees();
            if (employees.isEmpty()) {
                return null;
            }

            return employees.stream()
                    .filter(emp -> emp.getHireDate() != null)
                    .max((e1, e2) -> e1.getHireDate().compareTo(e2.getHireDate()))
                    .orElse(null);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim nhan vien moi nhat: " + e.getMessage());
            return null;
        }
    }

    @Override
    public String generateEmployeeCode() {
        try {
            // Tạo mã nhân viên tự động theo format NV + số thứ tự
            long count = getEmployeeCount();
            String newCode = String.format("NV%04d", count + 1);

            // Kiểm tra mã có trùng không
            while (isEmployeeCodeExists(newCode, null)) {
                count++;
                newCode = String.format("NV%04d", count + 1);
            }

            return newCode;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tao ma nhan vien: " + e.getMessage());
            return "NV0001";
        }
    }

    @Override
    public void displayEmployeeInfo(Employee employee) {
        if (employee == null) {
            ConsoleUI.displayWarning("Khong co thong tin nhan vien!");
            return;
        }

        ConsoleUI.displayHeader("THONG TIN NHAN VIEN");
        ConsoleUI.displayInfoBox("Chi tiet nhan vien",
                "ID: " + employee.getId(),
                "Ma NV: " + employee.getEmployeeCode(),
                "Ho ten: " + employee.getFullName(),
                "Email: " + (employee.getEmail() != null ? employee.getEmail() : "Khong co"),
                "So DT: " + (employee.getPhone() != null ? employee.getPhone() : "Khong co"),
                "Dia chi: " + (employee.getAddress() != null ? employee.getAddress() : "Khong co"),
                "Ngay sinh: " + (employee.getDateOfBirth() != null ? DateUtils.formatDate(employee.getDateOfBirth())
                        : "Khong co"),
                "Ngay vao lam: "
                        + (employee.getHireDate() != null ? DateUtils.formatDate(employee.getHireDate()) : "Khong co"),
                "Chuc vu: " + (employee.getPosition() != null ? employee.getPosition() : "Khong co"),
                "Phong ban: " + (employee.getDepartmentId() != null ? "ID " + employee.getDepartmentId() : "Chua co"),
                "Ca lam viec: " + (employee.getShiftId() != null ? "ID " + employee.getShiftId() : "Chua co"),
                "Luong co ban: " + ConsoleUI.formatCurrency(employee.getBaseSalary()),
                "Trang thai: " + employee.getStatus(),
                "Tuoi: " + employee.getAge() + " tuoi",
                "Tham nien: " + employee.getYearsOfService() + " nam",
                "Ngay tao: " + ConsoleUI.formatDate(employee.getCreatedAt()),
                "Ngay cap nhat: " + ConsoleUI.formatDate(employee.getUpdatedAt()));
    }

    @Override
    public void displayEmployeeList(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            ConsoleUI.displayWarning("Khong co nhan vien nao!");
            return;
        }

        ConsoleUI.displayHeader("DANH SACH NHAN VIEN");

        String[] headers = { "ID", "Ma NV", "Ho ten", "Email", "So DT", "Phong ban", "Ca", "Luong", "Trang thai" };
        String[][] rows = new String[employees.size()][];

        for (int i = 0; i < employees.size(); i++) {
            Employee emp = employees.get(i);
            rows[i] = new String[] {
                    emp.getId().toString(),
                    emp.getEmployeeCode(),
                    emp.getFullName(),
                    emp.getEmail() != null ? emp.getEmail() : "",
                    emp.getPhone() != null ? emp.getPhone() : "",
                    emp.getDepartmentId() != null ? emp.getDepartmentId().toString() : "",
                    emp.getShiftId() != null ? emp.getShiftId().toString() : "",
                    ConsoleUI.formatCurrency(emp.getBaseSalary()),
                    emp.getStatus().toString()
            };
        }

        ConsoleUI.displayTable(headers, rows);
    }

    @Override
    public void displayEmployeeStatistics() {
        try {
            ConsoleUI.displayHeader("THONG KE NHAN VIEN");

            long totalEmployees = getEmployeeCount();
            int activeEmployees = getActiveEmployeeCount();
            int inactiveEmployees = getInactiveEmployeeCount();

            ConsoleUI.displayInfoBox("Thong ke tong quan",
                    "Tong so nhan vien: " + totalEmployees,
                    "Nhan vien dang hoat dong: " + activeEmployees,
                    "Nhan vien da ngung hoat dong: " + inactiveEmployees);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi hien thi thong ke: " + e.getMessage());
        }
    }

    @Override
    public List<Employee> searchEmployees(String name, Integer departmentId, Integer shiftId,
            Employee.EmployeeStatus status, Double minSalary, Double maxSalary) {
        try {
            List<Employee> employees = getAllEmployees();

            // Lọc theo tên
            if (!ValidationUtils.isEmpty(name)) {
                String searchName = ValidationUtils.normalizeString(name);
                employees = employees.stream()
                        .filter(emp -> ValidationUtils.normalizeString(emp.getFullName()).contains(searchName))
                        .collect(Collectors.toList());
            }

            // Lọc theo phòng ban
            if (departmentId != null) {
                employees = employees.stream()
                        .filter(emp -> emp.getDepartmentId() != null && emp.getDepartmentId().equals(departmentId))
                        .collect(Collectors.toList());
            }

            // Lọc theo ca làm việc
            if (shiftId != null) {
                employees = employees.stream()
                        .filter(emp -> emp.getShiftId() != null && emp.getShiftId().equals(shiftId))
                        .collect(Collectors.toList());
            }

            // Lọc theo trạng thái
            if (status != null) {
                employees = employees.stream()
                        .filter(emp -> emp.getStatus() == status)
                        .collect(Collectors.toList());
            }

            // Lọc theo khoảng lương
            if (minSalary != null && maxSalary != null) {
                BigDecimal minSal = BigDecimal.valueOf(minSalary);
                BigDecimal maxSal = BigDecimal.valueOf(maxSalary);
                employees = employees.stream()
                        .filter(emp -> emp.getBaseSalary() != null &&
                                emp.getBaseSalary().compareTo(minSal) >= 0 &&
                                emp.getBaseSalary().compareTo(maxSal) <= 0)
                        .collect(Collectors.toList());
            }

            return employees;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim kiem nhan vien: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Employee> sortEmployeesByName(List<Employee> employees) {
        try {
            if (employees == null || employees.isEmpty()) {
                return employees;
            }

            return employees.stream()
                    .sorted((e1, e2) -> e1.getFullName().compareToIgnoreCase(e2.getFullName()))
                    .collect(Collectors.toList());

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi sap xep nhan vien theo ten: " + e.getMessage());
            return employees;
        }
    }

    @Override
    public List<Employee> sortEmployeesBySalary(List<Employee> employees) {
        try {
            if (employees == null || employees.isEmpty()) {
                return employees;
            }

            return employees.stream()
                    .filter(emp -> emp.getBaseSalary() != null)
                    .sorted((e1, e2) -> e1.getBaseSalary().compareTo(e2.getBaseSalary()))
                    .collect(Collectors.toList());

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi sap xep nhan vien theo luong: " + e.getMessage());
            return employees;
        }
    }

    @Override
    public List<Employee> sortEmployeesBySeniority(List<Employee> employees) {
        try {
            if (employees == null || employees.isEmpty()) {
                return employees;
            }

            return employees.stream()
                    .filter(emp -> emp.getHireDate() != null)
                    .sorted((e1, e2) -> e1.getHireDate().compareTo(e2.getHireDate()))
                    .collect(Collectors.toList());

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi sap xep nhan vien theo tham nien: " + e.getMessage());
            return employees;
        }
    }

    @Override
    public String getDepartmentReport(Integer departmentId) {
        try {
            if (!ValidationUtils.isValidId(departmentId)) {
                return "ID phong ban khong hop le!";
            }

            List<Employee> employees = getEmployeesByDepartment(departmentId);
            if (employees.isEmpty()) {
                return "Phong ban khong co nhan vien nao!";
            }

            StringBuilder report = new StringBuilder();
            report.append("=== BAO CAO PHONG BAN ===\n");
            report.append("So luong nhan vien: ").append(employees.size()).append("\n");
            report.append("Nhan vien hoat dong: ").append(
                    employees.stream().filter(Employee::isActive).count()).append("\n");
            report.append("========================");

            return report.toString();

        } catch (Exception e) {
            return "Loi khi tao bao cao phong ban: " + e.getMessage();
        }
    }

    @Override
    public String getShiftReport(Integer shiftId) {
        try {
            if (!ValidationUtils.isValidId(shiftId)) {
                return "ID ca lam viec khong hop le!";
            }

            List<Employee> employees = getEmployeesByShift(shiftId);
            if (employees.isEmpty()) {
                return "Ca lam viec khong co nhan vien nao!";
            }

            StringBuilder report = new StringBuilder();
            report.append("=== BAO CAO CA LAM VIEC ===\n");
            report.append("So luong nhan vien: ").append(employees.size()).append("\n");
            report.append("Nhan vien hoat dong: ").append(
                    employees.stream().filter(Employee::isActive).count()).append("\n");
            report.append("===========================");

            return report.toString();

        } catch (Exception e) {
            return "Loi khi tao bao cao ca lam viec: " + e.getMessage();
        }
    }
}
