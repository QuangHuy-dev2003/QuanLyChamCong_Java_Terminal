package service.impl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import dao.impl.AttendanceDAOImpl;
import model.Attendance;
import service.AttendanceService;
import utils.ConsoleUI;
import utils.ValidationUtils;
import utils.DateUtils;
import utils.TimeUtils;

/**
 * Implementation của AttendanceService
 * Cung cấp các phương thức business logic cho quản lý chấm công
 */
public class AttendanceServiceImpl implements AttendanceService {

    private AttendanceDAOImpl attendanceDAO;

    /**
     * Constructor - khởi tạo DAO
     */
    public AttendanceServiceImpl() {
        this.attendanceDAO = new AttendanceDAOImpl();
    }

    @Override
    public boolean createAttendance(Attendance attendance) {
        try {
            // Kiểm tra dữ liệu đầu vào
            if (attendance == null) {
                ConsoleUI.displayError("Ban ghi cham cong khong duoc rong!");
                return false;
            }

            // Validate dữ liệu
            if (!attendance.isValid()) {
                ConsoleUI.displayError("Du lieu cham cong khong hop le!");
                return false;
            }

            // Kiểm tra nhân viên đã chấm công chưa
            if (hasCheckedIn(attendance.getEmployeeId(), attendance.getAttendanceDate())) {
                ConsoleUI.displayError("Nhan vien da cham cong trong ngay nay!");
                return false;
            }

            // Chuẩn hóa dữ liệu
            if (attendance.getNotes() != null) {
                attendance.setNotes(ValidationUtils.trimString(attendance.getNotes()));
            }

            // Tính toán số giờ làm việc nếu có thời gian
            if (attendance.getCheckInTime() != null && attendance.getCheckOutTime() != null) {
                double workHours = TimeUtils.calculateWorkHours(
                        attendance.getCheckInTime(),
                        attendance.getCheckOutTime(),
                        attendance.getBreakStart(),
                        attendance.getBreakEnd());
                attendance.setTotalHours(BigDecimal.valueOf(workHours));

                // Tính tăng ca (tạm thời đơn giản)
                if (workHours > 8.0) {
                    attendance.setOvertimeHours(BigDecimal.valueOf(workHours - 8.0));
                }
            }

            // Tạo bản ghi chấm công
            boolean result = attendanceDAO.create(attendance);
            if (result) {
                ConsoleUI.displaySuccess("Tao ban ghi cham cong thanh cong!");
                displayAttendanceInfo(attendance);
            } else {
                ConsoleUI.displayError("Tao ban ghi cham cong that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tao ban ghi cham cong: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateAttendance(Attendance attendance) {
        try {
            // Kiểm tra dữ liệu đầu vào
            if (attendance == null) {
                ConsoleUI.displayError("Ban ghi cham cong khong duoc rong!");
                return false;
            }

            if (!ValidationUtils.isValidId(attendance.getId())) {
                ConsoleUI.displayError("ID ban ghi cham cong khong hop le!");
                return false;
            }

            // Validate dữ liệu
            if (!attendance.isValid()) {
                ConsoleUI.displayError("Du lieu cham cong khong hop le!");
                return false;
            }

            // Kiểm tra bản ghi chấm công có tồn tại không
            Attendance existingAttendance = attendanceDAO.findById(attendance.getId());
            if (existingAttendance == null) {
                ConsoleUI.displayError("Ban ghi cham cong khong ton tai!");
                return false;
            }

            // Chuẩn hóa dữ liệu
            if (attendance.getNotes() != null) {
                attendance.setNotes(ValidationUtils.trimString(attendance.getNotes()));
            }

            // Tính lại số giờ làm việc nếu có thay đổi thời gian
            if (attendance.getCheckInTime() != null && attendance.getCheckOutTime() != null) {
                double workHours = TimeUtils.calculateWorkHours(
                        attendance.getCheckInTime(),
                        attendance.getCheckOutTime(),
                        attendance.getBreakStart(),
                        attendance.getBreakEnd());
                attendance.setTotalHours(BigDecimal.valueOf(workHours));

                // Tính tăng ca
                if (workHours > 8.0) {
                    attendance.setOvertimeHours(BigDecimal.valueOf(workHours - 8.0));
                } else {
                    attendance.setOvertimeHours(BigDecimal.ZERO);
                }
            }

            // Cập nhật bản ghi chấm công
            boolean result = attendanceDAO.update(attendance);
            if (result) {
                ConsoleUI.displaySuccess("Cap nhat ban ghi cham cong thanh cong!");
                displayAttendanceInfo(attendance);
            } else {
                ConsoleUI.displayError("Cap nhat ban ghi cham cong that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat ban ghi cham cong: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteAttendance(Integer attendanceId) {
        try {
            // Kiểm tra ID
            if (!ValidationUtils.isValidId(attendanceId)) {
                ConsoleUI.displayError("ID ban ghi cham cong khong hop le!");
                return false;
            }

            // Kiểm tra bản ghi chấm công có tồn tại không
            Attendance attendance = attendanceDAO.findById(attendanceId);
            if (attendance == null) {
                ConsoleUI.displayError("Ban ghi cham cong khong ton tai!");
                return false;
            }

            // Xóa bản ghi chấm công
            boolean result = attendanceDAO.deleteById(attendanceId);
            if (result) {
                ConsoleUI.displaySuccess("Xoa ban ghi cham cong thanh cong!");
            } else {
                ConsoleUI.displayError("Xoa ban ghi cham cong that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi xoa ban ghi cham cong: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Attendance getAttendanceById(Integer id) {
        try {
            if (!ValidationUtils.isValidId(id)) {
                return null;
            }
            return attendanceDAO.findById(id);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi cham cong: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Attendance> getAllAttendances() {
        try {
            return attendanceDAO.findAll();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay danh sach ban ghi cham cong: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public Attendance getAttendanceByEmployeeAndDate(Integer employeeId, LocalDate date) {
        try {
            if (!ValidationUtils.isValidId(employeeId) || date == null) {
                return null;
            }
            return attendanceDAO.findByEmployeeAndDate(employeeId, date);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim ban ghi cham cong: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Attendance> getAttendancesByEmployee(Integer employeeId) {
        try {
            if (!ValidationUtils.isValidId(employeeId)) {
                return List.of();
            }
            return attendanceDAO.findByEmployee(employeeId);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi cham cong theo nhan vien: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Attendance> getAttendancesByDate(LocalDate date) {
        try {
            if (date == null) {
                return List.of();
            }
            return attendanceDAO.findByDate(date);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi cham cong theo ngay: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Attendance> getAttendancesByDateRange(LocalDate startDate, LocalDate endDate) {
        try {
            if (startDate == null || endDate == null) {
                return List.of();
            }

            if (startDate.isAfter(endDate)) {
                ConsoleUI.displayError("Ngay bat dau khong the sau ngay ket thuc!");
                return List.of();
            }

            return attendanceDAO.findByDateRange(startDate, endDate);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi cham cong theo khoang ngay: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Attendance> getAttendancesByMonth(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return List.of();
            }
            // Sử dụng findByDateRange để lấy theo tháng
            LocalDate startDate = LocalDate.of(year, month, 1);
            LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
            return attendanceDAO.findByDateRange(startDate, endDate);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi cham cong theo thang: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Attendance> getAttendancesByYear(int year) {
        try {
            if (!ValidationUtils.isValidYear(year)) {
                return List.of();
            }
            // Sử dụng findByDateRange để lấy theo năm
            LocalDate startDate = LocalDate.of(year, 1, 1);
            LocalDate endDate = LocalDate.of(year, 12, 31);
            return attendanceDAO.findByDateRange(startDate, endDate);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi cham cong theo nam: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Attendance> getAttendancesByStatus(Attendance.AttendanceStatus status) {
        try {
            if (status == null) {
                return getAllAttendances();
            }
            return attendanceDAO.findByStatus(status);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi cham cong theo trang thai: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Attendance> getOvertimeAttendances() {
        try {
            // Sử dụng searchAttendance với hasOvertime = true
            return attendanceDAO.searchAttendance(null, null, null, null, true);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi cham cong co tang ca: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Attendance> getOvertimeAttendancesByEmployee(Integer employeeId) {
        try {
            if (!ValidationUtils.isValidId(employeeId)) {
                return List.of();
            }
            // Sử dụng searchAttendance với employeeId và hasOvertime = true
            return attendanceDAO.searchAttendance(employeeId, null, null, null, true);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi cham cong tang ca theo nhan vien: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Attendance> getOvertimeAttendancesByDateRange(LocalDate startDate, LocalDate endDate) {
        try {
            if (startDate == null || endDate == null) {
                return List.of();
            }

            if (startDate.isAfter(endDate)) {
                return List.of();
            }

            // Sử dụng searchAttendance với khoảng ngày và hasOvertime = true
            return attendanceDAO.searchAttendance(null, null, startDate, endDate, true);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi cham cong tang ca theo khoang ngay: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Attendance> getLateAttendances() {
        try {
            // Sử dụng searchAttendance với status = LATE
            return attendanceDAO.searchAttendance(null, Attendance.AttendanceStatus.LATE, null, null, null);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi cham cong muon: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Attendance> getLateAttendancesByEmployee(Integer employeeId) {
        try {
            if (!ValidationUtils.isValidId(employeeId)) {
                return List.of();
            }
            // Sử dụng searchAttendance với employeeId và status = LATE
            return attendanceDAO.searchAttendance(employeeId, Attendance.AttendanceStatus.LATE, null, null, null);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi cham cong muon theo nhan vien: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Attendance> getAbsentAttendances() {
        try {
            // Sử dụng searchAttendance với status = ABSENT
            return attendanceDAO.searchAttendance(null, Attendance.AttendanceStatus.ABSENT, null, null, null);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi cham cong vang mat: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Attendance> getAbsentAttendancesByEmployee(Integer employeeId) {
        try {
            if (!ValidationUtils.isValidId(employeeId)) {
                return List.of();
            }
            // Sử dụng searchAttendance với employeeId và status = ABSENT
            return attendanceDAO.searchAttendance(employeeId, Attendance.AttendanceStatus.ABSENT, null, null, null);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ban ghi cham cong vang mat theo nhan vien: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public boolean updateCheckInTime(Integer attendanceId, LocalTime checkInTime) {
        try {
            if (!ValidationUtils.isValidId(attendanceId)) {
                ConsoleUI.displayError("ID ban ghi cham cong khong hop le!");
                return false;
            }

            if (checkInTime == null) {
                ConsoleUI.displayError("Thoi gian vao ca khong hop le!");
                return false;
            }

            Attendance attendance = attendanceDAO.findById(attendanceId);
            if (attendance == null) {
                ConsoleUI.displayError("Ban ghi cham cong khong ton tai!");
                return false;
            }

            attendance.setCheckInTime(checkInTime);

            // Tính lại số giờ làm việc nếu có thời gian ra ca
            if (attendance.getCheckOutTime() != null) {
                double workHours = TimeUtils.calculateWorkHours(
                        checkInTime,
                        attendance.getCheckOutTime(),
                        attendance.getBreakStart(),
                        attendance.getBreakEnd());
                attendance.setTotalHours(BigDecimal.valueOf(workHours));

                if (workHours > 8.0) {
                    attendance.setOvertimeHours(BigDecimal.valueOf(workHours - 8.0));
                } else {
                    attendance.setOvertimeHours(BigDecimal.ZERO);
                }
            }

            boolean result = attendanceDAO.update(attendance);
            if (result) {
                ConsoleUI.displaySuccess("Cap nhat thoi gian vao ca thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat thoi gian vao ca that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat thoi gian vao ca: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateCheckOutTime(Integer attendanceId, LocalTime checkOutTime) {
        try {
            if (!ValidationUtils.isValidId(attendanceId)) {
                ConsoleUI.displayError("ID ban ghi cham cong khong hop le!");
                return false;
            }

            if (checkOutTime == null) {
                ConsoleUI.displayError("Thoi gian tan ca khong hop le!");
                return false;
            }

            Attendance attendance = attendanceDAO.findById(attendanceId);
            if (attendance == null) {
                ConsoleUI.displayError("Ban ghi cham cong khong ton tai!");
                return false;
            }

            attendance.setCheckOutTime(checkOutTime);

            // Tính lại số giờ làm việc nếu có thời gian vào ca
            if (attendance.getCheckInTime() != null) {
                double workHours = TimeUtils.calculateWorkHours(
                        attendance.getCheckInTime(),
                        checkOutTime,
                        attendance.getBreakStart(),
                        attendance.getBreakEnd());
                attendance.setTotalHours(BigDecimal.valueOf(workHours));

                if (workHours > 8.0) {
                    attendance.setOvertimeHours(BigDecimal.valueOf(workHours - 8.0));
                } else {
                    attendance.setOvertimeHours(BigDecimal.ZERO);
                }
            }

            boolean result = attendanceDAO.update(attendance);
            if (result) {
                ConsoleUI.displaySuccess("Cap nhat thoi gian tan ca thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat thoi gian tan ca that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat thoi gian tan ca: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateBreakTime(Integer attendanceId, LocalTime breakStart, LocalTime breakEnd) {
        try {
            if (!ValidationUtils.isValidId(attendanceId)) {
                ConsoleUI.displayError("ID ban ghi cham cong khong hop le!");
                return false;
            }

            // Validate thời gian nghỉ
            if (breakStart != null && breakEnd != null) {
                if (!TimeUtils.isValidBreakTime(breakStart, breakEnd)) {
                    ConsoleUI.displayError("Thoi gian nghi khong hop le!");
                    return false;
                }
            }

            Attendance attendance = attendanceDAO.findById(attendanceId);
            if (attendance == null) {
                ConsoleUI.displayError("Ban ghi cham cong khong ton tai!");
                return false;
            }

            attendance.setBreakStart(breakStart);
            attendance.setBreakEnd(breakEnd);

            // Tính lại số giờ làm việc
            if (attendance.getCheckInTime() != null && attendance.getCheckOutTime() != null) {
                double workHours = TimeUtils.calculateWorkHours(
                        attendance.getCheckInTime(),
                        attendance.getCheckOutTime(),
                        breakStart,
                        breakEnd);
                attendance.setTotalHours(BigDecimal.valueOf(workHours));

                if (workHours > 8.0) {
                    attendance.setOvertimeHours(BigDecimal.valueOf(workHours - 8.0));
                } else {
                    attendance.setOvertimeHours(BigDecimal.ZERO);
                }
            }

            boolean result = attendanceDAO.update(attendance);
            if (result) {
                ConsoleUI.displaySuccess("Cap nhat thoi gian nghi thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat thoi gian nghi that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat thoi gian nghi: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateAttendanceStatus(Integer attendanceId, Attendance.AttendanceStatus status) {
        try {
            if (!ValidationUtils.isValidId(attendanceId)) {
                ConsoleUI.displayError("ID ban ghi cham cong khong hop le!");
                return false;
            }

            if (status == null) {
                ConsoleUI.displayError("Trang thai cham cong khong hop le!");
                return false;
            }

            // Lấy bản ghi chấm công để có thông tin ngày
            Attendance attendance = attendanceDAO.findById(attendanceId);
            if (attendance == null) {
                ConsoleUI.displayError("Ban ghi cham cong khong ton tai!");
                return false;
            }

            boolean result = attendanceDAO.updateStatus(attendance.getEmployeeId(), attendance.getAttendanceDate(),
                    status);
            if (result) {
                ConsoleUI.displaySuccess("Cap nhat trang thai cham cong thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat trang thai cham cong that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat trang thai cham cong: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateNotes(Integer attendanceId, String notes) {
        try {
            if (!ValidationUtils.isValidId(attendanceId)) {
                ConsoleUI.displayError("ID ban ghi cham cong khong hop le!");
                return false;
            }

            Attendance attendance = attendanceDAO.findById(attendanceId);
            if (attendance == null) {
                ConsoleUI.displayError("Ban ghi cham cong khong ton tai!");
                return false;
            }

            attendance.setNotes(notes != null ? ValidationUtils.trimString(notes) : null);
            boolean result = attendanceDAO.update(attendance);

            if (result) {
                ConsoleUI.displaySuccess("Cap nhat ghi chu thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat ghi chu that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat ghi chu: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean recalculateHours(Integer attendanceId) {
        try {
            if (!ValidationUtils.isValidId(attendanceId)) {
                ConsoleUI.displayError("ID ban ghi cham cong khong hop le!");
                return false;
            }

            Attendance attendance = attendanceDAO.findById(attendanceId);
            if (attendance == null) {
                ConsoleUI.displayError("Ban ghi cham cong khong ton tai!");
                return false;
            }

            // Tính lại số giờ làm việc
            if (attendance.getCheckInTime() != null && attendance.getCheckOutTime() != null) {
                double workHours = TimeUtils.calculateWorkHours(
                        attendance.getCheckInTime(),
                        attendance.getCheckOutTime(),
                        attendance.getBreakStart(),
                        attendance.getBreakEnd());
                attendance.setTotalHours(BigDecimal.valueOf(workHours));

                if (workHours > 8.0) {
                    attendance.setOvertimeHours(BigDecimal.valueOf(workHours - 8.0));
                } else {
                    attendance.setOvertimeHours(BigDecimal.ZERO);
                }

                boolean result = attendanceDAO.update(attendance);
                if (result) {
                    ConsoleUI.displaySuccess("Tinh lai so gio lam viec thanh cong!");
                } else {
                    ConsoleUI.displayError("Tinh lai so gio lam viec that bai!");
                }
                return result;
            } else {
                ConsoleUI.displayError("Khong co du thong tin thoi gian de tinh lai!");
                return false;
            }

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh lai so gio lam viec: " + e.getMessage());
            return false;
        }
    }

    @Override
    public double calculateTotalHours(Integer employeeId, LocalDate startDate, LocalDate endDate) {
        try {
            if (!ValidationUtils.isValidId(employeeId) || startDate == null || endDate == null) {
                return 0.0;
            }

            List<Attendance> attendances = getAttendancesByEmployee(employeeId).stream()
                    .filter(att -> !att.getAttendanceDate().isBefore(startDate) &&
                            !att.getAttendanceDate().isAfter(endDate))
                    .collect(Collectors.toList());

            return attendances.stream()
                    .filter(att -> att.getTotalHours() != null)
                    .mapToDouble(att -> att.getTotalHours().doubleValue())
                    .sum();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh tong so gio lam viec: " + e.getMessage());
            return 0.0;
        }
    }

    @Override
    public double calculateTotalOvertimeHours(Integer employeeId, LocalDate startDate, LocalDate endDate) {
        try {
            if (!ValidationUtils.isValidId(employeeId) || startDate == null || endDate == null) {
                return 0.0;
            }

            List<Attendance> attendances = getAttendancesByEmployee(employeeId).stream()
                    .filter(att -> !att.getAttendanceDate().isBefore(startDate) &&
                            !att.getAttendanceDate().isAfter(endDate))
                    .collect(Collectors.toList());

            return attendances.stream()
                    .filter(att -> att.getOvertimeHours() != null)
                    .mapToDouble(att -> att.getOvertimeHours().doubleValue())
                    .sum();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh tong so gio tang ca: " + e.getMessage());
            return 0.0;
        }
    }

    @Override
    public int calculateWorkingDays(Integer employeeId, LocalDate startDate, LocalDate endDate) {
        try {
            if (!ValidationUtils.isValidId(employeeId) || startDate == null || endDate == null) {
                return 0;
            }

            List<Attendance> attendances = attendanceDAO.findByEmployeeAndDateRange(employeeId, startDate, endDate);
            return (int) attendances.stream()
                    .filter(Attendance::isPresent)
                    .count();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh so ngay lam viec: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int calculateAbsentDays(Integer employeeId, LocalDate startDate, LocalDate endDate) {
        try {
            if (!ValidationUtils.isValidId(employeeId) || startDate == null || endDate == null) {
                return 0;
            }

            List<Attendance> attendances = attendanceDAO.findByEmployeeAndDateRange(employeeId, startDate, endDate);
            return (int) attendances.stream()
                    .filter(Attendance::isAbsent)
                    .count();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh so ngay vang mat: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int calculateLateCount(Integer employeeId, LocalDate startDate, LocalDate endDate) {
        try {
            if (!ValidationUtils.isValidId(employeeId) || startDate == null || endDate == null) {
                return 0;
            }

            List<Attendance> attendances = attendanceDAO.findByEmployeeAndDateRange(employeeId, startDate, endDate);
            return (int) attendances.stream()
                    .filter(Attendance::isLate)
                    .count();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh so lan muon: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public boolean hasCheckedIn(Integer employeeId, LocalDate date) {
        try {
            if (!ValidationUtils.isValidId(employeeId) || date == null) {
                return false;
            }

            Attendance attendance = getAttendanceByEmployeeAndDate(employeeId, date);
            return attendance != null && attendance.hasCheckedIn();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi kiem tra da cham cong vao: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean hasCheckedOut(Integer employeeId, LocalDate date) {
        try {
            if (!ValidationUtils.isValidId(employeeId) || date == null) {
                return false;
            }

            Attendance attendance = getAttendanceByEmployeeAndDate(employeeId, date);
            return attendance != null && attendance.hasCheckedOut();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi kiem tra da cham cong ra: " + e.getMessage());
            return false;
        }
    }

    @Override
    public long getAttendanceCount() {
        try {
            return attendanceDAO.count();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem so luong ban ghi cham cong: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getAttendanceCountByEmployee(Integer employeeId) {
        try {
            if (!ValidationUtils.isValidId(employeeId)) {
                return 0;
            }
            return getAttendancesByEmployee(employeeId).size();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem so luong ban ghi cham cong theo nhan vien: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getAttendanceCountByDate(LocalDate date) {
        try {
            if (date == null) {
                return 0;
            }
            return getAttendancesByDate(date).size();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem so luong ban ghi cham cong theo ngay: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getOvertimeAttendanceCount() {
        try {
            return getOvertimeAttendances().size();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem ban ghi cham cong co tang ca: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getLateAttendanceCount() {
        try {
            return getLateAttendances().size();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem ban ghi cham cong muon: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getAbsentAttendanceCount() {
        try {
            return getAbsentAttendances().size();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem ban ghi cham cong vang mat: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public void displayAttendanceInfo(Attendance attendance) {
        if (attendance == null) {
            ConsoleUI.displayWarning("Khong co thong tin ban ghi cham cong!");
            return;
        }

        ConsoleUI.displayHeader("THONG TIN CHAM CONG");
        ConsoleUI.displayInfoBox("Chi tiet ban ghi cham cong",
                "ID: " + attendance.getId(),
                "ID Nhan vien: " + attendance.getEmployeeId(),
                "Ngay cham cong: " + DateUtils.formatDate(attendance.getAttendanceDate()),
                "Thoi gian vao ca: "
                        + (attendance.getCheckInTime() != null ? TimeUtils.formatTime(attendance.getCheckInTime())
                                : "Chua cham cong"),
                "Thoi gian tan ca: "
                        + (attendance.getCheckOutTime() != null ? TimeUtils.formatTime(attendance.getCheckOutTime())
                                : "Chua cham cong"),
                "Thoi gian nghi: " + attendance.getBreakTimeString(),
                "Tong so gio: " + (attendance.getTotalHours() != null
                        ? TimeUtils.formatHoursToString(attendance.getTotalHours().doubleValue())
                        : "0 gio"),
                "So gio tang ca: " + (attendance.getOvertimeHours() != null
                        ? TimeUtils.formatHoursToString(attendance.getOvertimeHours().doubleValue())
                        : "0 gio"),
                "Trang thai: " + attendance.getStatus(),
                "Ghi chu: " + (attendance.getNotes() != null ? attendance.getNotes() : "Khong co"),
                "Ngay tao: " + ConsoleUI.formatDate(attendance.getCreatedAt()),
                "Ngay cap nhat: " + ConsoleUI.formatDate(attendance.getUpdatedAt()));
    }

    @Override
    public void displayAttendanceList(List<Attendance> attendances) {
        if (attendances == null || attendances.isEmpty()) {
            ConsoleUI.displayWarning("Khong co ban ghi cham cong nao!");
            return;
        }

        ConsoleUI.displayHeader("DANH SACH CHAM CONG");

        String[] headers = { "ID", "ID NV", "Ngay", "Vao ca", "Tan ca", "Tong gio", "Tang ca", "Trang thai" };
        String[][] rows = new String[attendances.size()][];

        for (int i = 0; i < attendances.size(); i++) {
            Attendance att = attendances.get(i);
            rows[i] = new String[] {
                    att.getId().toString(),
                    att.getEmployeeId().toString(),
                    DateUtils.formatDate(att.getAttendanceDate()),
                    att.getCheckInTime() != null ? TimeUtils.formatTime(att.getCheckInTime()) : "",
                    att.getCheckOutTime() != null ? TimeUtils.formatTime(att.getCheckOutTime()) : "",
                    att.getTotalHours() != null ? TimeUtils.formatHoursToString(att.getTotalHours().doubleValue())
                            : "0 gio",
                    att.getOvertimeHours() != null ? TimeUtils.formatHoursToString(att.getOvertimeHours().doubleValue())
                            : "0 gio",
                    att.getStatus().toString()
            };
        }

        ConsoleUI.displayTable(headers, rows);
    }

    @Override
    public void displayAttendanceStatistics() {
        try {
            ConsoleUI.displayHeader("THONG KE CHAM CONG");

            long totalAttendances = getAttendanceCount();
            int overtimeCount = getOvertimeAttendanceCount();
            int lateCount = getLateAttendanceCount();
            int absentCount = getAbsentAttendanceCount();

            ConsoleUI.displayInfoBox("Thong ke tong quan",
                    "Tong so ban ghi cham cong: " + totalAttendances,
                    "Ban ghi co tang ca: " + overtimeCount,
                    "Ban ghi muon: " + lateCount,
                    "Ban ghi vang mat: " + absentCount);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi hien thi thong ke: " + e.getMessage());
        }
    }

    @Override
    public List<Attendance> searchAttendances(Integer employeeId, LocalDate startDate, LocalDate endDate,
            Attendance.AttendanceStatus status, Boolean hasOvertime) {
        try {
            return attendanceDAO.searchAttendance(employeeId, status, startDate, endDate, hasOvertime);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim kiem ban ghi cham cong: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Attendance> sortAttendancesByDate(List<Attendance> attendances) {
        try {
            if (attendances == null || attendances.isEmpty()) {
                return List.of();
            }

            return attendances.stream()
                    .sorted((a1, a2) -> a1.getAttendanceDate().compareTo(a2.getAttendanceDate()))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi sap xep ban ghi cham cong theo ngay: " + e.getMessage());
            return attendances != null ? attendances : List.of();
        }
    }

    @Override
    public List<Attendance> sortAttendancesByHours(List<Attendance> attendances) {
        try {
            if (attendances == null || attendances.isEmpty()) {
                return List.of();
            }

            return attendances.stream()
                    .sorted((a1, a2) -> {
                        BigDecimal hours1 = a1.getTotalHours() != null ? a1.getTotalHours() : BigDecimal.ZERO;
                        BigDecimal hours2 = a2.getTotalHours() != null ? a2.getTotalHours() : BigDecimal.ZERO;
                        return hours2.compareTo(hours1); // Sắp xếp giảm dần
                    })
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi sap xep ban ghi cham cong theo so gio: " + e.getMessage());
            return attendances != null ? attendances : List.of();
        }
    }

    @Override
    public String getEmployeeWithMostHours(LocalDate startDate, LocalDate endDate) {
        try {
            if (startDate == null || endDate == null) {
                return "Khong co du lieu";
            }

            List<Attendance> attendances = getAttendancesByDateRange(startDate, endDate);
            if (attendances.isEmpty()) {
                return "Khong co ban ghi cham cong";
            }

            // Nhóm theo employeeId và tính tổng giờ
            var employeeHoursMap = attendances.stream()
                    .filter(att -> att.getTotalHours() != null)
                    .collect(Collectors.groupingBy(
                            Attendance::getEmployeeId,
                            Collectors.reducing(BigDecimal.ZERO,
                                    Attendance::getTotalHours,
                                    BigDecimal::add)));

            if (employeeHoursMap.isEmpty()) {
                return "Khong co du lieu so gio lam viec";
            }

            // Tìm employee có tổng giờ cao nhất
            var maxEntry = employeeHoursMap.entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .orElse(null);

            if (maxEntry != null) {
                return "Nhan vien ID " + maxEntry.getKey() +
                        " voi " + TimeUtils.formatHoursToString(maxEntry.getValue().doubleValue()) +
                        " gio lam viec";
            }

            return "Khong tim thay du lieu";

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim nhan vien co nhieu gio lam nhat: " + e.getMessage());
            return "Loi khi xu ly du lieu";
        }
    }

    @Override
    public String getEmployeeWithMostOvertime(LocalDate startDate, LocalDate endDate) {
        try {
            if (startDate == null || endDate == null) {
                return "Khong co du lieu";
            }

            List<Attendance> attendances = getOvertimeAttendancesByDateRange(startDate, endDate);
            if (attendances.isEmpty()) {
                return "Khong co ban ghi tang ca";
            }

            // Nhóm theo employeeId và tính tổng giờ tăng ca
            var employeeOvertimeMap = attendances.stream()
                    .filter(att -> att.getOvertimeHours() != null)
                    .collect(Collectors.groupingBy(
                            Attendance::getEmployeeId,
                            Collectors.reducing(BigDecimal.ZERO,
                                    Attendance::getOvertimeHours,
                                    BigDecimal::add)));

            if (employeeOvertimeMap.isEmpty()) {
                return "Khong co du lieu tang ca";
            }

            // Tìm employee có tổng giờ tăng ca cao nhất
            var maxEntry = employeeOvertimeMap.entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .orElse(null);

            if (maxEntry != null) {
                return "Nhan vien ID " + maxEntry.getKey() +
                        " voi " + TimeUtils.formatHoursToString(maxEntry.getValue().doubleValue()) +
                        " gio tang ca";
            }

            return "Khong tim thay du lieu";

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim nhan vien co nhieu gio tang ca nhat: " + e.getMessage());
            return "Loi khi xu ly du lieu";
        }
    }

    @Override
    public String getAttendanceReport(Integer employeeId, LocalDate startDate, LocalDate endDate) {
        try {
            if (startDate == null || endDate == null) {
                return "Ngay bat dau va ngay ket thuc khong duoc rong";
            }

            List<Attendance> attendances;
            if (employeeId != null) {
                attendances = getAttendancesByEmployee(employeeId).stream()
                        .filter(att -> !att.getAttendanceDate().isBefore(startDate) &&
                                !att.getAttendanceDate().isAfter(endDate))
                        .collect(Collectors.toList());
            } else {
                attendances = getAttendancesByDateRange(startDate, endDate);
            }

            if (attendances.isEmpty()) {
                return "Khong co ban ghi cham cong trong khoang thoi gian nay";
            }

            // Tính toán thống kê
            int totalRecords = attendances.size();
            int presentCount = (int) attendances.stream().filter(Attendance::isPresent).count();
            int absentCount = (int) attendances.stream().filter(Attendance::isAbsent).count();
            int lateCount = (int) attendances.stream().filter(Attendance::isLate).count();
            int overtimeCount = (int) attendances.stream().filter(Attendance::hasOvertime).count();

            double totalHours = attendances.stream()
                    .filter(att -> att.getTotalHours() != null)
                    .mapToDouble(att -> att.getTotalHours().doubleValue())
                    .sum();

            double totalOvertimeHours = attendances.stream()
                    .filter(att -> att.getOvertimeHours() != null)
                    .mapToDouble(att -> att.getOvertimeHours().doubleValue())
                    .sum();

            return String.format(
                    "BAO CAO CHAM CONG\n" +
                            "Khoang thoi gian: %s - %s\n" +
                            "Tong so ban ghi: %d\n" +
                            "Co mat: %d\n" +
                            "Vang mat: %d\n" +
                            "Muon: %d\n" +
                            "Co tang ca: %d\n" +
                            "Tong so gio lam viec: %s\n" +
                            "Tong so gio tang ca: %s",
                    DateUtils.formatDate(startDate),
                    DateUtils.formatDate(endDate),
                    totalRecords,
                    presentCount,
                    absentCount,
                    lateCount,
                    overtimeCount,
                    TimeUtils.formatHoursToString(totalHours),
                    TimeUtils.formatHoursToString(totalOvertimeHours));

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tao bao cao cham cong: " + e.getMessage());
            return "Loi khi tao bao cao";
        }
    }

    @Override
    public String getMonthlyAttendanceReport(int month, int year) {
        try {
            if (!ValidationUtils.isValidMonth(month) || !ValidationUtils.isValidYear(year)) {
                return "Thang hoac nam khong hop le";
            }

            return attendanceDAO.getMonthlyAttendanceReport(year, month);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tao bao cao cham cong theo thang: " + e.getMessage());
            return "Loi khi tao bao cao";
        }
    }

    @Override
    public String getYearlyAttendanceReport(int year) {
        try {
            if (!ValidationUtils.isValidYear(year)) {
                return "Nam khong hop le";
            }

            LocalDate startDate = LocalDate.of(year, 1, 1);
            LocalDate endDate = LocalDate.of(year, 12, 31);
            return getAttendanceReport(null, startDate, endDate);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tao bao cao cham cong theo nam: " + e.getMessage());
            return "Loi khi tao bao cao";
        }
    }

    @Override
    public String getOvertimeReport(LocalDate startDate, LocalDate endDate) {
        try {
            if (startDate == null || endDate == null) {
                return "Ngay bat dau va ngay ket thuc khong duoc rong";
            }

            List<Attendance> overtimeAttendances = getOvertimeAttendancesByDateRange(startDate, endDate);

            if (overtimeAttendances.isEmpty()) {
                return "Khong co ban ghi tang ca trong khoang thoi gian nay";
            }

            double totalOvertimeHours = overtimeAttendances.stream()
                    .filter(att -> att.getOvertimeHours() != null)
                    .mapToDouble(att -> att.getOvertimeHours().doubleValue())
                    .sum();

            int uniqueEmployees = (int) overtimeAttendances.stream()
                    .map(Attendance::getEmployeeId)
                    .distinct()
                    .count();

            return String.format(
                    "BAO CAO TANG CA\n" +
                            "Khoang thoi gian: %s - %s\n" +
                            "Tong so ban ghi tang ca: %d\n" +
                            "So nhan vien co tang ca: %d\n" +
                            "Tong so gio tang ca: %s",
                    DateUtils.formatDate(startDate),
                    DateUtils.formatDate(endDate),
                    overtimeAttendances.size(),
                    uniqueEmployees,
                    TimeUtils.formatHoursToString(totalOvertimeHours));

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tao bao cao tang ca: " + e.getMessage());
            return "Loi khi tao bao cao";
        }
    }

    @Override
    public String getLateReport(LocalDate startDate, LocalDate endDate) {
        try {
            if (startDate == null || endDate == null) {
                return "Ngay bat dau va ngay ket thuc khong duoc rong";
            }

            List<Attendance> lateAttendances = getLateAttendances().stream()
                    .filter(att -> !att.getAttendanceDate().isBefore(startDate) &&
                            !att.getAttendanceDate().isAfter(endDate))
                    .collect(Collectors.toList());

            if (lateAttendances.isEmpty()) {
                return "Khong co ban ghi muon trong khoang thoi gian nay";
            }

            int uniqueEmployees = (int) lateAttendances.stream()
                    .map(Attendance::getEmployeeId)
                    .distinct()
                    .count();

            return String.format(
                    "BAO CAO MUON\n" +
                            "Khoang thoi gian: %s - %s\n" +
                            "Tong so ban ghi muon: %d\n" +
                            "So nhan vien muon: %d",
                    DateUtils.formatDate(startDate),
                    DateUtils.formatDate(endDate),
                    lateAttendances.size(),
                    uniqueEmployees);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tao bao cao muon: " + e.getMessage());
            return "Loi khi tao bao cao";
        }
    }

    @Override
    public String getAbsentReport(LocalDate startDate, LocalDate endDate) {
        try {
            if (startDate == null || endDate == null) {
                return "Ngay bat dau va ngay ket thuc khong duoc rong";
            }

            List<Attendance> absentAttendances = getAbsentAttendances().stream()
                    .filter(att -> !att.getAttendanceDate().isBefore(startDate) &&
                            !att.getAttendanceDate().isAfter(endDate))
                    .collect(Collectors.toList());

            if (absentAttendances.isEmpty()) {
                return "Khong co ban ghi vang mat trong khoang thoi gian nay";
            }

            int uniqueEmployees = (int) absentAttendances.stream()
                    .map(Attendance::getEmployeeId)
                    .distinct()
                    .count();

            return String.format(
                    "BAO CAO VANG MAT\n" +
                            "Khoang thoi gian: %s - %s\n" +
                            "Tong so ban ghi vang mat: %d\n" +
                            "So nhan vien vang mat: %d",
                    DateUtils.formatDate(startDate),
                    DateUtils.formatDate(endDate),
                    absentAttendances.size(),
                    uniqueEmployees);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tao bao cao vang mat: " + e.getMessage());
            return "Loi khi tao bao cao";
        }
    }
}
