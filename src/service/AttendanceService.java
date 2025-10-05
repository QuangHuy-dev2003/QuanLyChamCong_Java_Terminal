package service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import model.Attendance;

/**
 * Interface Service cho Attendance
 * Định nghĩa các phương thức business logic cho quản lý chấm công
 */
public interface AttendanceService {

    /**
     * Tạo mới bản ghi chấm công với validation và thông báo kết quả
     * 
     * @param attendance Bản ghi chấm công cần tạo
     * @return true nếu tạo thành công
     */
    boolean createAttendance(Attendance attendance);

    /**
     * Cập nhật bản ghi chấm công với validation và thông báo kết quả
     * 
     * @param attendance Bản ghi chấm công cần cập nhật
     * @return true nếu cập nhật thành công
     */
    boolean updateAttendance(Attendance attendance);

    /**
     * Xóa bản ghi chấm công với thông báo kết quả
     * 
     * @param attendanceId ID bản ghi chấm công cần xóa
     * @return true nếu xóa thành công
     */
    boolean deleteAttendance(Integer attendanceId);

    /**
     * Lấy bản ghi chấm công theo ID
     * 
     * @param id ID bản ghi chấm công
     * @return Bản ghi chấm công nếu tìm thấy, null nếu không
     */
    Attendance getAttendanceById(Integer id);

    /**
     * Lấy tất cả bản ghi chấm công
     * 
     * @return Danh sách tất cả bản ghi chấm công
     */
    List<Attendance> getAllAttendances();

    /**
     * Tìm bản ghi chấm công theo nhân viên và ngày
     * 
     * @param employeeId ID nhân viên
     * @param date       Ngày chấm công
     * @return Bản ghi chấm công nếu tìm thấy, null nếu không
     */
    Attendance getAttendanceByEmployeeAndDate(Integer employeeId, LocalDate date);

    /**
     * Lấy bản ghi chấm công theo nhân viên
     * 
     * @param employeeId ID nhân viên
     * @return Danh sách bản ghi chấm công của nhân viên
     */
    List<Attendance> getAttendancesByEmployee(Integer employeeId);

    /**
     * Lấy bản ghi chấm công theo ngày
     * 
     * @param date Ngày chấm công
     * @return Danh sách bản ghi chấm công trong ngày
     */
    List<Attendance> getAttendancesByDate(LocalDate date);

    /**
     * Lấy bản ghi chấm công theo khoảng ngày
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Danh sách bản ghi chấm công trong khoảng
     */
    List<Attendance> getAttendancesByDateRange(LocalDate startDate, LocalDate endDate);

    /**
     * Lấy bản ghi chấm công theo tháng
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Danh sách bản ghi chấm công trong tháng
     */
    List<Attendance> getAttendancesByMonth(int month, int year);

    /**
     * Lấy bản ghi chấm công theo năm
     * 
     * @param year Năm
     * @return Danh sách bản ghi chấm công trong năm
     */
    List<Attendance> getAttendancesByYear(int year);

    /**
     * Lấy bản ghi chấm công theo trạng thái
     * 
     * @param status Trạng thái chấm công
     * @return Danh sách bản ghi chấm công theo trạng thái
     */
    List<Attendance> getAttendancesByStatus(Attendance.AttendanceStatus status);

    /**
     * Lấy bản ghi chấm công có tăng ca
     * 
     * @return Danh sách bản ghi chấm công có tăng ca
     */
    List<Attendance> getOvertimeAttendances();

    /**
     * Lấy bản ghi chấm công có tăng ca theo nhân viên
     * 
     * @param employeeId ID nhân viên
     * @return Danh sách bản ghi chấm công có tăng ca
     */
    List<Attendance> getOvertimeAttendancesByEmployee(Integer employeeId);

    /**
     * Lấy bản ghi chấm công có tăng ca theo khoảng ngày
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Danh sách bản ghi chấm công có tăng ca
     */
    List<Attendance> getOvertimeAttendancesByDateRange(LocalDate startDate, LocalDate endDate);

    /**
     * Lấy bản ghi chấm công muộn
     * 
     * @return Danh sách bản ghi chấm công muộn
     */
    List<Attendance> getLateAttendances();

    /**
     * Lấy bản ghi chấm công muộn theo nhân viên
     * 
     * @param employeeId ID nhân viên
     * @return Danh sách bản ghi chấm công muộn
     */
    List<Attendance> getLateAttendancesByEmployee(Integer employeeId);

    /**
     * Lấy bản ghi chấm công vắng mặt
     * 
     * @return Danh sách bản ghi chấm công vắng mặt
     */
    List<Attendance> getAbsentAttendances();

    /**
     * Lấy bản ghi chấm công vắng mặt theo nhân viên
     * 
     * @param employeeId ID nhân viên
     * @return Danh sách bản ghi chấm công vắng mặt
     */
    List<Attendance> getAbsentAttendancesByEmployee(Integer employeeId);

    /**
     * Cập nhật thời gian vào ca
     * 
     * @param attendanceId ID bản ghi chấm công
     * @param checkInTime  Thời gian vào ca mới
     * @return true nếu cập nhật thành công
     */
    boolean updateCheckInTime(Integer attendanceId, LocalTime checkInTime);

    /**
     * Cập nhật thời gian tan ca
     * 
     * @param attendanceId ID bản ghi chấm công
     * @param checkOutTime Thời gian tan ca mới
     * @return true nếu cập nhật thành công
     */
    boolean updateCheckOutTime(Integer attendanceId, LocalTime checkOutTime);

    /**
     * Cập nhật thời gian nghỉ
     * 
     * @param attendanceId ID bản ghi chấm công
     * @param breakStart   Thời gian bắt đầu nghỉ
     * @param breakEnd     Thời gian kết thúc nghỉ
     * @return true nếu cập nhật thành công
     */
    boolean updateBreakTime(Integer attendanceId, LocalTime breakStart, LocalTime breakEnd);

    /**
     * Cập nhật trạng thái chấm công
     * 
     * @param attendanceId ID bản ghi chấm công
     * @param status       Trạng thái mới
     * @return true nếu cập nhật thành công
     */
    boolean updateAttendanceStatus(Integer attendanceId, Attendance.AttendanceStatus status);

    /**
     * Cập nhật ghi chú
     * 
     * @param attendanceId ID bản ghi chấm công
     * @param notes        Ghi chú mới
     * @return true nếu cập nhật thành công
     */
    boolean updateNotes(Integer attendanceId, String notes);

    /**
     * Tính lại số giờ làm việc
     * 
     * @param attendanceId ID bản ghi chấm công
     * @return true nếu tính lại thành công
     */
    boolean recalculateHours(Integer attendanceId);

    /**
     * Tính tổng số giờ làm việc của nhân viên
     * 
     * @param employeeId ID nhân viên
     * @param startDate  Ngày bắt đầu
     * @param endDate    Ngày kết thúc
     * @return Tổng số giờ làm việc
     */
    double calculateTotalHours(Integer employeeId, LocalDate startDate, LocalDate endDate);

    /**
     * Tính tổng số giờ tăng ca của nhân viên
     * 
     * @param employeeId ID nhân viên
     * @param startDate  Ngày bắt đầu
     * @param endDate    Ngày kết thúc
     * @return Tổng số giờ tăng ca
     */
    double calculateTotalOvertimeHours(Integer employeeId, LocalDate startDate, LocalDate endDate);

    /**
     * Tính số ngày làm việc của nhân viên
     * 
     * @param employeeId ID nhân viên
     * @param startDate  Ngày bắt đầu
     * @param endDate    Ngày kết thúc
     * @return Số ngày làm việc
     */
    int calculateWorkingDays(Integer employeeId, LocalDate startDate, LocalDate endDate);

    /**
     * Tính số ngày vắng mặt của nhân viên
     * 
     * @param employeeId ID nhân viên
     * @param startDate  Ngày bắt đầu
     * @param endDate    Ngày kết thúc
     * @return Số ngày vắng mặt
     */
    int calculateAbsentDays(Integer employeeId, LocalDate startDate, LocalDate endDate);

    /**
     * Tính số lần muộn của nhân viên
     * 
     * @param employeeId ID nhân viên
     * @param startDate  Ngày bắt đầu
     * @param endDate    Ngày kết thúc
     * @return Số lần muộn
     */
    int calculateLateCount(Integer employeeId, LocalDate startDate, LocalDate endDate);

    /**
     * Kiểm tra nhân viên đã chấm công chưa
     * 
     * @param employeeId ID nhân viên
     * @param date       Ngày cần kiểm tra
     * @return true nếu đã chấm công
     */
    boolean hasCheckedIn(Integer employeeId, LocalDate date);

    /**
     * Kiểm tra nhân viên đã tan ca chưa
     * 
     * @param employeeId ID nhân viên
     * @param date       Ngày cần kiểm tra
     * @return true nếu đã tan ca
     */
    boolean hasCheckedOut(Integer employeeId, LocalDate date);

    /**
     * Lấy số lượng bản ghi chấm công
     * 
     * @return Tổng số bản ghi chấm công
     */
    long getAttendanceCount();

    /**
     * Lấy số lượng bản ghi chấm công theo nhân viên
     * 
     * @param employeeId ID nhân viên
     * @return Số lượng bản ghi chấm công
     */
    int getAttendanceCountByEmployee(Integer employeeId);

    /**
     * Lấy số lượng bản ghi chấm công theo ngày
     * 
     * @param date Ngày chấm công
     * @return Số lượng bản ghi chấm công
     */
    int getAttendanceCountByDate(LocalDate date);

    /**
     * Lấy số lượng bản ghi chấm công có tăng ca
     * 
     * @return Số lượng bản ghi chấm công có tăng ca
     */
    int getOvertimeAttendanceCount();

    /**
     * Lấy số lượng bản ghi chấm công muộn
     * 
     * @return Số lượng bản ghi chấm công muộn
     */
    int getLateAttendanceCount();

    /**
     * Lấy số lượng bản ghi chấm công vắng mặt
     * 
     * @return Số lượng bản ghi chấm công vắng mặt
     */
    int getAbsentAttendanceCount();

    /**
     * Lấy báo cáo chấm công
     * 
     * @param employeeId ID nhân viên (null = tất cả)
     * @param startDate  Ngày bắt đầu
     * @param endDate    Ngày kết thúc
     * @return Thông tin báo cáo
     */
    String getAttendanceReport(Integer employeeId, LocalDate startDate, LocalDate endDate);

    /**
     * Lấy báo cáo chấm công theo tháng
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Thông tin báo cáo
     */
    String getMonthlyAttendanceReport(int month, int year);

    /**
     * Lấy báo cáo chấm công theo năm
     * 
     * @param year Năm
     * @return Thông tin báo cáo
     */
    String getYearlyAttendanceReport(int year);

    /**
     * Lấy báo cáo tăng ca
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Thông tin báo cáo tăng ca
     */
    String getOvertimeReport(LocalDate startDate, LocalDate endDate);

    /**
     * Lấy báo cáo vắng mặt
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Thông tin báo cáo vắng mặt
     */
    String getAbsentReport(LocalDate startDate, LocalDate endDate);

    /**
     * Lấy báo cáo muộn
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Thông tin báo cáo muộn
     */
    String getLateReport(LocalDate startDate, LocalDate endDate);

    /**
     * Hiển thị thông tin bản ghi chấm công
     * 
     * @param attendance Bản ghi chấm công cần hiển thị
     */
    void displayAttendanceInfo(Attendance attendance);

    /**
     * Hiển thị danh sách bản ghi chấm công
     * 
     * @param attendances Danh sách bản ghi chấm công
     */
    void displayAttendanceList(List<Attendance> attendances);

    /**
     * Hiển thị thống kê chấm công
     */
    void displayAttendanceStatistics();

    /**
     * Tìm kiếm bản ghi chấm công theo nhiều tiêu chí
     * 
     * @param employeeId  ID nhân viên (null = tất cả)
     * @param startDate   Ngày bắt đầu
     * @param endDate     Ngày kết thúc
     * @param status      Trạng thái (null = tất cả)
     * @param hasOvertime Có tăng ca hay không (null = tất cả)
     * @return Danh sách bản ghi chấm công thỏa mãn
     */
    List<Attendance> searchAttendances(Integer employeeId, LocalDate startDate, LocalDate endDate,
            Attendance.AttendanceStatus status, Boolean hasOvertime);

    /**
     * Sắp xếp bản ghi chấm công theo ngày
     * 
     * @param attendances Danh sách bản ghi chấm công
     * @return Danh sách bản ghi chấm công đã sắp xếp
     */
    List<Attendance> sortAttendancesByDate(List<Attendance> attendances);

    /**
     * Sắp xếp bản ghi chấm công theo số giờ làm việc
     * 
     * @param attendances Danh sách bản ghi chấm công
     * @return Danh sách bản ghi chấm công đã sắp xếp
     */
    List<Attendance> sortAttendancesByHours(List<Attendance> attendances);

    /**
     * Lấy nhân viên có số giờ làm việc nhiều nhất
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Nhân viên có số giờ làm việc nhiều nhất
     */
    String getEmployeeWithMostHours(LocalDate startDate, LocalDate endDate);

    /**
     * Lấy nhân viên có số giờ tăng ca nhiều nhất
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Nhân viên có số giờ tăng ca nhiều nhất
     */
    String getEmployeeWithMostOvertime(LocalDate startDate, LocalDate endDate);
}

