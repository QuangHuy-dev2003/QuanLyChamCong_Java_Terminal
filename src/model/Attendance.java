package model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Model class cho Attendance entity
 * Ke thua tu BaseEntity va chua thong tin ve cham cong
 */
public class Attendance extends BaseEntity {

    // Enum cho trang thai cham cong
    public enum AttendanceStatus {
        PRESENT, ABSENT, LATE, EARLY_LEAVE
    }

    // Cac thuoc tinh cua Attendance
    private Integer employeeId;
    private LocalDate attendanceDate;
    private LocalTime checkInTime;
    private LocalTime checkOutTime;
    private LocalTime breakStart;
    private LocalTime breakEnd;
    private BigDecimal totalHours;
    private BigDecimal overtimeHours;
    private AttendanceStatus status;
    private String notes;

    /**
     * Constructor mac dinh
     */
    public Attendance() {
        super();
        this.status = AttendanceStatus.PRESENT;
        this.totalHours = BigDecimal.ZERO;
        this.overtimeHours = BigDecimal.ZERO;
    }

    /**
     * Constructor voi nhan vien va ngay
     */
    public Attendance(Integer employeeId, LocalDate attendanceDate) {
        this();
        this.employeeId = employeeId;
        this.attendanceDate = attendanceDate;
    }

    /**
     * Constructor day du
     */
    public Attendance(Integer employeeId, LocalDate attendanceDate, LocalTime checkInTime,
            LocalTime checkOutTime, LocalTime breakStart, LocalTime breakEnd,
            BigDecimal totalHours, BigDecimal overtimeHours, AttendanceStatus status, String notes) {
        this();
        this.employeeId = employeeId;
        this.attendanceDate = attendanceDate;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
        this.breakStart = breakStart;
        this.breakEnd = breakEnd;
        this.totalHours = totalHours;
        this.overtimeHours = overtimeHours;
        this.status = status;
        this.notes = notes;
    }

    // Getter va Setter
    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public LocalDate getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(LocalDate attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public LocalTime getCheckInTime() {
        return checkInTime;
    }

    public void setCheckInTime(LocalTime checkInTime) {
        this.checkInTime = checkInTime;
    }

    public LocalTime getCheckOutTime() {
        return checkOutTime;
    }

    public void setCheckOutTime(LocalTime checkOutTime) {
        this.checkOutTime = checkOutTime;
    }

    public LocalTime getBreakStart() {
        return breakStart;
    }

    public void setBreakStart(LocalTime breakStart) {
        this.breakStart = breakStart;
    }

    public LocalTime getBreakEnd() {
        return breakEnd;
    }

    public void setBreakEnd(LocalTime breakEnd) {
        this.breakEnd = breakEnd;
    }

    public BigDecimal getTotalHours() {
        return totalHours;
    }

    public void setTotalHours(BigDecimal totalHours) {
        this.totalHours = totalHours;
    }

    public BigDecimal getOvertimeHours() {
        return overtimeHours;
    }

    public void setOvertimeHours(BigDecimal overtimeHours) {
        this.overtimeHours = overtimeHours;
    }

    public AttendanceStatus getStatus() {
        return status;
    }

    public void setStatus(AttendanceStatus status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    /**
     * Kiem tra nhan vien co mat khong
     * 
     * @return true neu nhan vien co mat, false neu vang mat
     */
    public boolean isPresent() {
        return status == AttendanceStatus.PRESENT;
    }

    /**
     * Kiem tra nhan vien co vang mat khong
     * 
     * @return true neu nhan vien vang mat, false neu co mat
     */
    public boolean isAbsent() {
        return status == AttendanceStatus.ABSENT;
    }

    /**
     * Kiem tra nhan vien co muon khong
     * 
     * @return true neu nhan vien muon, false neu khong
     */
    public boolean isLate() {
        return status == AttendanceStatus.LATE;
    }

    /**
     * Kiem tra nhan vien co ve som khong
     * 
     * @return true neu nhan vien ve som, false neu khong
     */
    public boolean isEarlyLeave() {
        return status == AttendanceStatus.EARLY_LEAVE;
    }

    /**
     * Kiem tra da cham cong vao chua
     * 
     * @return true neu da cham cong vao, false neu chua
     */
    public boolean hasCheckedIn() {
        return checkInTime != null;
    }

    /**
     * Kiem tra da cham cong ra chua
     * 
     * @return true neu da cham cong ra, false neu chua
     */
    public boolean hasCheckedOut() {
        return checkOutTime != null;
    }

    /**
     * Kiem tra da hoan thanh cham cong chua
     * 
     * @return true neu da cham cong ca vao va ra, false neu chua
     */
    public boolean isComplete() {
        return hasCheckedIn() && hasCheckedOut();
    }

    /**
     * Kiem tra co lam them gio khong
     * 
     * @return true neu co lam them gio, false neu khong
     */
    public boolean hasOvertime() {
        return overtimeHours != null && overtimeHours.compareTo(BigDecimal.ZERO) > 0;
    }

    /**
     * Tinh so gio lam viec thuc te (khong bao gom lam them)
     * 
     * @return So gio lam viec thuc te
     */
    public BigDecimal getRegularHours() {
        if (totalHours == null) {
            return BigDecimal.ZERO;
        }

        BigDecimal overtime = overtimeHours != null ? overtimeHours : BigDecimal.ZERO;
        return totalHours.subtract(overtime);
    }

    /**
     * Lay thoi gian lam viec dang chuoi
     * 
     * @return Chuoi thoi gian lam viec
     */
    public String getWorkTimeString() {
        if (checkInTime == null || checkOutTime == null) {
            return "Chua cham cong";
        }
        return checkInTime.toString() + " - " + checkOutTime.toString();
    }

    /**
     * Lay thoi gian nghi dang chuoi
     * 
     * @return Chuoi thoi gian nghi
     */
    public String getBreakTimeString() {
        if (breakStart == null || breakEnd == null) {
            return "Khong co nghi";
        }
        return breakStart.toString() + " - " + breakEnd.toString();
    }

    /**
     * Implement method abstract tu BaseEntity
     * Validate du lieu cham cong
     * 
     * @return true neu du lieu hop le, false neu khong
     */
    @Override
    public boolean isValid() {
        // Kiem tra ID nhan vien
        if (employeeId == null || employeeId <= 0) {
            return false;
        }

        // Kiem tra ngay cham cong
        if (attendanceDate == null) {
            return false;
        }

        // Ngay cham cong khong the o tuong lai
        if (attendanceDate.isAfter(LocalDate.now())) {
            return false;
        }

        // Neu co thoi gian cham cong thi phai hop le
        if (checkInTime != null && checkOutTime != null) {
            // Thoi gian ra phai sau thoi gian vao
            if (checkOutTime.isBefore(checkInTime)) {
                return false;
            }
        }

        // Kiem tra thoi gian nghi neu co
        if (breakStart != null && breakEnd != null) {
            // Thoi gian ket thuc nghi phai sau thoi gian bat dau nghi
            if (breakEnd.isBefore(breakStart)) {
                return false;
            }

            // Neu co cham cong thi thoi gian nghi phai trong khoang lam viec
            if (checkInTime != null && checkOutTime != null) {
                if (breakStart.isBefore(checkInTime) || breakEnd.isAfter(checkOutTime)) {
                    return false;
                }
            }
        }

        // Kiem tra so gio lam viec
        if (totalHours != null && totalHours.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        // Kiem tra so gio lam them
        if (overtimeHours != null && overtimeHours.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        return true;
    }

    @Override
    public String toString() {
        return "Attendance{" +
                "id=" + id +
                ", employeeId=" + employeeId +
                ", attendanceDate=" + attendanceDate +
                ", checkInTime=" + checkInTime +
                ", checkOutTime=" + checkOutTime +
                ", breakStart=" + breakStart +
                ", breakEnd=" + breakEnd +
                ", totalHours=" + totalHours +
                ", overtimeHours=" + overtimeHours +
                ", status=" + status +
                ", notes='" + notes + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
