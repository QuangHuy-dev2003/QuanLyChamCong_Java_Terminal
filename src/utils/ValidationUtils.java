package utils;

import java.util.regex.Pattern;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Lớp tiện ích chứa các phương thức validation dữ liệu cho hệ thống chấm công
 * Tất cả methods đều là static để có thể gọi trực tiếp mà không cần tạo
 * instance
 */
public class ValidationUtils {

    // Regex patterns cho validation
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^(\\+84|84|0)[0-9]{9,10}$");
    private static final Pattern EMPLOYEE_CODE_PATTERN = Pattern.compile("^NV[0-9]{4,6}$");
    private static final Pattern TIME_PATTERN = Pattern.compile("^([01]?[0-9]|2[0-3]):[0-5][0-9]$");

    // Các hằng số validation
    private static final int MIN_NAME_LENGTH = 2;
    private static final int MAX_NAME_LENGTH = 100;
    private static final double MIN_SALARY = 1000000.0; // 1 triệu VND
    private static final double MAX_SALARY = 100000000.0; // 100 triệu VND
    private static final int MIN_AGE = 18;
    private static final int MAX_AGE = 65;

    /**
     * Kiểm tra email có hợp lệ không
     * 
     * @param email Email cần kiểm tra
     * @return true nếu email hợp lệ, false nếu không
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    /**
     * Kiểm tra số điện thoại Việt Nam có hợp lệ không
     * Hỗ trợ các format: +84, 84, 0 + 9-10 số
     * 
     * @param phone Số điện thoại cần kiểm tra
     * @return true nếu số điện thoại hợp lệ, false nếu không
     */
    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone.trim()).matches();
    }

    /**
     * Kiểm tra mã nhân viên có hợp lệ không (format: NV + 4-6 chữ số)
     * 
     * @param employeeCode Mã nhân viên cần kiểm tra
     * @return true nếu mã nhân viên hợp lệ, false nếu không
     */
    public static boolean isValidEmployeeCode(String employeeCode) {
        if (employeeCode == null || employeeCode.trim().isEmpty()) {
            return false;
        }
        String code = employeeCode.trim().toUpperCase();
        return EMPLOYEE_CODE_PATTERN.matcher(code).matches();
    }

    /**
     * Kiểm tra thời gian có hợp lệ không (format: HH:mm)
     * 
     * @param timeString Chuỗi thời gian cần kiểm tra
     * @return true nếu thời gian hợp lệ, false nếu không
     */
    public static boolean isValidTime(String timeString) {
        if (timeString == null || timeString.trim().isEmpty()) {
            return false;
        }
        return TIME_PATTERN.matcher(timeString.trim()).matches();
    }

    /**
     * Kiểm tra chuỗi có rỗng hoặc null không
     * 
     * @param str Chuỗi cần kiểm tra
     * @return true nếu chuỗi rỗng hoặc null, false nếu không
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * Kiểm tra chuỗi có hợp lệ không (không rỗng và có độ dài tối thiểu)
     * 
     * @param str       Chuỗi cần kiểm tra
     * @param minLength Độ dài tối thiểu
     * @return true nếu chuỗi hợp lệ, false nếu không
     */
    public static boolean isValidString(String str, int minLength) {
        if (isEmpty(str)) {
            return false;
        }
        return str.trim().length() >= minLength;
    }

    /**
     * Kiểm tra tên có hợp lệ không (2-100 ký tự, chỉ chứa chữ cái và khoảng trắng)
     * 
     * @param name Tên cần kiểm tra
     * @return true nếu tên hợp lệ, false nếu không
     */
    public static boolean isValidName(String name) {
        if (isEmpty(name)) {
            return false;
        }

        String trimmedName = name.trim();
        if (trimmedName.length() < MIN_NAME_LENGTH || trimmedName.length() > MAX_NAME_LENGTH) {
            return false;
        }

        // Chỉ cho phép chữ cái, khoảng trắng và một số ký tự đặc biệt
        return trimmedName.matches("^[a-zA-ZÀÁÂÃÈÉÊÌÍÒÓÔÕÙÚĂĐĨŨƠàáâãèéêìíòóôõùúăđĩũơƯĂÂÊÔưăâêô\\s]+$");
    }

    /**
     * Kiểm tra địa chỉ có hợp lệ không (tối thiểu 10 ký tự)
     * 
     * @param address Địa chỉ cần kiểm tra
     * @return true nếu địa chỉ hợp lệ, false nếu không
     */
    public static boolean isValidAddress(String address) {
        return isValidString(address, 10);
    }

    /**
     * Kiểm tra số có dương không
     * 
     * @param number Số cần kiểm tra
     * @return true nếu số dương, false nếu không
     */
    public static boolean isPositive(double number) {
        return number > 0;
    }

    /**
     * Kiểm tra số có âm không
     * 
     * @param number Số cần kiểm tra
     * @return true nếu số âm, false nếu không
     */
    public static boolean isNegative(double number) {
        return number < 0;
    }

    /**
     * Kiểm tra số có trong khoảng [min, max] không
     * 
     * @param number Số cần kiểm tra
     * @param min    Giá trị tối thiểu
     * @param max    Giá trị tối đa
     * @return true nếu số trong khoảng, false nếu không
     */
    public static boolean isInRange(double number, double min, double max) {
        return number >= min && number <= max;
    }

    /**
     * Kiểm tra ID có hợp lệ không (phải là số nguyên dương)
     * 
     * @param id ID cần kiểm tra
     * @return true nếu ID hợp lệ, false nếu không
     */
    public static boolean isValidId(Integer id) {
        return id != null && id > 0;
    }

    /**
     * Kiểm tra số giờ có hợp lệ không (phải là số không âm và không quá 24)
     * 
     * @param hours Số giờ cần kiểm tra
     * @return true nếu số giờ hợp lệ, false nếu không
     */
    public static boolean isValidHours(double hours) {
        return hours >= 0 && hours <= 24;
    }

    /**
     * Kiểm tra số giờ làm việc có hợp lệ không (0-12 giờ)
     * 
     * @param workHours Số giờ làm việc cần kiểm tra
     * @return true nếu số giờ làm việc hợp lệ, false nếu không
     */
    public static boolean isValidWorkHours(double workHours) {
        return workHours >= 0 && workHours <= 12;
    }

    /**
     * Kiểm tra số giờ tăng ca có hợp lệ không (0-8 giờ)
     * 
     * @param overtimeHours Số giờ tăng ca cần kiểm tra
     * @return true nếu số giờ tăng ca hợp lệ, false nếu không
     */
    public static boolean isValidOvertimeHours(double overtimeHours) {
        return overtimeHours >= 0 && overtimeHours <= 8;
    }

    /**
     * Kiểm tra lương có hợp lệ không (1 triệu - 100 triệu VND)
     * 
     * @param salary Lương cần kiểm tra
     * @return true nếu lương hợp lệ, false nếu không
     */
    public static boolean isValidSalary(double salary) {
        return salary >= MIN_SALARY && salary <= MAX_SALARY;
    }

    /**
     * Kiểm tra tỷ lệ lương theo giờ có hợp lệ không (10,000 - 1,000,000 VND/giờ)
     * 
     * @param hourlyRate Tỷ lệ lương theo giờ cần kiểm tra
     * @return true nếu tỷ lệ lương hợp lệ, false nếu không
     */
    public static boolean isValidHourlyRate(double hourlyRate) {
        return hourlyRate >= 10000 && hourlyRate <= 1000000;
    }

    /**
     * Kiểm tra tuổi có hợp lệ không (18-65 tuổi)
     * 
     * @param age Tuổi cần kiểm tra
     * @return true nếu tuổi hợp lệ, false nếu không
     */
    public static boolean isValidAge(int age) {
        return age >= MIN_AGE && age <= MAX_AGE;
    }

    /**
     * Kiểm tra ngày sinh có hợp lệ không (phải đủ 18 tuổi và không quá 65 tuổi)
     * 
     * @param dateOfBirth Ngày sinh cần kiểm tra
     * @return true nếu ngày sinh hợp lệ, false nếu không
     */
    public static boolean isValidDateOfBirth(LocalDate dateOfBirth) {
        if (dateOfBirth == null) {
            return false;
        }

        LocalDate today = LocalDate.now();
        int age = today.getYear() - dateOfBirth.getYear();

        // Điều chỉnh tuổi nếu chưa đến sinh nhật trong năm
        if (today.getMonthValue() < dateOfBirth.getMonthValue() ||
                (today.getMonthValue() == dateOfBirth.getMonthValue()
                        && today.getDayOfMonth() < dateOfBirth.getDayOfMonth())) {
            age--;
        }

        return isValidAge(age);
    }

    /**
     * Kiểm tra ngày tuyển dụng có hợp lệ không (không được trong tương lai)
     * 
     * @param hireDate Ngày tuyển dụng cần kiểm tra
     * @return true nếu ngày tuyển dụng hợp lệ, false nếu không
     */
    public static boolean isValidHireDate(LocalDate hireDate) {
        if (hireDate == null) {
            return false;
        }
        return !hireDate.isAfter(LocalDate.now());
    }

    /**
     * Kiểm tra thời gian ca làm có hợp lệ không
     * 
     * @param startTime Thời gian bắt đầu
     * @param endTime   Thời gian kết thúc
     * @return true nếu thời gian ca làm hợp lệ, false nếu không
     */
    public static boolean isValidShiftTime(LocalTime startTime, LocalTime endTime) {
        if (startTime == null || endTime == null) {
            return false;
        }

        // Thời gian bắt đầu phải khác thời gian kết thúc
        if (startTime.equals(endTime)) {
            return false;
        }

        // Thời gian kết thúc phải sau thời gian bắt đầu (trong cùng ngày)
        return endTime.isAfter(startTime);
    }

    /**
     * Kiểm tra số tháng có hợp lệ không (1-12)
     * 
     * @param month Số tháng cần kiểm tra
     * @return true nếu số tháng hợp lệ, false nếu không
     */
    public static boolean isValidMonth(int month) {
        return month >= 1 && month <= 12;
    }

    /**
     * Kiểm tra số năm có hợp lệ không (2000-2100)
     * 
     * @param year Số năm cần kiểm tra
     * @return true nếu số năm hợp lệ, false nếu không
     */
    public static boolean isValidYear(int year) {
        return year >= 2000 && year <= 2100;
    }

    /**
     * Kiểm tra số tháng/năm có hợp lệ không
     * 
     * @param month Số tháng
     * @param year  Số năm
     * @return true nếu tháng/năm hợp lệ, false nếu không
     */
    public static boolean isValidMonthYear(int month, int year) {
        return isValidMonth(month) && isValidYear(year);
    }

    /**
     * Chuẩn hóa chuỗi (trim và chuyển thành lowercase)
     * 
     * @param str Chuỗi cần chuẩn hóa
     * @return Chuỗi đã chuẩn hóa
     */
    public static String normalizeString(String str) {
        if (isEmpty(str)) {
            return "";
        }
        return str.trim().toLowerCase();
    }

    /**
     * Chuẩn hóa chuỗi (chỉ trim, giữ nguyên case)
     * 
     * @param str Chuỗi cần chuẩn hóa
     * @return Chuỗi đã chuẩn hóa
     */
    public static String trimString(String str) {
        if (str == null) {
            return "";
        }
        return str.trim();
    }

    /**
     * Chuẩn hóa mã nhân viên (chuyển thành uppercase)
     * 
     * @param employeeCode Mã nhân viên cần chuẩn hóa
     * @return Mã nhân viên đã chuẩn hóa
     */
    public static String normalizeEmployeeCode(String employeeCode) {
        if (isEmpty(employeeCode)) {
            return "";
        }
        return employeeCode.trim().toUpperCase();
    }

    /**
     * Chuẩn hóa email (chuyển thành lowercase)
     * 
     * @param email Email cần chuẩn hóa
     * @return Email đã chuẩn hóa
     */
    public static String normalizeEmail(String email) {
        if (isEmpty(email)) {
            return "";
        }
        return email.trim().toLowerCase();
    }

    /**
     * Chuẩn hóa số điện thoại (loại bỏ khoảng trắng)
     * 
     * @param phone Số điện thoại cần chuẩn hóa
     * @return Số điện thoại đã chuẩn hóa
     */
    public static String normalizePhone(String phone) {
        if (isEmpty(phone)) {
            return "";
        }
        return phone.trim().replaceAll("\\s+", "");
    }
}
