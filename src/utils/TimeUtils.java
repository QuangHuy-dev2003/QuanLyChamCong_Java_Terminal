package utils;

import java.time.LocalTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Lớp tiện ích chứa các phương thức xử lý thời gian cho hệ thống chấm công
 * Tất cả methods đều là static để có thể gọi trực tiếp mà không cần tạo
 * instance
 */
public class TimeUtils {

    // Các hằng số thời gian
    public static final LocalTime DEFAULT_SHIFT_START = LocalTime.of(8, 0); // 8:00
    public static final LocalTime DEFAULT_SHIFT_END = LocalTime.of(17, 0); // 17:00
    public static final LocalTime DEFAULT_BREAK_START = LocalTime.of(12, 0); // 12:00
    public static final LocalTime DEFAULT_BREAK_END = LocalTime.of(13, 0); // 13:00

    // Các hằng số cho tính toán
    public static final int MINUTES_PER_HOUR = 60;
    public static final int SECONDS_PER_MINUTE = 60;
    public static final int SECONDS_PER_HOUR = 3600;

    // Format pattern cho thời gian
    public static final String TIME_FORMAT = "HH:mm";
    public static final String TIME_FORMAT_WITH_SECONDS = "HH:mm:ss";
    public static final String TIME_FORMAT_12H = "hh:mm a";

    // DateTimeFormatter objects
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern(TIME_FORMAT);
    private static final DateTimeFormatter TIME_FORMATTER_WITH_SECONDS = DateTimeFormatter
            .ofPattern(TIME_FORMAT_WITH_SECONDS);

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
     * Chuyển đổi LocalTime thành chuỗi theo format HH:mm:ss
     * 
     * @param time LocalTime cần chuyển đổi
     * @return Chuỗi thời gian đã format
     */
    public static String formatTimeWithSeconds(LocalTime time) {
        if (time == null) {
            return "";
        }
        return time.format(TIME_FORMATTER_WITH_SECONDS);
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
            return LocalTime.parse(timeString.trim(), TIME_FORMATTER_WITH_SECONDS);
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
     * Tính số giờ giữa hai thời điểm
     * 
     * @param startTime Thời gian bắt đầu
     * @param endTime   Thời gian kết thúc
     * @return Số giờ giữa hai thời điểm (dạng double)
     */
    public static double hoursBetween(LocalTime startTime, LocalTime endTime) {
        if (startTime == null || endTime == null) {
            return 0;
        }

        Duration duration = Duration.between(startTime, endTime);
        return duration.toMinutes() / 60.0;
    }

    /**
     * Tính số phút giữa hai thời điểm
     * 
     * @param startTime Thời gian bắt đầu
     * @param endTime   Thời gian kết thúc
     * @return Số phút giữa hai thời điểm
     */
    public static long minutesBetween(LocalTime startTime, LocalTime endTime) {
        if (startTime == null || endTime == null) {
            return 0;
        }

        Duration duration = Duration.between(startTime, endTime);
        return duration.toMinutes();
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
     * Tính số giờ tăng ca (sau giờ làm việc bình thường)
     * 
     * @param checkOutTime Thời gian tan ca thực tế
     * @param shiftEnd     Thời gian kết thúc ca làm việc
     * @return Số giờ tăng ca
     */
    public static double calculateOvertimeHours(LocalTime checkOutTime, LocalTime shiftEnd) {
        if (checkOutTime == null || shiftEnd == null) {
            return 0;
        }

        // Chỉ tính tăng ca nếu tan ca muộn hơn giờ kết thúc ca
        if (checkOutTime.isAfter(shiftEnd)) {
            return hoursBetween(shiftEnd, checkOutTime);
        }

        return 0;
    }

    /**
     * Tính số giờ làm việc muộn (vào ca muộn)
     * 
     * @param checkInTime Thời gian vào ca thực tế
     * @param shiftStart  Thời gian bắt đầu ca làm việc
     * @return Số giờ muộn
     */
    public static double calculateLateHours(LocalTime checkInTime, LocalTime shiftStart) {
        if (checkInTime == null || shiftStart == null) {
            return 0;
        }

        // Chỉ tính muộn nếu vào ca muộn hơn giờ bắt đầu ca
        if (checkInTime.isAfter(shiftStart)) {
            return hoursBetween(shiftStart, checkInTime);
        }

        return 0;
    }

    /**
     * Kiểm tra thời gian có hợp lệ không (format HH:mm)
     * 
     * @param timeString Chuỗi thời gian cần kiểm tra
     * @return true nếu thời gian hợp lệ, false nếu không
     */
    public static boolean isValidTime(String timeString) {
        return parseTime(timeString) != null;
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
     * Kiểm tra thời gian nghỉ có hợp lệ không
     * 
     * @param breakStart Thời gian bắt đầu nghỉ
     * @param breakEnd   Thời gian kết thúc nghỉ
     * @return true nếu thời gian nghỉ hợp lệ, false nếu không
     */
    public static boolean isValidBreakTime(LocalTime breakStart, LocalTime breakEnd) {
        if (breakStart == null || breakEnd == null) {
            return false;
        }

        // Thời gian bắt đầu nghỉ phải khác thời gian kết thúc nghỉ
        if (breakStart.equals(breakEnd)) {
            return false;
        }

        // Thời gian kết thúc nghỉ phải sau thời gian bắt đầu nghỉ
        return breakEnd.isAfter(breakStart);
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

    /**
     * Kiểm tra thời gian có phải giờ làm việc không (8:00 - 17:00)
     * 
     * @param time Thời gian cần kiểm tra
     * @return true nếu là giờ làm việc
     */
    public static boolean isWorkingHours(LocalTime time) {
        if (time == null) {
            return false;
        }
        return isTimeInShift(time, DEFAULT_SHIFT_START, DEFAULT_SHIFT_END);
    }

    /**
     * Kiểm tra thời gian có phải giờ nghỉ trưa không (12:00 - 13:00)
     * 
     * @param time Thời gian cần kiểm tra
     * @return true nếu là giờ nghỉ trưa
     */
    public static boolean isLunchBreak(LocalTime time) {
        if (time == null) {
            return false;
        }
        return isTimeInShift(time, DEFAULT_BREAK_START, DEFAULT_BREAK_END);
    }

    /**
     * Kiểm tra thời gian có phải giờ tăng ca không (sau 17:00)
     * 
     * @param time Thời gian cần kiểm tra
     * @return true nếu là giờ tăng ca
     */
    public static boolean isOvertimeHours(LocalTime time) {
        if (time == null) {
            return false;
        }
        return time.isAfter(DEFAULT_SHIFT_END);
    }

    /**
     * Lấy thời gian bắt đầu ca làm việc mặc định
     * 
     * @return Thời gian bắt đầu ca (8:00)
     */
    public static LocalTime getDefaultShiftStart() {
        return DEFAULT_SHIFT_START;
    }

    /**
     * Lấy thời gian kết thúc ca làm việc mặc định
     * 
     * @return Thời gian kết thúc ca (17:00)
     */
    public static LocalTime getDefaultShiftEnd() {
        return DEFAULT_SHIFT_END;
    }

    /**
     * Lấy thời gian bắt đầu nghỉ trưa mặc định
     * 
     * @return Thời gian bắt đầu nghỉ trưa (12:00)
     */
    public static LocalTime getDefaultBreakStart() {
        return DEFAULT_BREAK_START;
    }

    /**
     * Lấy thời gian kết thúc nghỉ trưa mặc định
     * 
     * @return Thời gian kết thúc nghỉ trưa (13:00)
     */
    public static LocalTime getDefaultBreakEnd() {
        return DEFAULT_BREAK_END;
    }

    /**
     * Tạo LocalTime từ giờ và phút
     * 
     * @param hour   Giờ (0-23)
     * @param minute Phút (0-59)
     * @return LocalTime
     */
    public static LocalTime createTime(int hour, int minute) {
        try {
            return LocalTime.of(hour, minute);
        } catch (Exception e) {
            System.out.println("Loi khi tao thoi gian: " + e.getMessage());
            return null;
        }
    }

    /**
     * Tạo LocalTime từ giờ, phút và giây
     * 
     * @param hour   Giờ (0-23)
     * @param minute Phút (0-59)
     * @param second Giây (0-59)
     * @return LocalTime
     */
    public static LocalTime createTime(int hour, int minute, int second) {
        try {
            return LocalTime.of(hour, minute, second);
        } catch (Exception e) {
            System.out.println("Loi khi tao thoi gian: " + e.getMessage());
            return null;
        }
    }

    /**
     * Cộng số giờ vào thời gian
     * 
     * @param time  Thời gian gốc
     * @param hours Số giờ cần cộng
     * @return Thời gian sau khi cộng
     */
    public static LocalTime addHours(LocalTime time, double hours) {
        if (time == null) {
            return null;
        }

        long minutes = Math.round(hours * MINUTES_PER_HOUR);
        return time.plusMinutes(minutes);
    }

    /**
     * Trừ số giờ từ thời gian
     * 
     * @param time  Thời gian gốc
     * @param hours Số giờ cần trừ
     * @return Thời gian sau khi trừ
     */
    public static LocalTime subtractHours(LocalTime time, double hours) {
        if (time == null) {
            return null;
        }

        long minutes = Math.round(hours * MINUTES_PER_HOUR);
        return time.minusMinutes(minutes);
    }

    /**
     * So sánh hai thời gian
     * 
     * @param time1 Thời gian thứ nhất
     * @param time2 Thời gian thứ hai
     * @return -1 nếu time1 < time2, 0 nếu bằng nhau, 1 nếu time1 > time2
     */
    public static int compareTime(LocalTime time1, LocalTime time2) {
        if (time1 == null && time2 == null) {
            return 0;
        }
        if (time1 == null) {
            return -1;
        }
        if (time2 == null) {
            return 1;
        }
        return time1.compareTo(time2);
    }

    /**
     * Lấy thời gian sớm nhất trong danh sách
     * 
     * @param times Danh sách thời gian
     * @return Thời gian sớm nhất
     */
    public static LocalTime getEarliestTime(LocalTime... times) {
        if (times == null || times.length == 0) {
            return null;
        }

        LocalTime earliest = null;
        for (LocalTime time : times) {
            if (time != null && (earliest == null || time.isBefore(earliest))) {
                earliest = time;
            }
        }
        return earliest;
    }

    /**
     * Lấy thời gian muộn nhất trong danh sách
     * 
     * @param times Danh sách thời gian
     * @return Thời gian muộn nhất
     */
    public static LocalTime getLatestTime(LocalTime... times) {
        if (times == null || times.length == 0) {
            return null;
        }

        LocalTime latest = null;
        for (LocalTime time : times) {
            if (time != null && (latest == null || time.isAfter(latest))) {
                latest = time;
            }
        }
        return latest;
    }

    /**
     * Chuyển đổi số giờ thành chuỗi định dạng (VD: 8.5 giờ -> "8 giờ 30 phút")
     * 
     * @param hours Số giờ
     * @return Chuỗi thời gian đã định dạng
     */
    public static String formatHoursToString(double hours) {
        int wholeHours = (int) hours;
        int minutes = (int) Math.round((hours - wholeHours) * MINUTES_PER_HOUR);

        if (minutes >= MINUTES_PER_HOUR) {
            wholeHours += minutes / MINUTES_PER_HOUR;
            minutes = minutes % MINUTES_PER_HOUR;
        }

        if (minutes == 0) {
            return wholeHours + " gio";
        } else {
            return wholeHours + " gio " + minutes + " phut";
        }
    }

    /**
     * Chuyển đổi số phút thành chuỗi định dạng (VD: 90 phút -> "1 giờ 30 phút")
     * 
     * @param minutes Số phút
     * @return Chuỗi thời gian đã định dạng
     */
    public static String formatMinutesToString(long minutes) {
        int hours = (int) (minutes / MINUTES_PER_HOUR);
        int remainingMinutes = (int) (minutes % MINUTES_PER_HOUR);

        if (hours == 0) {
            return remainingMinutes + " phut";
        } else if (remainingMinutes == 0) {
            return hours + " gio";
        } else {
            return hours + " gio " + remainingMinutes + " phut";
        }
    }

    /**
     * Kiểm tra thời gian có hợp lệ không (0:00 - 23:59)
     * 
     * @param time Thời gian cần kiểm tra
     * @return true nếu thời gian hợp lệ
     */
    public static boolean isValidTimeRange(LocalTime time) {
        return time != null;
    }

    /**
     * Lấy thời gian hiện tại
     * 
     * @return Thời gian hiện tại
     */
    public static LocalTime getCurrentTime() {
        return LocalTime.now();
    }
}
