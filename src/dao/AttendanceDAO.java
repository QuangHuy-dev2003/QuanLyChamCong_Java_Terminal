package dao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import model.Attendance;

/**
 * DAO interface cho Attendance
 * Dinh nghia cac phuong thuc truy van du lieu cho cham cong
 */
public interface AttendanceDAO {

    /**
     * Tim cham cong theo nhan vien va ngay
     * 
     * @param employeeId     ID nhan vien
     * @param attendanceDate Ngay cham cong
     * @return Cham cong neu tim thay, null neu khong
     */
    Attendance findByEmployeeAndDate(Integer employeeId, LocalDate attendanceDate);

    /**
     * Tim tat ca cham cong cua mot nhan vien
     * 
     * @param employeeId ID nhan vien
     * @return Danh sach cham cong cua nhan vien
     */
    List<Attendance> findByEmployee(Integer employeeId);

    /**
     * Tim cham cong cua nhan vien trong khoang thoi gian
     * 
     * @param employeeId ID nhan vien
     * @param startDate  Ngay bat dau
     * @param endDate    Ngay ket thuc
     * @return Danh sach cham cong trong khoang thoi gian
     */
    List<Attendance> findByEmployeeAndDateRange(Integer employeeId, LocalDate startDate, LocalDate endDate);

    /**
     * Tim cham cong theo ngay
     * 
     * @param attendanceDate Ngay cham cong
     * @return Danh sach cham cong trong ngay
     */
    List<Attendance> findByDate(LocalDate attendanceDate);

    /**
     * Tim cham cong trong khoang thoi gian
     * 
     * @param startDate Ngay bat dau
     * @param endDate   Ngay ket thuc
     * @return Danh sach cham cong trong khoang thoi gian
     */
    List<Attendance> findByDateRange(LocalDate startDate, LocalDate endDate);

    /**
     * Tim cham cong theo trang thai
     * 
     * @param status Trang thai cham cong
     * @return Danh sach cham cong theo trang thai
     */
    List<Attendance> findByStatus(Attendance.AttendanceStatus status);

    /**
     * Tim cham cong theo trang thai trong khoang thoi gian
     * 
     * @param status    Trang thai cham cong
     * @param startDate Ngay bat dau
     * @param endDate   Ngay ket thuc
     * @return Danh sach cham cong theo trang thai trong khoang thoi gian
     */
    List<Attendance> findByStatusAndDateRange(Attendance.AttendanceStatus status, LocalDate startDate,
            LocalDate endDate);

    /**
     * Tim nhan vien co mat trong ngay
     * 
     * @param attendanceDate Ngay cham cong
     * @return Danh sach cham cong co mat trong ngay
     */
    List<Attendance> findPresentEmployees(LocalDate attendanceDate);

    /**
     * Tim nhan vien vang mat trong ngay
     * 
     * @param attendanceDate Ngay cham cong
     * @return Danh sach cham cong vang mat trong ngay
     */
    List<Attendance> findAbsentEmployees(LocalDate attendanceDate);

    /**
     * Tim nhan vien muon trong ngay
     * 
     * @param attendanceDate Ngay cham cong
     * @return Danh sach cham cong muon trong ngay
     */
    List<Attendance> findLateEmployees(LocalDate attendanceDate);

    /**
     * Tim nhan vien ve som trong ngay
     * 
     * @param attendanceDate Ngay cham cong
     * @return Danh sach cham cong ve som trong ngay
     */
    List<Attendance> findEarlyLeaveEmployees(LocalDate attendanceDate);

    /**
     * Tim cham cong co lam them gio
     * 
     * @param startDate Ngay bat dau
     * @param endDate   Ngay ket thuc
     * @return Danh sach cham cong co lam them gio
     */
    List<Attendance> findOvertimeAttendance(LocalDate startDate, LocalDate endDate);

    /**
     * Tim cham cong theo so gio lam viec
     * 
     * @param minHours  So gio toi thieu
     * @param maxHours  So gio toi da
     * @param startDate Ngay bat dau
     * @param endDate   Ngay ket thuc
     * @return Danh sach cham cong trong khoang gio lam viec
     */
    List<Attendance> findByWorkHoursRange(BigDecimal minHours, BigDecimal maxHours, LocalDate startDate,
            LocalDate endDate);

    /**
     * Tim cham cong theo thoi gian vao lam
     * 
     * @param checkInTime    Thoi gian vao lam
     * @param attendanceDate Ngay cham cong
     * @return Danh sach cham cong vao lam tai thoi gian
     */
    List<Attendance> findByCheckInTime(LocalTime checkInTime, LocalDate attendanceDate);

    /**
     * Tim cham cong vao muon (sau thoi gian nhat dinh)
     * 
     * @param lateTime       Thoi gian muon
     * @param attendanceDate Ngay cham cong
     * @return Danh sach cham cong vao muon
     */
    List<Attendance> findLateCheckIn(LocalTime lateTime, LocalDate attendanceDate);

    /**
     * Tim cham cong ve som (truoc thoi gian nhat dinh)
     * 
     * @param earlyTime      Thoi gian ve som
     * @param attendanceDate Ngay cham cong
     * @return Danh sach cham cong ve som
     */
    List<Attendance> findEarlyCheckOut(LocalTime earlyTime, LocalDate attendanceDate);

    /**
     * Dem so ngay lam viec cua nhan vien trong khoang thoi gian
     * 
     * @param employeeId ID nhan vien
     * @param startDate  Ngay bat dau
     * @param endDate    Ngay ket thuc
     * @return So ngay lam viec
     */
    long countWorkDays(Integer employeeId, LocalDate startDate, LocalDate endDate);

    /**
     * Dem so ngay vang mat cua nhan vien trong khoang thoi gian
     * 
     * @param employeeId ID nhan vien
     * @param startDate  Ngay bat dau
     * @param endDate    Ngay ket thuc
     * @return So ngay vang mat
     */
    long countAbsentDays(Integer employeeId, LocalDate startDate, LocalDate endDate);

    /**
     * Dem so ngay muon cua nhan vien trong khoang thoi gian
     * 
     * @param employeeId ID nhan vien
     * @param startDate  Ngay bat dau
     * @param endDate    Ngay ket thuc
     * @return So ngay muon
     */
    long countLateDays(Integer employeeId, LocalDate startDate, LocalDate endDate);

    /**
     * Tinh tong so gio lam viec cua nhan vien trong khoang thoi gian
     * 
     * @param employeeId ID nhan vien
     * @param startDate  Ngay bat dau
     * @param endDate    Ngay ket thuc
     * @return Tong so gio lam viec
     */
    BigDecimal calculateTotalWorkHours(Integer employeeId, LocalDate startDate, LocalDate endDate);

    /**
     * Tinh tong so gio lam them cua nhan vien trong khoang thoi gian
     * 
     * @param employeeId ID nhan vien
     * @param startDate  Ngay bat dau
     * @param endDate    Ngay ket thuc
     * @return Tong so gio lam them
     */
    BigDecimal calculateTotalOvertimeHours(Integer employeeId, LocalDate startDate, LocalDate endDate);

    /**
     * Tinh so gio lam viec trung binh cua nhan vien trong khoang thoi gian
     * 
     * @param employeeId ID nhan vien
     * @param startDate  Ngay bat dau
     * @param endDate    Ngay ket thuc
     * @return So gio lam viec trung binh
     */
    BigDecimal calculateAverageWorkHours(Integer employeeId, LocalDate startDate, LocalDate endDate);

    /**
     * Kiem tra nhan vien da cham cong trong ngay chua
     * 
     * @param employeeId     ID nhan vien
     * @param attendanceDate Ngay cham cong
     * @return true neu da cham cong, false neu chua
     */
    boolean hasAttendanceRecord(Integer employeeId, LocalDate attendanceDate);

    /**
     * Kiem tra nhan vien da cham cong vao chua
     * 
     * @param employeeId     ID nhan vien
     * @param attendanceDate Ngay cham cong
     * @return true neu da cham cong vao, false neu chua
     */
    boolean hasCheckedIn(Integer employeeId, LocalDate attendanceDate);

    /**
     * Kiem tra nhan vien da cham cong ra chua
     * 
     * @param employeeId     ID nhan vien
     * @param attendanceDate Ngay cham cong
     * @return true neu da cham cong ra, false neu chua
     */
    boolean hasCheckedOut(Integer employeeId, LocalDate attendanceDate);

    /**
     * Cap nhat thoi gian vao lam
     * 
     * @param employeeId     ID nhan vien
     * @param attendanceDate Ngay cham cong
     * @param checkInTime    Thoi gian vao lam
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateCheckInTime(Integer employeeId, LocalDate attendanceDate, LocalTime checkInTime);

    /**
     * Cap nhat thoi gian tan lam
     * 
     * @param employeeId     ID nhan vien
     * @param attendanceDate Ngay cham cong
     * @param checkOutTime   Thoi gian tan lam
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateCheckOutTime(Integer employeeId, LocalDate attendanceDate, LocalTime checkOutTime);

    /**
     * Cap nhat trang thai cham cong
     * 
     * @param employeeId     ID nhan vien
     * @param attendanceDate Ngay cham cong
     * @param status         Trang thai moi
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateStatus(Integer employeeId, LocalDate attendanceDate, Attendance.AttendanceStatus status);

    /**
     * Cap nhat ghi chu cham cong
     * 
     * @param employeeId     ID nhan vien
     * @param attendanceDate Ngay cham cong
     * @param notes          Ghi chu moi
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateNotes(Integer employeeId, LocalDate attendanceDate, String notes);

    /**
     * Tim kiem cham cong theo nhieu tieu chi
     * 
     * @param employeeId  ID nhan vien (co the null)
     * @param status      Trang thai (co the null)
     * @param startDate   Ngay bat dau (co the null)
     * @param endDate     Ngay ket thuc (co the null)
     * @param hasOvertime Co lam them gio khong (co the null)
     * @return Danh sach cham cong thoa man dieu kien
     */
    List<Attendance> searchAttendance(Integer employeeId, Attendance.AttendanceStatus status,
            LocalDate startDate, LocalDate endDate, Boolean hasOvertime);

    /**
     * Lay bao cao cham cong theo ngay
     * 
     * @param attendanceDate Ngay can bao cao
     * @return Chuoi bao cao cham cong
     */
    String getDailyAttendanceReport(LocalDate attendanceDate);

    /**
     * Lay bao cao cham cong theo thang
     * 
     * @param year  Nam
     * @param month Thang
     * @return Chuoi bao cao cham cong theo thang
     */
    String getMonthlyAttendanceReport(int year, int month);

    /**
     * Lay thong ke cham cong
     * 
     * @param startDate Ngay bat dau
     * @param endDate   Ngay ket thuc
     * @return Chuoi thong ke cham cong
     */
    String getAttendanceStatistics(LocalDate startDate, LocalDate endDate);
}
