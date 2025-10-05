package utils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * Lớp utility cho giao diện console của hệ thống chấm công
 * Hiển thị thông tin, menu và xử lý input từ người dùng
 */
public class ConsoleUI {

    private static final Scanner scanner = new Scanner(System.in);

    // Màu sắc cho console (không sử dụng icon)
    public enum MessageType {
        INFO, // Thông tin bình thường
        SUCCESS, // Thành công
        WARNING, // Cảnh báo
        ERROR, // Lỗi
        HEADER // Tiêu đề
    }

    // Formatter cho ngày tháng
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    /**
     * Hiển thị thông báo với màu sắc
     * 
     * @param message Thông báo
     * @param type    Loại thông báo
     */
    public static void displayMessage(String message, MessageType type) {
        String prefix = "";

        switch (type) {
            case SUCCESS:
                prefix = "[THANH CONG] ";
                break;
            case WARNING:
                prefix = "[CANH BAO] ";
                break;
            case ERROR:
                prefix = "[LOI] ";
                break;
            case HEADER:
                prefix = "[THONG TIN] ";
                break;
            default:
                prefix = "";
        }

        System.out.println(prefix + message);
    }

    /**
     * Hiển thị thông báo bình thường
     * 
     * @param message Thông báo
     */
    public static void displayMessage(String message) {
        displayMessage(message, MessageType.INFO);
    }

    /**
     * Hiển thị thông báo thành công
     * 
     * @param message Thông báo
     */
    public static void displaySuccess(String message) {
        displayMessage(message, MessageType.SUCCESS);
    }

    /**
     * Hiển thị thông báo cảnh báo
     * 
     * @param message Thông báo
     */
    public static void displayWarning(String message) {
        displayMessage(message, MessageType.WARNING);
    }

    /**
     * Hiển thị thông báo lỗi
     * 
     * @param message Thông báo
     */
    public static void displayError(String message) {
        displayMessage(message, MessageType.ERROR);
    }

    /**
     * Hiển thị tiêu đề với viền bo đẹp
     * 
     * @param title Tiêu đề
     */
    public static void displayHeader(String title) {
        System.out.println();
        int width = Math.max(title.length() + 4, 60);

        // Dòng trên
        System.out.println("┌" + "─".repeat(width - 2) + "┐");

        // Dòng tiêu đề
        int padding = (width - title.length() - 2) / 2;
        String paddedTitle = "│" + " ".repeat(padding) + title + " ".repeat(width - title.length() - 2 - padding) + "│";
        System.out.println(paddedTitle);

        // Dòng dưới
        System.out.println("└" + "─".repeat(width - 2) + "┘");
    }

    /**
     * Hiển thị phân cách với viền bo
     * 
     * @param length Độ dài đường kẻ
     */
    public static void displaySeparator(int length) {
        System.out.println("├" + "─".repeat(length - 2) + "┤");
    }

    /**
     * Hiển thị phân cách mặc định
     */
    public static void displaySeparator() {
        displaySeparator(60);
    }

    /**
     * Chờ người dùng nhấn Enter để tiếp tục
     */
    public static void waitForEnter() {
        displayMessage("Nhan Enter de tiep tuc...");
        scanner.nextLine();
    }

    /**
     * Đọc chuỗi từ người dùng
     * 
     * @param prompt Thông báo nhắc nhập
     * @return Chuỗi người dùng nhập
     */
    public static String readString(String prompt) {
        System.out.print(prompt + ": ");
        return scanner.nextLine().trim();
    }

    /**
     * Đọc chuỗi bắt buộc từ người dùng
     * 
     * @param prompt    Thông báo nhắc nhập
     * @param fieldName Tên trường (để hiển thị lỗi)
     * @return Chuỗi người dùng nhập
     */
    public static String readRequiredString(String prompt, String fieldName) {
        String input;
        do {
            input = readString(prompt);
            if (input.isEmpty()) {
                displayError(fieldName + " khong duoc rong!");
            }
        } while (input.isEmpty());
        return input;
    }

    /**
     * Đọc tên từ người dùng với validation
     * 
     * @param prompt Thông báo nhắc nhập
     * @return Tên hợp lệ
     */
    public static String readName(String prompt) {
        String name;
        do {
            name = readString(prompt);
            if (!name.isEmpty() && !ValidationUtils.isValidName(name)) {
                displayError("Ten khong hop le! Vui long nhap ten co 2-100 ky tu va chi chua chu cai!");
            }
        } while (!name.isEmpty() && !ValidationUtils.isValidName(name));
        return name;
    }

    /**
     * Đọc tên bắt buộc từ người dùng với validation
     * 
     * @param prompt Thông báo nhắc nhập
     * @return Tên hợp lệ
     */
    public static String readRequiredName(String prompt) {
        String name;
        do {
            name = readString(prompt);
            if (name.isEmpty()) {
                displayError("Ten khong duoc rong!");
            } else if (!ValidationUtils.isValidName(name)) {
                displayError("Ten khong hop le! Vui long nhap ten co 2-100 ky tu va chi chua chu cai!");
            }
        } while (name.isEmpty() || !ValidationUtils.isValidName(name));
        return name;
    }

    /**
     * Đọc mã nhân viên từ người dùng với validation
     * 
     * @param prompt Thông báo nhắc nhập
     * @return Mã nhân viên hợp lệ
     */
    public static String readEmployeeCode(String prompt) {
        String code;
        do {
            code = readString(prompt);
            if (!code.isEmpty() && !ValidationUtils.isValidEmployeeCode(code)) {
                displayError("Ma nhan vien khong hop le! Vui long nhap theo dinh dang NV + 4-6 chu so (VD: NV1234)!");
            }
        } while (!code.isEmpty() && !ValidationUtils.isValidEmployeeCode(code));
        return ValidationUtils.normalizeEmployeeCode(code);
    }

    /**
     * Đọc mã nhân viên bắt buộc từ người dùng với validation
     * 
     * @param prompt Thông báo nhắc nhập
     * @return Mã nhân viên hợp lệ
     */
    public static String readRequiredEmployeeCode(String prompt) {
        String code;
        do {
            code = readString(prompt);
            if (code.isEmpty()) {
                displayError("Ma nhan vien khong duoc rong!");
            } else if (!ValidationUtils.isValidEmployeeCode(code)) {
                displayError("Ma nhan vien khong hop le! Vui long nhap theo dinh dang NV + 4-6 chu so (VD: NV1234)!");
            }
        } while (code.isEmpty() || !ValidationUtils.isValidEmployeeCode(code));
        return ValidationUtils.normalizeEmployeeCode(code);
    }

    /**
     * Đọc số nguyên từ người dùng
     * 
     * @param prompt Thông báo nhắc nhập
     * @return Số nguyên người dùng nhập
     */
    public static Integer readInteger(String prompt) {
        while (true) {
            try {
                String input = readString(prompt);
                if (input.isEmpty()) {
                    return null;
                }
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                displayError("Vui long nhap so nguyen hop le!");
            }
        }
    }

    /**
     * Đọc số nguyên bắt buộc từ người dùng
     * 
     * @param prompt    Thông báo nhắc nhập
     * @param fieldName Tên trường (để hiển thị lỗi)
     * @return Số nguyên người dùng nhập
     */
    public static Integer readRequiredInteger(String prompt, String fieldName) {
        Integer value;
        do {
            value = readInteger(prompt);
            if (value == null) {
                displayError(fieldName + " khong duoc rong!");
            }
        } while (value == null);
        return value;
    }

    /**
     * Đọc số nguyên dương từ người dùng
     * 
     * @param prompt    Thông báo nhắc nhập
     * @param fieldName Tên trường (để hiển thị lỗi)
     * @return Số nguyên dương người dùng nhập
     */
    public static Integer readPositiveInteger(String prompt, String fieldName) {
        Integer value;
        do {
            value = readRequiredInteger(prompt, fieldName);
            if (value <= 0) {
                displayError(fieldName + " phai la so duong!");
            }
        } while (value <= 0);
        return value;
    }

    /**
     * Đọc tháng từ người dùng (1-12)
     * 
     * @param prompt Thông báo nhắc nhập
     * @return Số tháng hợp lệ
     */
    public static Integer readMonth(String prompt) {
        Integer month;
        do {
            month = readInteger(prompt);
            if (month != null && !ValidationUtils.isValidMonth(month)) {
                displayError("Thang phai tu 1 den 12!");
            }
        } while (month != null && !ValidationUtils.isValidMonth(month));
        return month;
    }

    /**
     * Đọc năm từ người dùng (2000-2100)
     * 
     * @param prompt Thông báo nhắc nhập
     * @return Số năm hợp lệ
     */
    public static Integer readYear(String prompt) {
        Integer year;
        do {
            year = readInteger(prompt);
            if (year != null && !ValidationUtils.isValidYear(year)) {
                displayError("Nam phai tu 2000 den 2100!");
            }
        } while (year != null && !ValidationUtils.isValidYear(year));
        return year;
    }

    /**
     * Đọc số thực từ người dùng
     * 
     * @param prompt Thông báo nhắc nhập
     * @return Số thực người dùng nhập
     */
    public static BigDecimal readBigDecimal(String prompt) {
        while (true) {
            try {
                String input = readString(prompt);
                if (input.isEmpty()) {
                    return null;
                }
                return new BigDecimal(input);
            } catch (NumberFormatException e) {
                displayError("Vui long nhap so thuc hop le!");
            }
        }
    }

    /**
     * Đọc số thực dương từ người dùng
     * 
     * @param prompt    Thông báo nhắc nhập
     * @param fieldName Tên trường (để hiển thị lỗi)
     * @return Số thực dương người dùng nhập
     */
    public static BigDecimal readPositiveBigDecimal(String prompt, String fieldName) {
        BigDecimal value;
        do {
            value = readBigDecimal(prompt);
            if (value == null) {
                displayError(fieldName + " khong duoc rong!");
            } else if (value.compareTo(BigDecimal.ZERO) <= 0) {
                displayError(fieldName + " phai la so duong!");
            }
        } while (value == null || value.compareTo(BigDecimal.ZERO) <= 0);
        return value;
    }

    /**
     * Đọc lương từ người dùng với validation
     * 
     * @param prompt Thông báo nhắc nhập
     * @return Lương hợp lệ
     */
    public static BigDecimal readSalary(String prompt) {
        BigDecimal salary;
        do {
            salary = readBigDecimal(prompt);
            if (salary != null && !ValidationUtils.isValidSalary(salary.doubleValue())) {
                displayError("Luong phai tu 1,000,000 den 100,000,000 VND!");
            }
        } while (salary != null && !ValidationUtils.isValidSalary(salary.doubleValue()));
        return salary;
    }

    /**
     * Đọc email từ người dùng
     * 
     * @param prompt Thông báo nhắc nhập
     * @return Email người dùng nhập
     */
    public static String readEmail(String prompt) {
        String email;
        do {
            email = readString(prompt);
            if (!email.isEmpty() && !ValidationUtils.isValidEmail(email)) {
                displayError("Email khong hop le!");
            }
        } while (!email.isEmpty() && !ValidationUtils.isValidEmail(email));
        return ValidationUtils.normalizeEmail(email);
    }

    /**
     * Đọc số điện thoại từ người dùng
     * 
     * @param prompt Thông báo nhắc nhập
     * @return Số điện thoại người dùng nhập
     */
    public static String readPhone(String prompt) {
        String phone;
        do {
            phone = readString(prompt);
            if (!phone.isEmpty() && !ValidationUtils.isValidPhone(phone)) {
                displayError("So dien thoai khong hop le! Vui long nhap so dien thoai Viet Nam!");
            }
        } while (!phone.isEmpty() && !ValidationUtils.isValidPhone(phone));
        return ValidationUtils.normalizePhone(phone);
    }

    /**
     * Đọc ngày từ người dùng (format dd/MM/yyyy)
     * 
     * @param prompt Thông báo nhắc nhập
     * @return LocalDate hoặc null
     */
    public static LocalDate readDate(String prompt) {
        String dateStr;
        LocalDate date;
        do {
            dateStr = readString(prompt + " (dd/MM/yyyy)");
            if (dateStr.isEmpty()) {
                return null;
            }
            date = DateUtils.parseDate(dateStr);
            if (date == null) {
                displayError("Ngay khong hop le! Vui long nhap theo dinh dang dd/MM/yyyy!");
            }
        } while (date == null);
        return date;
    }

    /**
     * Đọc thời gian từ người dùng (format HH:mm)
     * 
     * @param prompt Thông báo nhắc nhập
     * @return LocalTime hoặc null
     */
    public static LocalTime readTime(String prompt) {
        String timeStr;
        LocalTime time;
        do {
            timeStr = readString(prompt + " (HH:mm)");
            if (timeStr.isEmpty()) {
                return null;
            }
            time = DateUtils.parseTime(timeStr);
            if (time == null) {
                displayError("Thoi gian khong hop le! Vui long nhap theo dinh dang HH:mm!");
            }
        } while (time == null);
        return time;
    }

    /**
     * Đọc lựa chọn Yes/No từ người dùng
     * 
     * @param prompt Thông báo nhắc nhập
     * @return true nếu chọn Yes, false nếu chọn No
     */
    public static boolean readYesNo(String prompt) {
        String input;
        do {
            input = readString(prompt + " (y/n)").toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                return true;
            } else if (input.equals("n") || input.equals("no")) {
                return false;
            } else {
                displayError("Vui long nhap y (yes) hoac n (no)!");
            }
        } while (true);
    }

    /**
     * Hiển thị menu với viền bo đẹp và đọc lựa chọn
     * 
     * @param title   Tiêu đề menu
     * @param options Các lựa chọn
     * @return Số thứ tự lựa chọn
     */
    public static int displayMenu(String title, String... options) {
        // Tính toán độ rộng menu - căn giữa với header
        int headerWidth = Math.max("HE THONG QUAN LY CHAM CONG VA TINH LUONG".length() + 4, 60);
        int maxOptionLength = title.length();
        for (String option : options) {
            maxOptionLength = Math.max(maxOptionLength, option.length() + 4); // +4 cho "1. "
        }
        maxOptionLength = Math.max(maxOptionLength + 6, headerWidth); // Sử dụng cùng độ rộng với header

        // Viền trên
        System.out.println("┌" + "─".repeat(maxOptionLength - 2) + "┐");

        // Tiêu đề
        int titlePadding = (maxOptionLength - title.length() - 2) / 2;
        String paddedTitle = "│" + " ".repeat(titlePadding) + title
                + " ".repeat(maxOptionLength - title.length() - 2 - titlePadding) + "│";
        System.out.println(paddedTitle);

        // Đường kẻ ngắn
        System.out.println("├" + "─".repeat(maxOptionLength - 2) + "┤");

        // Các lựa chọn
        for (int i = 0; i < options.length; i++) {
            String optionText = (i + 1) + ". " + options[i];
            String paddedOption = "│ " + optionText + " ".repeat(maxOptionLength - optionText.length() - 3) + "│";
            System.out.println(paddedOption);
        }

        // Đường kẻ ngắn
        System.out.println("├" + "─".repeat(maxOptionLength - 2) + "┤");

        // Lựa chọn thoát
        String exitText = "0. Thoat";
        String paddedExit = "│ " + exitText + " ".repeat(maxOptionLength - exitText.length() - 3) + "│";
        System.out.println(paddedExit);

        // Viền dưới
        System.out.println("└" + "─".repeat(maxOptionLength - 2) + "┘");
        System.out.println();

        Integer choice;
        do {
            choice = readInteger("Nhap lua chon (0-" + options.length + ")");
            if (choice == null) {
                displayError("Vui long nhap so!");
            } else if (choice < 0 || choice > options.length) {
                displayError("Lua chon khong hop le! Vui long chon tu 0 den " + options.length);
            }
        } while (choice == null || choice < 0 || choice > options.length);

        return choice;
    }

    /**
     * Hiển thị bảng dữ liệu với viền bo đẹp
     * 
     * @param headers Tiêu đề các cột
     * @param rows    Các hàng dữ liệu
     */
    public static void displayTable(String[] headers, String[][] rows) {
        if (headers == null || headers.length == 0) {
            return;
        }

        // Tính độ rộng của mỗi cột
        int[] columnWidths = new int[headers.length];
        for (int i = 0; i < headers.length; i++) {
            columnWidths[i] = headers[i].length();
        }

        if (rows != null) {
            for (String[] row : rows) {
                for (int i = 0; i < Math.min(row.length, headers.length); i++) {
                    if (row[i] != null && row[i].length() > columnWidths[i]) {
                        columnWidths[i] = row[i].length();
                    }
                }
            }
        }

        // Tính tổng độ rộng bảng (để debug nếu cần)
        // int totalWidth = headers.length + 1; // +1 cho các viền
        // for (int width : columnWidths) {
        // totalWidth += width + 2; // +2 cho padding
        // }

        // Viền trên
        System.out.print("┌");
        for (int i = 0; i < headers.length; i++) {
            System.out.print("─".repeat(columnWidths[i] + 2));
            if (i < headers.length - 1) {
                System.out.print("┬");
            }
        }
        System.out.println("┐");

        // Tiêu đề
        System.out.print("│");
        for (int i = 0; i < headers.length; i++) {
            System.out.printf(" %-" + columnWidths[i] + "s │", headers[i]);
        }
        System.out.println();

        // Đường kẻ ngắn dưới tiêu đề
        System.out.print("├");
        for (int i = 0; i < headers.length; i++) {
            System.out.print("─".repeat(columnWidths[i] + 2));
            if (i < headers.length - 1) {
                System.out.print("┼");
            }
        }
        System.out.println("┤");

        // Hiển thị dữ liệu
        if (rows != null) {
            for (String[] row : rows) {
                System.out.print("│");
                for (int i = 0; i < headers.length; i++) {
                    String cellValue = (i < row.length && row[i] != null) ? row[i] : "";
                    System.out.printf(" %-" + columnWidths[i] + "s │", cellValue);
                }
                System.out.println();
            }
        }

        // Viền dưới
        System.out.print("└");
        for (int i = 0; i < headers.length; i++) {
            System.out.print("─".repeat(columnWidths[i] + 2));
            if (i < headers.length - 1) {
                System.out.print("┴");
            }
        }
        System.out.println("┘");
    }

    /**
     * Hiển thị thông tin trong khung đẹp
     * 
     * @param title Tiêu đề
     * @param lines Các dòng thông tin
     */
    public static void displayInfoBox(String title, String... lines) {
        if (lines == null || lines.length == 0) {
            return;
        }

        // Tính độ rộng tối đa
        int maxWidth = title.length() + 4;
        for (String line : lines) {
            maxWidth = Math.max(maxWidth, line.length() + 4);
        }
        maxWidth = Math.max(maxWidth, 60);

        // Viền trên
        System.out.println("┌" + "─".repeat(maxWidth - 2) + "┐");

        // Tiêu đề
        int titlePadding = (maxWidth - title.length() - 2) / 2;
        String paddedTitle = "│" + " ".repeat(titlePadding) + title
                + " ".repeat(maxWidth - title.length() - 2 - titlePadding) + "│";
        System.out.println(paddedTitle);

        // Đường kẻ ngắn
        System.out.println("├" + "─".repeat(maxWidth - 2) + "┤");

        // Các dòng thông tin
        for (String line : lines) {
            String paddedLine = "│ " + line + " ".repeat(maxWidth - line.length() - 3) + "│";
            System.out.println(paddedLine);
        }

        // Viền dưới
        System.out.println("└" + "─".repeat(maxWidth - 2) + "┘");
        System.out.println();
    }

    /**
     * Định dạng số tiền
     * 
     * @param amount Số tiền
     * @return Chuỗi số tiền đã định dạng
     */
    public static String formatCurrency(BigDecimal amount) {
        if (amount == null) {
            return "0 VND";
        }
        return NumberUtils.formatCurrencyWithSymbol(amount);
    }

    /**
     * Định dạng ngày tháng
     * 
     * @param dateTime Thời gian
     * @return Chuỗi thời gian đã định dạng
     */
    public static String formatDateTime(LocalDateTime dateTime) {
        if (dateTime == null) {
            return "";
        }
        return dateTime.format(DATETIME_FORMATTER);
    }

    /**
     * Định dạng ngày
     * 
     * @param dateTime Thời gian
     * @return Chuỗi ngày đã định dạng
     */
    public static String formatDate(LocalDateTime dateTime) {
        if (dateTime == null) {
            return "";
        }
        return dateTime.format(DATE_FORMATTER);
    }

    /**
     * Định dạng thời gian
     * 
     * @param time Thời gian
     * @return Chuỗi thời gian đã định dạng
     */
    public static String formatTime(LocalTime time) {
        if (time == null) {
            return "";
        }
        return time.format(TIME_FORMATTER);
    }

    /**
     * Xóa màn hình console (không hỗ trợ trên tất cả terminal)
     */
    public static void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            // Nếu không thể xóa màn hình, chỉ hiển thị nhiều dòng trắng
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }

    /**
     * Hiển thị bảng dữ liệu với sắp xếp theo ID giảm dần
     * 
     * @param headers Tiêu đề các cột
     * @param rows    Các hàng dữ liệu
     */
    public static void displayTableSortedById(String[] headers, String[][] rows) {
        if (rows == null || rows.length == 0) {
            displayTable(headers, rows);
            return;
        }

        // Sắp xếp theo ID giảm dần (cột đầu tiên)
        String[][] sortedRows = rows.clone();
        java.util.Arrays.sort(sortedRows, (a, b) -> {
            try {
                int idA = Integer.parseInt(a[0]);
                int idB = Integer.parseInt(b[0]);
                return Integer.compare(idB, idA); // Giảm dần
            } catch (NumberFormatException e) {
                return 0;
            }
        });

        displayTable(headers, sortedRows);
    }

    /**
     * Đóng scanner
     */
    public static void close() {
        scanner.close();
    }
}
