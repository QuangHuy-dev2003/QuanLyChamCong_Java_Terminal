package utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.time.DayOfWeek;

/**
 * Lớp tiện ích chứa các phương thức xử lý ngày tháng và thời gian cho hệ thống
 * chấm công
 * Tất cả methods đều là static để có thể gọi trực tiếp mà không cần tạo
 * instance
 */
public class DateUtils {

    // Các format pattern cho ngày tháng
    public static final String DATE_FORMAT = "dd/MM/yyyy";
    public static final String DATETIME_FORMAT = "dd/MM/yyyy HH:mm:ss";
    public static final String DATE_FORMAT_DB = "yyyy-MM-dd";
    public static final String DATETIME_FORMAT_DB = "yyyy-MM-dd HH:mm:ss";
    public static final String TIME_FORMAT = "HH:mm";
    public static final String MONTH_YEAR_FORMAT = "MM/yyyy";
    public static final String YEAR_FORMAT = "yyyy";

    // DateTimeFormatter objects
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern(DATE_FORMAT);
    private static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern(DATETIME_FORMAT);
    private static final DateTimeFormatter DATE_FORMATTER_DB = DateTimeFormatter.ofPattern(DATE_FORMAT_DB);
    private static final DateTimeFormatter DATETIME_FORMATTER_DB = DateTimeFormatter.ofPattern(DATETIME_FORMAT_DB);
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern(TIME_FORMAT);
    private static final DateTimeFormatter MONTH_YEAR_FORMATTER = DateTimeFormatter.ofPattern(MONTH_YEAR_FORMAT);

    /**
     * Lấy ngày hiện tại
     * 
     * @return LocalDate của ngày hiện tại
     */
    public static LocalDate getCurrentDate() {
        return LocalDate.now();
    }

    /**
     * Lấy thời gian hiện tại
     * 
     * @return LocalDateTime của thời gian hiện tại
     */
    public static LocalDateTime getCurrentDateTime() {
        return LocalDateTime.now();
    }

    /**
     * Lấy thời gian hiện tại (chỉ giờ phút)
     * 
     * @return LocalTime của thời gian hiện tại
     */
    public static LocalTime getCurrentTime() {
        return LocalTime.now();
    }

    /**
     * Chuyển đổi LocalDate thành chuỗi theo format dd/MM/yyyy
     * 
     * @param date LocalDate cần chuyển đổi
     * @return Chuỗi ngày tháng đã format
     */
    public static String formatDate(LocalDate date) {
        if (date == null) {
            return "";
        }
        return date.format(DATE_FORMATTER);
    }

    /**
     * Chuyển đổi LocalDateTime thành chuỗi theo format dd/MM/yyyy HH:mm:ss
     * 
     * @param dateTime LocalDateTime cần chuyển đổi
     * @return Chuỗi ngày tháng giờ phút giây đã format
     */
    public static String formatDateTime(LocalDateTime dateTime) {
        if (dateTime == null) {
            return "";
        }
        return dateTime.format(DATETIME_FORMATTER);
    }

    /**
     * Chuyển đổi LocalTime thành chuỗi theo format HH:mm
     * 
     * @param time LocalTime cần chuyển đổi
     * @return Chuỗi thời gian đã format
     */
    public static String formatTime(LocalTime time) {
        if (time == null) {
            return "";
        }
        return time.format(TIME_FORMATTER);
    }

    /**
     * Chuyển đổi LocalDate thành chuỗi theo format MM/yyyy
     * 
     * @param date LocalDate cần chuyển đổi
     * @return Chuỗi tháng/năm đã format
     */
    public static String formatMonthYear(LocalDate date) {
        if (date == null) {
            return "";
        }
        return date.format(MONTH_YEAR_FORMATTER);
    }

    /**
     * Chuyển đổi LocalDate thành chuỗi theo format yyyy-MM-dd (cho database)
     * 
     * @param date LocalDate cần chuyển đổi
     * @return Chuỗi ngày tháng theo format database
     */
    public static String formatDateForDB(LocalDate date) {
        if (date == null) {
            return "";
        }
        return date.format(DATE_FORMATTER_DB);
    }

    /**
     * Chuyển đổi LocalDateTime thành chuỗi theo format yyyy-MM-dd HH:mm:ss (cho
     * database)
     * 
     * @param dateTime LocalDateTime cần chuyển đổi
     * @return Chuỗi ngày tháng giờ phút giây theo format database
     */
    public static String formatDateTimeForDB(LocalDateTime dateTime) {
        if (dateTime == null) {
            return "";
        }
        return dateTime.format(DATETIME_FORMATTER_DB);
    }

    /**
     * Parse chuỗi thành LocalDate theo format dd/MM/yyyy
     * 
     * @param dateString Chuỗi ngày tháng cần parse
     * @return LocalDate nếu parse thành công, null nếu thất bại
     */
    public static LocalDate parseDate(String dateString) {
        if (dateString == null || dateString.trim().isEmpty()) {
            return null;
        }

        try {
            return LocalDate.parse(dateString.trim(), DATE_FORMATTER);
        } catch (DateTimeParseException e) {
            System.out.println("Loi khi parse ngay: " + e.getMessage());
            return null;
        }
    }

    /**
     * Parse chuỗi thành LocalDateTime theo format dd/MM/yyyy HH:mm:ss
     * 
     * @param dateTimeString Chuỗi ngày tháng giờ phút giây cần parse
     * @return LocalDateTime nếu parse thành công, null nếu thất bại
     */
    public static LocalDateTime parseDateTime(String dateTimeString) {
        if (dateTimeString == null || dateTimeString.trim().isEmpty()) {
            return null;
        }

        try {
            return LocalDateTime.parse(dateTimeString.trim(), DATETIME_FORMATTER);
        } catch (DateTimeParseException e) {
            System.out.println("Loi khi parse ngay gio: " + e.getMessage());
            return null;
        }
    }

    /**
     * Parse chuỗi thành LocalTime theo format HH:mm
     * 
     * @param timeString Chuỗi thời gian cần parse
     * @return LocalTime nếu parse thành công, null nếu thất bại
     */
    public static LocalTime parseTime(String timeString) {
        if (timeString == null || timeString.trim().isEmpty()) {
            return null;
        }

        try {
            return LocalTime.parse(timeString.trim(), TIME_FORMATTER);
        } catch (DateTimeParseException e) {
            System.out.println("Loi khi parse thoi gian: " + e.getMessage());
            return null;
        }
    }

    /**
     * Parse chuỗi thành LocalDate theo format yyyy-MM-dd (từ database)
     * 
     * @param dateString Chuỗi ngày tháng từ database
     * @return LocalDate nếu parse thành công, null nếu thất bại
     */
    public static LocalDate parseDateFromDB(String dateString) {
        if (dateString == null || dateString.trim().isEmpty()) {
            return null;
        }

        try {
            return LocalDate.parse(dateString.trim(), DATE_FORMATTER_DB);
        } catch (DateTimeParseException e) {
            System.out.println("Loi khi parse ngay tu DB: " + e.getMessage());
            return null;
        }
    }

    /**
     * Parse chuỗi thành LocalDateTime theo format yyyy-MM-dd HH:mm:ss (từ database)
     * 
     * @param dateTimeString Chuỗi ngày tháng giờ phút giây từ database
     * @return LocalDateTime nếu parse thành công, null nếu thất bại
     */
    public static LocalDateTime parseDateTimeFromDB(String dateTimeString) {
        if (dateTimeString == null || dateTimeString.trim().isEmpty()) {
            return null;
        }

        try {
            return LocalDateTime.parse(dateTimeString.trim(), DATETIME_FORMATTER_DB);
        } catch (DateTimeParseException e) {
            System.out.println("Loi khi parse ngay gio tu DB: " + e.getMessage());
            return null;
        }
    }

    /**
     * Parse chuỗi thành LocalTime từ database (HH:mm:ss hoặc HH:mm)
     * 
     * @param timeString Chuỗi thời gian từ database
     * @return LocalTime nếu parse thành công, null nếu thất bại
     */
    public static LocalTime parseTimeFromDB(String timeString) {
        if (timeString == null || timeString.trim().isEmpty()) {
            return null;
        }

        try {
            // Thử parse với format HH:mm:ss trước
            return LocalTime.parse(timeString.trim());
        } catch (DateTimeParseException e) {
            try {
                // Nếu không được, thử với format HH:mm
                return LocalTime.parse(timeString.trim(), TIME_FORMATTER);
            } catch (DateTimeParseException e2) {
                System.out.println("Loi khi parse thoi gian tu DB: " + e2.getMessage());
                return null;
            }
        }
    }

    /**
     * Kiểm tra ngày có hợp lệ không (theo format dd/MM/yyyy)
     * 
     * @param dateString Chuỗi ngày tháng cần kiểm tra
     * @return true nếu ngày hợp lệ, false nếu không
     */
    public static boolean isValidDate(String dateString) {
        return parseDate(dateString) != null;
    }

    /**
     * Kiểm tra ngày giờ có hợp lệ không (theo format dd/MM/yyyy HH:mm:ss)
     * 
     * @param dateTimeString Chuỗi ngày tháng giờ phút giây cần kiểm tra
     * @return true nếu ngày giờ hợp lệ, false nếu không
     */
    public static boolean isValidDateTime(String dateTimeString) {
        return parseDateTime(dateTimeString) != null;
    }

    /**
     * Kiểm tra thời gian có hợp lệ không (theo format HH:mm)
     * 
     * @param timeString Chuỗi thời gian cần kiểm tra
     * @return true nếu thời gian hợp lệ, false nếu không
     */
    public static boolean isValidTime(String timeString) {
        return parseTime(timeString) != null;
    }

    /**
     * Tính số ngày giữa hai ngày
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Số ngày giữa hai ngày
     */
    public static long daysBetween(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            return 0;
        }
        return ChronoUnit.DAYS.between(startDate, endDate);
    }

    /**
     * Tính số giờ giữa hai thời điểm
     * 
     * @param startTime Thời gian bắt đầu
     * @param endTime   Thời gian kết thúc
     * @return Số giờ giữa hai thời điểm
     */
    public static double hoursBetween(LocalTime startTime, LocalTime endTime) {
        if (startTime == null || endTime == null) {
            return 0;
        }

        long minutes = ChronoUnit.MINUTES.between(startTime, endTime);
        return minutes / 60.0;
    }

    /**
     * Tính số giờ làm việc trong ngày (trừ thời gian nghỉ)
     * 
     * @param checkInTime  Thời gian vào ca
     * @param checkOutTime Thời gian tan ca
     * @param breakStart   Thời gian bắt đầu nghỉ
     * @param breakEnd     Thời gian kết thúc nghỉ
     * @return Số giờ làm việc thực tế
     */
    public static double calculateWorkHours(LocalTime checkInTime, LocalTime checkOutTime,
            LocalTime breakStart, LocalTime breakEnd) {
        if (checkInTime == null || checkOutTime == null) {
            return 0;
        }

        double totalHours = hoursBetween(checkInTime, checkOutTime);

        // Trừ thời gian nghỉ nếu có
        if (breakStart != null && breakEnd != null) {
            double breakHours = hoursBetween(breakStart, breakEnd);
            totalHours -= breakHours;
        }

        return Math.max(0, totalHours); // Không cho phép số giờ âm
    }

    /**
     * Kiểm tra ngày có phải trong quá khứ không
     * 
     * @param date Ngày cần kiểm tra
     * @return true nếu ngày trong quá khứ, false nếu không
     */
    public static boolean isPastDate(LocalDate date) {
        if (date == null) {
            return false;
        }
        return date.isBefore(getCurrentDate());
    }

    /**
     * Kiểm tra ngày có phải trong tương lai không
     * 
     * @param date Ngày cần kiểm tra
     * @return true nếu ngày trong tương lai, false nếu không
     */
    public static boolean isFutureDate(LocalDate date) {
        if (date == null) {
            return false;
        }
        return date.isAfter(getCurrentDate());
    }

    /**
     * Kiểm tra ngày có phải hôm nay không
     * 
     * @param date Ngày cần kiểm tra
     * @return true nếu ngày là hôm nay, false nếu không
     */
    public static boolean isToday(LocalDate date) {
        if (date == null) {
            return false;
        }
        return date.equals(getCurrentDate());
    }

    /**
     * Kiểm tra ngày có phải cuối tuần không (thứ 7 hoặc chủ nhật)
     * 
     * @param date Ngày cần kiểm tra
     * @return true nếu là cuối tuần, false nếu không
     */
    public static boolean isWeekend(LocalDate date) {
        if (date == null) {
            return false;
        }
        DayOfWeek dayOfWeek = date.getDayOfWeek();
        return dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY;
    }

    /**
     * Kiểm tra ngày có phải ngày làm việc không (thứ 2 đến thứ 6)
     * 
     * @param date Ngày cần kiểm tra
     * @return true nếu là ngày làm việc, false nếu không
     */
    public static boolean isWorkingDay(LocalDate date) {
        return !isWeekend(date);
    }

    /**
     * Lấy ngày đầu tiên của tháng
     * 
     * @param year  Năm
     * @param month Tháng
     * @return Ngày đầu tiên của tháng
     */
    public static LocalDate getFirstDayOfMonth(int year, int month) {
        return LocalDate.of(year, month, 1);
    }

    /**
     * Lấy ngày cuối cùng của tháng
     * 
     * @param year  Năm
     * @param month Tháng
     * @return Ngày cuối cùng của tháng
     */
    public static LocalDate getLastDayOfMonth(int year, int month) {
        return LocalDate.of(year, month, 1).withDayOfMonth(
                LocalDate.of(year, month, 1).lengthOfMonth());
    }

    /**
     * Lấy ngày đầu tiên của năm
     * 
     * @param year Năm
     * @return Ngày đầu tiên của năm
     */
    public static LocalDate getFirstDayOfYear(int year) {
        return LocalDate.of(year, 1, 1);
    }

    /**
     * Lấy ngày cuối cùng của năm
     * 
     * @param year Năm
     * @return Ngày cuối cùng của năm
     */
    public static LocalDate getLastDayOfYear(int year) {
        return LocalDate.of(year, 12, 31);
    }

    /**
     * Tính số ngày làm việc trong tháng (không tính cuối tuần)
     * 
     * @param year  Năm
     * @param month Tháng
     * @return Số ngày làm việc
     */
    public static int getWorkingDaysInMonth(int year, int month) {
        LocalDate firstDay = getFirstDayOfMonth(year, month);
        LocalDate lastDay = getLastDayOfMonth(year, month);

        int workingDays = 0;
        LocalDate current = firstDay;

        while (!current.isAfter(lastDay)) {
            if (isWorkingDay(current)) {
                workingDays++;
            }
            current = current.plusDays(1);
        }

        return workingDays;
    }

    /**
     * Lấy tên tháng bằng tiếng Việt
     * 
     * @param month Số tháng (1-12)
     * @return Tên tháng bằng tiếng Việt
     */
    public static String getMonthNameInVietnamese(int month) {
        String[] monthNames = {
                "", "Thang 1", "Thang 2", "Thang 3", "Thang 4",
                "Thang 5", "Thang 6", "Thang 7", "Thang 8",
                "Thang 9", "Thang 10", "Thang 11", "Thang 12"
        };

        if (month >= 1 && month <= 12) {
            return monthNames[month];
        }
        return "";
    }

    /**
     * Lấy tên ngày trong tuần bằng tiếng Việt
     * 
     * @param date Ngày cần lấy tên
     * @return Tên ngày trong tuần bằng tiếng Việt
     */
    public static String getDayOfWeekInVietnamese(LocalDate date) {
        if (date == null) {
            return "";
        }

        DayOfWeek dayOfWeek = date.getDayOfWeek();
        String[] dayNames = {
                "Chu Nhat", "Thu Hai", "Thu Ba", "Thu Tu",
                "Thu Nam", "Thu Sau", "Thu Bay"
        };

        return dayNames[dayOfWeek.getValue() % 7];
    }

    /**
     * Tạo LocalDateTime từ LocalDate và LocalTime
     * 
     * @param date Ngày
     * @param time Thời gian
     * @return LocalDateTime
     */
    public static LocalDateTime createDateTime(LocalDate date, LocalTime time) {
        if (date == null || time == null) {
            return null;
        }
        return LocalDateTime.of(date, time);
    }

    /**
     * Kiểm tra thời gian có nằm trong ca làm việc không
     * 
     * @param time       Thời gian cần kiểm tra
     * @param shiftStart Thời gian bắt đầu ca
     * @param shiftEnd   Thời gian kết thúc ca
     * @return true nếu thời gian nằm trong ca làm việc
     */
    public static boolean isTimeInShift(LocalTime time, LocalTime shiftStart, LocalTime shiftEnd) {
        if (time == null || shiftStart == null || shiftEnd == null) {
            return false;
        }

        // Nếu ca làm việc qua ngày (ví dụ: 22:00 - 06:00)
        if (shiftEnd.isBefore(shiftStart)) {
            return time.isAfter(shiftStart) || time.isBefore(shiftEnd) || time.equals(shiftEnd);
        }

        // Ca làm việc trong cùng ngày
        return (time.isAfter(shiftStart) || time.equals(shiftStart)) &&
                (time.isBefore(shiftEnd) || time.equals(shiftEnd));
    }
}
