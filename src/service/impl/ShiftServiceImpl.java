package service.impl;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;
import dao.impl.ShiftDAOImpl;
import model.Shift;
import service.ShiftService;
import utils.ConsoleUI;
import utils.ValidationUtils;
import utils.TimeUtils;

/**
 * Implementation của ShiftService
 * Cung cấp các phương thức business logic cho quản lý ca làm việc
 */
public class ShiftServiceImpl implements ShiftService {

    private ShiftDAOImpl shiftDAO;

    /**
     * Constructor - khởi tạo DAO
     */
    public ShiftServiceImpl() {
        this.shiftDAO = new ShiftDAOImpl();
    }

    @Override
    public boolean createShift(Shift shift) {
        try {
            // Kiểm tra dữ liệu đầu vào
            if (shift == null) {
                ConsoleUI.displayError("Ca lam viec khong duoc rong!");
                return false;
            }

            // Validate dữ liệu
            if (!shift.isValid()) {
                ConsoleUI.displayError("Du lieu ca lam viec khong hop le!");
                return false;
            }

            // Kiểm tra tên ca đã tồn tại chưa
            if (isNameExists(shift.getName(), null)) {
                ConsoleUI.displayError("Ten ca lam viec da ton tai!");
                return false;
            }

            // Kiểm tra thời gian ca có trùng không
            if (isTimeOverlap(shift.getStartTime(), shift.getEndTime(), null)) {
                ConsoleUI.displayError("Thoi gian ca lam viec bi trung!");
                return false;
            }

            // Chuẩn hóa dữ liệu
            shift.setName(ValidationUtils.trimString(shift.getName()));
            if (shift.getBreakDuration() == null) {
                shift.setBreakDuration(60); // Mặc định nghỉ 60 phút
            }
            if (shift.getHourlyRate() == null) {
                shift.setHourlyRate(BigDecimal.ZERO);
            }
            if (shift.getIsActive() == null) {
                shift.setIsActive(true);
            }

            // Tạo ca làm việc
            boolean result = shiftDAO.create(shift);
            if (result) {
                ConsoleUI.displaySuccess("Tao ca lam viec thanh cong!");
                displayShiftInfo(shift);
            } else {
                ConsoleUI.displayError("Tao ca lam viec that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tao ca lam viec: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateShift(Shift shift) {
        try {
            // Kiểm tra dữ liệu đầu vào
            if (shift == null) {
                ConsoleUI.displayError("Ca lam viec khong duoc rong!");
                return false;
            }

            if (!ValidationUtils.isValidId(shift.getId())) {
                ConsoleUI.displayError("ID ca lam viec khong hop le!");
                return false;
            }

            // Validate dữ liệu
            if (!shift.isValid()) {
                ConsoleUI.displayError("Du lieu ca lam viec khong hop le!");
                return false;
            }

            // Kiểm tra ca làm việc có tồn tại không
            Shift existingShift = shiftDAO.findById(shift.getId());
            if (existingShift == null) {
                ConsoleUI.displayError("Ca lam viec khong ton tai!");
                return false;
            }

            // Kiểm tra tên ca đã tồn tại chưa (trừ ca hiện tại)
            if (isNameExists(shift.getName(), shift.getId())) {
                ConsoleUI.displayError("Ten ca lam viec da ton tai!");
                return false;
            }

            // Kiểm tra thời gian ca có trùng không (trừ ca hiện tại)
            if (isTimeOverlap(shift.getStartTime(), shift.getEndTime(), shift.getId())) {
                ConsoleUI.displayError("Thoi gian ca lam viec bi trung!");
                return false;
            }

            // Chuẩn hóa dữ liệu
            shift.setName(ValidationUtils.trimString(shift.getName()));

            // Cập nhật ca làm việc
            boolean result = shiftDAO.update(shift);
            if (result) {
                ConsoleUI.displaySuccess("Cap nhat ca lam viec thanh cong!");
                displayShiftInfo(shift);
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
    public boolean deleteShift(Integer shiftId) {
        try {
            // Kiểm tra ID
            if (!ValidationUtils.isValidId(shiftId)) {
                ConsoleUI.displayError("ID ca lam viec khong hop le!");
                return false;
            }

            // Kiểm tra ca làm việc có tồn tại không
            Shift shift = shiftDAO.findById(shiftId);
            if (shift == null) {
                ConsoleUI.displayError("Ca lam viec khong ton tai!");
                return false;
            }

            // Kiểm tra có thể xóa không
            if (!canDeleteShift(shiftId)) {
                ConsoleUI.displayError("Khong the xoa ca lam viec co nhan vien!");
                return false;
            }

            // Xóa ca làm việc
            boolean result = shiftDAO.deleteById(shiftId);
            if (result) {
                ConsoleUI.displaySuccess("Xoa ca lam viec thanh cong!");
            } else {
                ConsoleUI.displayError("Xoa ca lam viec that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi xoa ca lam viec: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Shift getShiftById(Integer id) {
        try {
            if (!ValidationUtils.isValidId(id)) {
                return null;
            }
            return shiftDAO.findById(id);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ca lam viec: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Shift> getAllShifts() {
        try {
            return shiftDAO.findAll();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay danh sach ca lam viec: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public Shift getShiftByName(String name) {
        try {
            if (ValidationUtils.isEmpty(name)) {
                return null;
            }
            return shiftDAO.findByName(ValidationUtils.trimString(name));
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim ca lam viec theo ten: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Shift> searchShiftsByName(String name) {
        try {
            if (ValidationUtils.isEmpty(name)) {
                return getAllShifts();
            }
            String searchName = ValidationUtils.normalizeString(name);
            return getAllShifts().stream()
                    .filter(shift -> ValidationUtils.normalizeString(shift.getName()).contains(searchName))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim kiem ca lam viec: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Shift> getActiveShifts() {
        try {
            return shiftDAO.findByStatus(true);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ca lam viec dang hoat dong: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Shift> getInactiveShifts() {
        try {
            return shiftDAO.findByStatus(false);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ca lam viec da ngung hoat dong: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Shift> getShiftsByTimeRange(LocalTime startTime, LocalTime endTime) {
        try {
            if (startTime == null || endTime == null) {
                return List.of();
            }
            return shiftDAO.findByTimeRange(startTime, endTime);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ca lam viec theo khoang thoi gian: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Shift> getShiftsByStartTime(LocalTime startTime) {
        try {
            if (startTime == null) {
                return List.of();
            }
            return getAllShifts().stream()
                    .filter(shift -> shift.getStartTime() != null && shift.getStartTime().equals(startTime))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ca lam viec theo gio bat dau: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Shift> getShiftsByEndTime(LocalTime endTime) {
        try {
            if (endTime == null) {
                return List.of();
            }
            return getAllShifts().stream()
                    .filter(shift -> shift.getEndTime() != null && shift.getEndTime().equals(endTime))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ca lam viec theo gio ket thuc: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Shift> getShiftsByHourlyRate(double minHourlyRate, double maxHourlyRate) {
        try {
            if (!ValidationUtils.isValidHourlyRate(minHourlyRate)
                    || !ValidationUtils.isValidHourlyRate(maxHourlyRate)) {
                return List.of();
            }
            if (minHourlyRate > maxHourlyRate) {
                return List.of();
            }

            BigDecimal minRate = BigDecimal.valueOf(minHourlyRate);
            BigDecimal maxRate = BigDecimal.valueOf(maxHourlyRate);

            return getAllShifts().stream()
                    .filter(shift -> shift.getHourlyRate() != null &&
                            shift.getHourlyRate().compareTo(minRate) >= 0 &&
                            shift.getHourlyRate().compareTo(maxRate) <= 0)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ca lam viec theo muc luong: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public boolean updateShiftStatus(Integer shiftId, boolean isActive) {
        try {
            if (!ValidationUtils.isValidId(shiftId)) {
                ConsoleUI.displayError("ID ca lam viec khong hop le!");
                return false;
            }

            boolean result = shiftDAO.updateStatus(shiftId, isActive);
            if (result) {
                ConsoleUI.displaySuccess("Cap nhat trang thai ca lam viec thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat trang thai ca lam viec that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat trang thai ca lam viec: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateHourlyRate(Integer shiftId, double hourlyRate) {
        try {
            if (!ValidationUtils.isValidId(shiftId)) {
                ConsoleUI.displayError("ID ca lam viec khong hop le!");
                return false;
            }

            if (!ValidationUtils.isValidHourlyRate(hourlyRate)) {
                ConsoleUI.displayError("Muc luong theo gio khong hop le!");
                return false;
            }

            Shift shift = shiftDAO.findById(shiftId);
            if (shift == null) {
                ConsoleUI.displayError("Ca lam viec khong ton tai!");
                return false;
            }

            shift.setHourlyRate(BigDecimal.valueOf(hourlyRate));
            boolean result = shiftDAO.update(shift);

            if (result) {
                ConsoleUI.displaySuccess("Cap nhat muc luong theo gio thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat muc luong theo gio that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat muc luong theo gio: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateShiftTime(Integer shiftId, LocalTime startTime, LocalTime endTime) {
        try {
            if (!ValidationUtils.isValidId(shiftId)) {
                ConsoleUI.displayError("ID ca lam viec khong hop le!");
                return false;
            }

            if (!TimeUtils.isValidShiftTime(startTime, endTime)) {
                ConsoleUI.displayError("Thoi gian ca lam viec khong hop le!");
                return false;
            }

            // Kiểm tra thời gian ca có trùng không (trừ ca hiện tại)
            if (isTimeOverlap(startTime, endTime, shiftId)) {
                ConsoleUI.displayError("Thoi gian ca lam viec bi trung!");
                return false;
            }

            Shift shift = shiftDAO.findById(shiftId);
            if (shift == null) {
                ConsoleUI.displayError("Ca lam viec khong ton tai!");
                return false;
            }

            shift.setStartTime(startTime);
            shift.setEndTime(endTime);
            boolean result = shiftDAO.update(shift);

            if (result) {
                ConsoleUI.displaySuccess("Cap nhat thoi gian ca lam viec thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat thoi gian ca lam viec that bai!");
            }
            return result;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat thoi gian ca lam viec: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateBreakDuration(Integer shiftId, int breakDuration) {
        try {
            if (!ValidationUtils.isValidId(shiftId)) {
                ConsoleUI.displayError("ID ca lam viec khong hop le!");
                return false;
            }

            if (breakDuration < 0) {
                ConsoleUI.displayError("Thoi gian nghi khong hop le!");
                return false;
            }

            Shift shift = shiftDAO.findById(shiftId);
            if (shift == null) {
                ConsoleUI.displayError("Ca lam viec khong ton tai!");
                return false;
            }

            shift.setBreakDuration(breakDuration);
            boolean result = shiftDAO.update(shift);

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
    public boolean isNameExists(String name, Integer excludeId) {
        try {
            if (ValidationUtils.isEmpty(name)) {
                return false;
            }

            String trimmedName = ValidationUtils.trimString(name);
            Shift existingShift = shiftDAO.findByName(trimmedName);

            if (existingShift == null) {
                return false;
            }

            // Nếu có excludeId, kiểm tra xem có phải cùng ca làm việc không
            if (excludeId != null && existingShift.getId().equals(excludeId)) {
                return false;
            }

            return true;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi kiem tra ten ca lam viec: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean isTimeOverlap(LocalTime startTime, LocalTime endTime, Integer excludeId) {
        try {
            if (startTime == null || endTime == null) {
                return false;
            }

            // Lấy tất cả ca làm việc
            List<Shift> allShifts = getAllShifts();

            for (Shift shift : allShifts) {
                // Bỏ qua ca hiện tại nếu đang cập nhật
                if (excludeId != null && shift.getId().equals(excludeId)) {
                    continue;
                }

                // Kiểm tra trùng thời gian
                if (TimeUtils.isTimeInShift(startTime, shift.getStartTime(), shift.getEndTime()) ||
                        TimeUtils.isTimeInShift(endTime, shift.getStartTime(), shift.getEndTime()) ||
                        TimeUtils.isTimeInShift(shift.getStartTime(), startTime, endTime) ||
                        TimeUtils.isTimeInShift(shift.getEndTime(), startTime, endTime)) {
                    return true;
                }
            }

            return false;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi kiem tra thoi gian trung: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean hasEmployees(Integer shiftId) {
        try {
            if (!ValidationUtils.isValidId(shiftId)) {
                return false;
            }
            return shiftDAO.countEmployees(shiftId) > 0;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi kiem tra nhan vien ca lam viec: " + e.getMessage());
            return false;
        }
    }

    @Override
    public int getEmployeeCount(Integer shiftId) {
        try {
            if (!ValidationUtils.isValidId(shiftId)) {
                return 0;
            }
            return shiftDAO.countEmployees(shiftId);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem so luong nhan vien: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public long getShiftCount() {
        try {
            return shiftDAO.count();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem so luong ca lam viec: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getActiveShiftCount() {
        try {
            return getActiveShifts().size();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem ca lam viec dang hoat dong: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getInactiveShiftCount() {
        try {
            return getInactiveShifts().size();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem ca lam viec da ngung hoat dong: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public boolean canDeleteShift(Integer shiftId) {
        return !hasEmployees(shiftId);
    }

    @Override
    public List<Shift> getDeletableShifts() {
        try {
            return getAllShifts().stream()
                    .filter(shift -> canDeleteShift(shift.getId()))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay ca lam viec co the xoa: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public double calculateWorkHours(Integer shiftId) {
        try {
            Shift shift = getShiftById(shiftId);
            if (shift == null) {
                return 0.0;
            }
            return shift.getWorkHours();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh so gio lam viec: " + e.getMessage());
            return 0.0;
        }
    }

    @Override
    public Shift getLongestShift() {
        try {
            List<Shift> shifts = getAllShifts();
            if (shifts.isEmpty()) {
                return null;
            }

            return shifts.stream()
                    .max((s1, s2) -> Double.compare(s1.getWorkHours(), s2.getWorkHours()))
                    .orElse(null);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim ca lam viec dai nhat: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Shift getShortestShift() {
        try {
            List<Shift> shifts = getAllShifts();
            if (shifts.isEmpty()) {
                return null;
            }

            return shifts.stream()
                    .min((s1, s2) -> Double.compare(s1.getWorkHours(), s2.getWorkHours()))
                    .orElse(null);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim ca lam viec ngan nhat: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Shift getHighestPaidShift() {
        try {
            List<Shift> shifts = getAllShifts();
            if (shifts.isEmpty()) {
                return null;
            }

            return shifts.stream()
                    .filter(shift -> shift.getHourlyRate() != null)
                    .max((s1, s2) -> s1.getHourlyRate().compareTo(s2.getHourlyRate()))
                    .orElse(null);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim ca lam viec co luong cao nhat: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Shift getLowestPaidShift() {
        try {
            List<Shift> shifts = getAllShifts();
            if (shifts.isEmpty()) {
                return null;
            }

            return shifts.stream()
                    .filter(shift -> shift.getHourlyRate() != null)
                    .min((s1, s2) -> s1.getHourlyRate().compareTo(s2.getHourlyRate()))
                    .orElse(null);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim ca lam viec co luong thap nhat: " + e.getMessage());
            return null;
        }
    }

    @Override
    public void displayShiftInfo(Shift shift) {
        if (shift == null) {
            ConsoleUI.displayWarning("Khong co thong tin ca lam viec!");
            return;
        }

        ConsoleUI.displayHeader("THONG TIN CA LAM VIEC");
        ConsoleUI.displayInfoBox("Chi tiet ca lam viec",
                "ID: " + shift.getId(),
                "Ten: " + shift.getName(),
                "Thoi gian: " + shift.getTimeRangeString(),
                "Thoi gian nghi: "
                        + (shift.getBreakDuration() != null ? shift.getBreakDuration() + " phut" : "Khong co"),
                "So gio lam viec: " + TimeUtils.formatHoursToString(shift.getWorkHours()),
                "Muc luong theo gio: " + ConsoleUI.formatCurrency(shift.getHourlyRate()),
                "Trang thai: " + (shift.isActive() ? "Dang hoat dong" : "Da ngung"),
                "So nhan vien: " + getEmployeeCount(shift.getId()),
                "Ngay tao: " + ConsoleUI.formatDate(shift.getCreatedAt()),
                "Ngay cap nhat: " + ConsoleUI.formatDate(shift.getUpdatedAt()));
    }

    @Override
    public void displayShiftList(List<Shift> shifts) {
        if (shifts == null || shifts.isEmpty()) {
            ConsoleUI.displayWarning("Khong co ca lam viec nao!");
            return;
        }

        ConsoleUI.displayHeader("DANH SACH CA LAM VIEC");

        String[] headers = { "ID", "Ten", "Thoi gian", "Gio lam", "Luong/gio", "Trang thai", "So NV" };
        String[][] rows = new String[shifts.size()][];

        for (int i = 0; i < shifts.size(); i++) {
            Shift shift = shifts.get(i);
            rows[i] = new String[] {
                    shift.getId().toString(),
                    shift.getName(),
                    shift.getTimeRangeString(),
                    TimeUtils.formatHoursToString(shift.getWorkHours()),
                    ConsoleUI.formatCurrency(shift.getHourlyRate()),
                    shift.isActive() ? "Hoat dong" : "Ngung",
                    String.valueOf(getEmployeeCount(shift.getId()))
            };
        }

        ConsoleUI.displayTable(headers, rows);
    }

    @Override
    public void displayShiftStatistics() {
        try {
            ConsoleUI.displayHeader("THONG KE CA LAM VIEC");

            long totalShifts = getShiftCount();
            int activeShifts = getActiveShiftCount();
            int inactiveShifts = getInactiveShiftCount();
            int deletableShifts = getDeletableShifts().size();

            ConsoleUI.displayInfoBox("Thong ke tong quan",
                    "Tong so ca lam viec: " + totalShifts,
                    "Ca dang hoat dong: " + activeShifts,
                    "Ca da ngung hoat dong: " + inactiveShifts,
                    "Ca co the xoa: " + deletableShifts);

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi hien thi thong ke: " + e.getMessage());
        }
    }

    @Override
    public List<Shift> searchShifts(String name, Boolean isActive, Double minHourlyRate, Double maxHourlyRate) {
        try {
            List<Shift> shifts = getAllShifts();

            // Lọc theo tên
            if (!ValidationUtils.isEmpty(name)) {
                String searchName = ValidationUtils.normalizeString(name);
                shifts = shifts.stream()
                        .filter(shift -> ValidationUtils.normalizeString(shift.getName()).contains(searchName))
                        .collect(Collectors.toList());
            }

            // Lọc theo trạng thái
            if (isActive != null) {
                shifts = shifts.stream()
                        .filter(shift -> shift.isActive() == isActive)
                        .collect(Collectors.toList());
            }

            // Lọc theo mức lương
            if (minHourlyRate != null && maxHourlyRate != null) {
                BigDecimal minRate = BigDecimal.valueOf(minHourlyRate);
                BigDecimal maxRate = BigDecimal.valueOf(maxHourlyRate);
                shifts = shifts.stream()
                        .filter(shift -> shift.getHourlyRate() != null &&
                                shift.getHourlyRate().compareTo(minRate) >= 0 &&
                                shift.getHourlyRate().compareTo(maxRate) <= 0)
                        .collect(Collectors.toList());
            }

            return shifts;

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim kiem ca lam viec: " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Shift> sortShiftsByStartTime(List<Shift> shifts) {
        try {
            if (shifts == null || shifts.isEmpty()) {
                return shifts;
            }

            return shifts.stream()
                    .filter(shift -> shift.getStartTime() != null)
                    .sorted((s1, s2) -> s1.getStartTime().compareTo(s2.getStartTime()))
                    .collect(Collectors.toList());

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi sap xep ca lam viec theo gio bat dau: " + e.getMessage());
            return shifts;
        }
    }

    @Override
    public List<Shift> sortShiftsByHourlyRate(List<Shift> shifts) {
        try {
            if (shifts == null || shifts.isEmpty()) {
                return shifts;
            }

            return shifts.stream()
                    .filter(shift -> shift.getHourlyRate() != null)
                    .sorted((s1, s2) -> s1.getHourlyRate().compareTo(s2.getHourlyRate()))
                    .collect(Collectors.toList());

        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi sap xep ca lam viec theo muc luong: " + e.getMessage());
            return shifts;
        }
    }
}
