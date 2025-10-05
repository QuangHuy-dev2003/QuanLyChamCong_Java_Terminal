package utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;

/**
 * Lớp tiện ích chứa các phương thức xử lý số và tiền tệ cho hệ thống chấm công
 * Tất cả methods đều là static để có thể gọi trực tiếp mà không cần tạo
 * instance
 */
public class NumberUtils {

    // DecimalFormat cho các format số
    private static final DecimalFormat CURRENCY_FORMAT = new DecimalFormat("#,##0");
    private static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("#,##0.00");
    private static final DecimalFormat PERCENTAGE_FORMAT = new DecimalFormat("#,##0.00%");
    private static final DecimalFormat HOUR_FORMAT = new DecimalFormat("#,##0.00");

    // Các hằng số cho tính toán lương
    private static final double OVERTIME_MULTIPLIER = 1.5; // Hệ số tăng ca
    private static final double HOLIDAY_MULTIPLIER = 2.0; // Hệ số làm việc ngày lễ
    private static final double WEEKEND_MULTIPLIER = 1.5; // Hệ số làm việc cuối tuần

    // Các hằng số thuế và bảo hiểm (có thể điều chỉnh theo quy định)
    private static final double SOCIAL_INSURANCE_RATE = 0.08; // 8% bảo hiểm xã hội
    private static final double HEALTH_INSURANCE_RATE = 0.015; // 1.5% bảo hiểm y tế
    private static final double UNEMPLOYMENT_INSURANCE_RATE = 0.01; // 1% bảo hiểm thất nghiệp
    private static final double PERSONAL_INCOME_TAX_THRESHOLD = 11000000; // Ngưỡng thuế thu nhập cá nhân (11 triệu VND)

    /**
     * Format số tiền theo định dạng Việt Nam (VD: 1,000,000)
     * 
     * @param amount Số tiền cần format
     * @return Chuỗi số tiền đã format
     */
    public static String formatCurrency(double amount) {
        return CURRENCY_FORMAT.format(amount);
    }

    /**
     * Format số tiền với ký hiệu VND
     * 
     * @param amount Số tiền cần format
     * @return Chuỗi số tiền với ký hiệu VND
     */
    public static String formatCurrencyWithSymbol(double amount) {
        return formatCurrency(amount) + " VND";
    }

    /**
     * Format số tiền với ký hiệu VND (BigDecimal)
     * 
     * @param amount Số tiền cần format
     * @return Chuỗi số tiền với ký hiệu VND
     */
    public static String formatCurrencyWithSymbol(BigDecimal amount) {
        if (amount == null) {
            return "0 VND";
        }
        return formatCurrencyWithSymbol(amount.doubleValue());
    }

    /**
     * Format số thập phân với 2 chữ số thập phân
     * 
     * @param number Số cần format
     * @return Chuỗi số đã format
     */
    public static String formatDecimal(double number) {
        return DECIMAL_FORMAT.format(number);
    }

    /**
     * Format số giờ làm việc
     * 
     * @param hours Số giờ cần format
     * @return Chuỗi số giờ đã format
     */
    public static String formatHours(double hours) {
        return HOUR_FORMAT.format(hours);
    }

    /**
     * Format phần trăm
     * 
     * @param percentage Phần trăm (0.1 = 10%)
     * @return Chuỗi phần trăm đã format
     */
    public static String formatPercentage(double percentage) {
        return PERCENTAGE_FORMAT.format(percentage);
    }

    /**
     * Làm tròn số đến n chữ số thập phân
     * 
     * @param number        Số cần làm tròn
     * @param decimalPlaces Số chữ số thập phân
     * @return Số đã làm tròn
     */
    public static double round(double number, int decimalPlaces) {
        double multiplier = Math.pow(10, decimalPlaces);
        return Math.round(number * multiplier) / multiplier;
    }

    /**
     * Làm tròn số đến 2 chữ số thập phân
     * 
     * @param number Số cần làm tròn
     * @return Số đã làm tròn
     */
    public static double roundTo2Decimals(double number) {
        return round(number, 2);
    }

    /**
     * Làm tròn số thành số nguyên
     * 
     * @param number Số cần làm tròn
     * @return Số nguyên đã làm tròn
     */
    public static int roundToInt(double number) {
        return (int) Math.round(number);
    }

    /**
     * Làm tròn BigDecimal đến 2 chữ số thập phân
     * 
     * @param amount Số cần làm tròn
     * @return BigDecimal đã làm tròn
     */
    public static BigDecimal roundTo2Decimals(BigDecimal amount) {
        if (amount == null) {
            return BigDecimal.ZERO;
        }
        return amount.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Tính lương cơ bản theo giờ
     * 
     * @param baseSalary          Lương cơ bản hàng tháng
     * @param workingDaysPerMonth Số ngày làm việc trong tháng
     * @param hoursPerDay         Số giờ làm việc mỗi ngày
     * @return Lương theo giờ
     */
    public static double calculateHourlyRate(double baseSalary, int workingDaysPerMonth, double hoursPerDay) {
        if (workingDaysPerMonth <= 0 || hoursPerDay <= 0) {
            return 0;
        }
        return baseSalary / (workingDaysPerMonth * hoursPerDay);
    }

    /**
     * Tính lương theo giờ làm việc thực tế
     * 
     * @param hourlyRate Lương theo giờ
     * @param workHours  Số giờ làm việc
     * @return Lương theo giờ làm việc
     */
    public static double calculateWorkHoursSalary(double hourlyRate, double workHours) {
        return hourlyRate * workHours;
    }

    /**
     * Tính lương tăng ca
     * 
     * @param hourlyRate    Lương theo giờ
     * @param overtimeHours Số giờ tăng ca
     * @return Lương tăng ca
     */
    public static double calculateOvertimeSalary(double hourlyRate, double overtimeHours) {
        return hourlyRate * overtimeHours * OVERTIME_MULTIPLIER;
    }

    /**
     * Tính lương làm việc cuối tuần
     * 
     * @param hourlyRate   Lương theo giờ
     * @param weekendHours Số giờ làm việc cuối tuần
     * @return Lương làm việc cuối tuần
     */
    public static double calculateWeekendSalary(double hourlyRate, double weekendHours) {
        return hourlyRate * weekendHours * WEEKEND_MULTIPLIER;
    }

    /**
     * Tính lương làm việc ngày lễ
     * 
     * @param hourlyRate   Lương theo giờ
     * @param holidayHours Số giờ làm việc ngày lễ
     * @return Lương làm việc ngày lễ
     */
    public static double calculateHolidaySalary(double hourlyRate, double holidayHours) {
        return hourlyRate * holidayHours * HOLIDAY_MULTIPLIER;
    }

    /**
     * Tính tổng lương cơ bản (lương giờ + tăng ca)
     * 
     * @param hourlyRate    Lương theo giờ
     * @param workHours     Số giờ làm việc thường
     * @param overtimeHours Số giờ tăng ca
     * @return Tổng lương cơ bản
     */
    public static double calculateBasicSalary(double hourlyRate, double workHours, double overtimeHours) {
        double regularSalary = calculateWorkHoursSalary(hourlyRate, workHours);
        double overtimeSalary = calculateOvertimeSalary(hourlyRate, overtimeHours);
        return regularSalary + overtimeSalary;
    }

    /**
     * Tính tổng lương thô (bao gồm phụ cấp, thưởng)
     * 
     * @param basicSalary Lương cơ bản
     * @param allowance   Phụ cấp
     * @param bonus       Thưởng
     * @return Tổng lương thô
     */
    public static double calculateGrossSalary(double basicSalary, double allowance, double bonus) {
        return basicSalary + allowance + bonus;
    }

    /**
     * Tính bảo hiểm xã hội
     * 
     * @param grossSalary Lương thô
     * @return Số tiền bảo hiểm xã hội
     */
    public static double calculateSocialInsurance(double grossSalary) {
        return grossSalary * SOCIAL_INSURANCE_RATE;
    }

    /**
     * Tính bảo hiểm y tế
     * 
     * @param grossSalary Lương thô
     * @return Số tiền bảo hiểm y tế
     */
    public static double calculateHealthInsurance(double grossSalary) {
        return grossSalary * HEALTH_INSURANCE_RATE;
    }

    /**
     * Tính bảo hiểm thất nghiệp
     * 
     * @param grossSalary Lương thô
     * @return Số tiền bảo hiểm thất nghiệp
     */
    public static double calculateUnemploymentInsurance(double grossSalary) {
        return grossSalary * UNEMPLOYMENT_INSURANCE_RATE;
    }

    /**
     * Tính tổng các khoản bảo hiểm
     * 
     * @param grossSalary Lương thô
     * @return Tổng số tiền bảo hiểm
     */
    public static double calculateTotalInsurance(double grossSalary) {
        return calculateSocialInsurance(grossSalary) +
                calculateHealthInsurance(grossSalary) +
                calculateUnemploymentInsurance(grossSalary);
    }

    /**
     * Tính thuế thu nhập cá nhân (đơn giản hóa)
     * 
     * @param grossSalary Lương thô
     * @return Số tiền thuế thu nhập cá nhân
     */
    public static double calculatePersonalIncomeTax(double grossSalary) {
        if (grossSalary <= PERSONAL_INCOME_TAX_THRESHOLD) {
            return 0;
        }

        double taxableIncome = grossSalary - PERSONAL_INCOME_TAX_THRESHOLD;

        // Thuế suất đơn giản hóa (có thể điều chỉnh theo quy định thực tế)
        if (taxableIncome <= 5000000) { // 0-5 triệu
            return taxableIncome * 0.05;
        } else if (taxableIncome <= 10000000) { // 5-10 triệu
            return 250000 + (taxableIncome - 5000000) * 0.1;
        } else if (taxableIncome <= 18000000) { // 10-18 triệu
            return 750000 + (taxableIncome - 10000000) * 0.15;
        } else if (taxableIncome <= 32000000) { // 18-32 triệu
            return 1950000 + (taxableIncome - 18000000) * 0.2;
        } else if (taxableIncome <= 52000000) { // 32-52 triệu
            return 4750000 + (taxableIncome - 32000000) * 0.25;
        } else if (taxableIncome <= 80000000) { // 52-80 triệu
            return 9750000 + (taxableIncome - 52000000) * 0.3;
        } else { // Trên 80 triệu
            return 18150000 + (taxableIncome - 80000000) * 0.35;
        }
    }

    /**
     * Tính tổng các khoản khấu trừ
     * 
     * @param grossSalary Lương thô
     * @return Tổng số tiền khấu trừ
     */
    public static double calculateTotalDeductions(double grossSalary) {
        return calculateTotalInsurance(grossSalary) + calculatePersonalIncomeTax(grossSalary);
    }

    /**
     * Tính lương thực nhận
     * 
     * @param grossSalary Lương thô
     * @param deductions  Các khoản khấu trừ
     * @return Lương thực nhận
     */
    public static double calculateNetSalary(double grossSalary, double deductions) {
        return Math.max(0, grossSalary - deductions);
    }

    /**
     * Tính lương thực nhận (tự động tính khấu trừ)
     * 
     * @param grossSalary Lương thô
     * @return Lương thực nhận
     */
    public static double calculateNetSalary(double grossSalary) {
        double deductions = calculateTotalDeductions(grossSalary);
        return calculateNetSalary(grossSalary, deductions);
    }

    /**
     * Kiểm tra số có nằm trong khoảng không
     * 
     * @param number Số cần kiểm tra
     * @param min    Giá trị tối thiểu
     * @param max    Giá trị tối đa
     * @return true nếu nằm trong khoảng, false nếu không
     */
    public static boolean isInRange(double number, double min, double max) {
        return number >= min && number <= max;
    }

    /**
     * Chuyển đổi chuỗi thành số double an toàn
     * 
     * @param str          Chuỗi cần chuyển đổi
     * @param defaultValue Giá trị mặc định nếu chuyển đổi thất bại
     * @return Số double hoặc giá trị mặc định
     */
    public static double parseDouble(String str, double defaultValue) {
        if (str == null || str.trim().isEmpty()) {
            return defaultValue;
        }

        try {
            return Double.parseDouble(str.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /**
     * Chuyển đổi chuỗi thành số int an toàn
     * 
     * @param str          Chuỗi cần chuyển đổi
     * @param defaultValue Giá trị mặc định nếu chuyển đổi thất bại
     * @return Số int hoặc giá trị mặc định
     */
    public static int parseInt(String str, int defaultValue) {
        if (str == null || str.trim().isEmpty()) {
            return defaultValue;
        }

        try {
            return Integer.parseInt(str.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /**
     * Chuyển đổi chuỗi thành BigDecimal an toàn
     * 
     * @param str          Chuỗi cần chuyển đổi
     * @param defaultValue Giá trị mặc định nếu chuyển đổi thất bại
     * @return BigDecimal hoặc giá trị mặc định
     */
    public static BigDecimal parseBigDecimal(String str, BigDecimal defaultValue) {
        if (str == null || str.trim().isEmpty()) {
            return defaultValue;
        }

        try {
            return new BigDecimal(str.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /**
     * Tính phần trăm của một số
     * 
     * @param number     Số cần tính phần trăm
     * @param percentage Phần trăm (VD: 10 cho 10%)
     * @return Kết quả tính phần trăm
     */
    public static double calculatePercentage(double number, double percentage) {
        return (number * percentage) / 100;
    }

    /**
     * Tính tỷ lệ phần trăm giữa hai số
     * 
     * @param part  Phần
     * @param total Tổng
     * @return Tỷ lệ phần trăm (0-100)
     */
    public static double calculatePercentageRatio(double part, double total) {
        if (total == 0) {
            return 0;
        }
        return (part / total) * 100;
    }

    /**
     * Tính trung bình của danh sách số
     * 
     * @param numbers Danh sách số
     * @return Trung bình
     */
    public static double average(double... numbers) {
        if (numbers.length == 0) {
            return 0;
        }

        double sum = 0;
        for (double num : numbers) {
            sum += num;
        }
        return sum / numbers.length;
    }

    /**
     * Lấy giá trị lớn nhất trong danh sách
     * 
     * @param numbers Danh sách số
     * @return Số lớn nhất
     */
    public static double max(double... numbers) {
        if (numbers.length == 0) {
            return 0;
        }

        double max = numbers[0];
        for (double num : numbers) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    /**
     * Lấy giá trị nhỏ nhất trong danh sách
     * 
     * @param numbers Danh sách số
     * @return Số nhỏ nhất
     */
    public static double min(double... numbers) {
        if (numbers.length == 0) {
            return 0;
        }

        double min = numbers[0];
        for (double num : numbers) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }

    /**
     * Tính tổng của danh sách số
     * 
     * @param numbers Danh sách số
     * @return Tổng
     */
    public static double sum(double... numbers) {
        double sum = 0;
        for (double num : numbers) {
            sum += num;
        }
        return sum;
    }

    /**
     * Kiểm tra số có phải số chẵn không
     * 
     * @param number Số cần kiểm tra
     * @return true nếu là số chẵn, false nếu không
     */
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    /**
     * Kiểm tra số có phải số lẻ không
     * 
     * @param number Số cần kiểm tra
     * @return true nếu là số lẻ, false nếu không
     */
    public static boolean isOdd(int number) {
        return number % 2 != 0;
    }

    /**
     * Lấy giá trị tuyệt đối
     * 
     * @param number Số cần lấy giá trị tuyệt đối
     * @return Giá trị tuyệt đối
     */
    public static double abs(double number) {
        return Math.abs(number);
    }

    /**
     * Làm tròn số lên (ceil)
     * 
     * @param number Số cần làm tròn
     * @return Số đã làm tròn lên
     */
    public static double ceil(double number) {
        return Math.ceil(number);
    }

    /**
     * Làm tròn số xuống (floor)
     * 
     * @param number Số cần làm tròn
     * @return Số đã làm tròn xuống
     */
    public static double floor(double number) {
        return Math.floor(number);
    }
}
