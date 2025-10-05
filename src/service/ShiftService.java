package service;

import java.time.LocalTime;
import java.util.List;
import model.Shift;

/**
 * Interface Service cho Shift
 * Định nghĩa các phương thức business logic cho quản lý ca làm việc
 */
public interface ShiftService {

    /**
     * Tạo mới ca làm việc với validation và thông báo kết quả
     * 
     * @param shift Ca làm việc cần tạo
     * @return true nếu tạo thành công
     */
    boolean createShift(Shift shift);

    /**
     * Cập nhật ca làm việc với validation và thông báo kết quả
     * 
     * @param shift Ca làm việc cần cập nhật
     * @return true nếu cập nhật thành công
     */
    boolean updateShift(Shift shift);

    /**
     * Xóa ca làm việc với thông báo kết quả
     * 
     * @param shiftId ID ca làm việc cần xóa
     * @return true nếu xóa thành công
     */
    boolean deleteShift(Integer shiftId);

    /**
     * Lấy ca làm việc theo ID
     * 
     * @param id ID ca làm việc
     * @return Ca làm việc nếu tìm thấy, null nếu không
     */
    Shift getShiftById(Integer id);

    /**
     * Lấy tất cả ca làm việc
     * 
     * @return Danh sách tất cả ca làm việc
     */
    List<Shift> getAllShifts();

    /**
     * Tìm ca làm việc theo tên
     * 
     * @param name Tên ca làm việc cần tìm
     * @return Ca làm việc nếu tìm thấy, null nếu không
     */
    Shift getShiftByName(String name);

    /**
     * Tìm kiếm ca làm việc theo tên (partial match)
     * 
     * @param name Tên ca làm việc cần tìm
     * @return Danh sách ca làm việc khớp
     */
    List<Shift> searchShiftsByName(String name);

    /**
     * Lấy ca làm việc đang hoạt động
     * 
     * @return Danh sách ca làm việc đang hoạt động
     */
    List<Shift> getActiveShifts();

    /**
     * Lấy ca làm việc đã ngừng hoạt động
     * 
     * @return Danh sách ca làm việc đã ngừng hoạt động
     */
    List<Shift> getInactiveShifts();

    /**
     * Tìm ca làm việc theo khoảng thời gian
     * 
     * @param startTime Thời gian bắt đầu
     * @param endTime   Thời gian kết thúc
     * @return Danh sách ca làm việc khớp
     */
    List<Shift> getShiftsByTimeRange(LocalTime startTime, LocalTime endTime);

    /**
     * Tìm ca làm việc theo giờ bắt đầu
     * 
     * @param startTime Thời gian bắt đầu
     * @return Danh sách ca làm việc bắt đầu vào giờ này
     */
    List<Shift> getShiftsByStartTime(LocalTime startTime);

    /**
     * Tìm ca làm việc theo giờ kết thúc
     * 
     * @param endTime Thời gian kết thúc
     * @return Danh sách ca làm việc kết thúc vào giờ này
     */
    List<Shift> getShiftsByEndTime(LocalTime endTime);

    /**
     * Tìm ca làm việc theo mức lương theo giờ
     * 
     * @param minHourlyRate Mức lương theo giờ tối thiểu
     * @param maxHourlyRate Mức lương theo giờ tối đa
     * @return Danh sách ca làm việc trong khoảng lương
     */
    List<Shift> getShiftsByHourlyRate(double minHourlyRate, double maxHourlyRate);

    /**
     * Cập nhật trạng thái ca làm việc
     * 
     * @param shiftId  ID ca làm việc
     * @param isActive Trạng thái hoạt động
     * @return true nếu cập nhật thành công
     */
    boolean updateShiftStatus(Integer shiftId, boolean isActive);

    /**
     * Cập nhật mức lương theo giờ
     * 
     * @param shiftId    ID ca làm việc
     * @param hourlyRate Mức lương theo giờ mới
     * @return true nếu cập nhật thành công
     */
    boolean updateHourlyRate(Integer shiftId, double hourlyRate);

    /**
     * Cập nhật thời gian ca làm việc
     * 
     * @param shiftId   ID ca làm việc
     * @param startTime Thời gian bắt đầu mới
     * @param endTime   Thời gian kết thúc mới
     * @return true nếu cập nhật thành công
     */
    boolean updateShiftTime(Integer shiftId, LocalTime startTime, LocalTime endTime);

    /**
     * Cập nhật thời gian nghỉ
     * 
     * @param shiftId       ID ca làm việc
     * @param breakDuration Thời gian nghỉ mới (phút)
     * @return true nếu cập nhật thành công
     */
    boolean updateBreakDuration(Integer shiftId, int breakDuration);

    /**
     * Kiểm tra tên ca làm việc có trùng không
     * 
     * @param name      Tên ca làm việc cần kiểm tra
     * @param excludeId ID ca làm việc cần loại trừ (khi cập nhật)
     * @return true nếu đã tồn tại
     */
    boolean isNameExists(String name, Integer excludeId);

    /**
     * Kiểm tra thời gian ca làm việc có trùng không
     * 
     * @param startTime Thời gian bắt đầu
     * @param endTime   Thời gian kết thúc
     * @param excludeId ID ca làm việc cần loại trừ (khi cập nhật)
     * @return true nếu thời gian trùng
     */
    boolean isTimeOverlap(LocalTime startTime, LocalTime endTime, Integer excludeId);

    /**
     * Kiểm tra ca làm việc có nhân viên không
     * 
     * @param shiftId ID ca làm việc
     * @return true nếu có nhân viên
     */
    boolean hasEmployees(Integer shiftId);

    /**
     * Lấy số lượng nhân viên trong ca làm việc
     * 
     * @param shiftId ID ca làm việc
     * @return Số lượng nhân viên
     */
    int getEmployeeCount(Integer shiftId);

    /**
     * Lấy số lượng ca làm việc
     * 
     * @return Tổng số ca làm việc
     */
    long getShiftCount();

    /**
     * Lấy số lượng ca làm việc đang hoạt động
     * 
     * @return Số lượng ca làm việc đang hoạt động
     */
    int getActiveShiftCount();

    /**
     * Lấy số lượng ca làm việc đã ngừng hoạt động
     * 
     * @return Số lượng ca làm việc đã ngừng hoạt động
     */
    int getInactiveShiftCount();

    /**
     * Kiểm tra ca làm việc có thể xóa không (không có nhân viên)
     * 
     * @param shiftId ID ca làm việc
     * @return true nếu có thể xóa
     */
    boolean canDeleteShift(Integer shiftId);

    /**
     * Lấy danh sách ca làm việc có thể xóa
     * 
     * @return Danh sách ca làm việc không có nhân viên
     */
    List<Shift> getDeletableShifts();

    /**
     * Tính số giờ làm việc của ca
     * 
     * @param shiftId ID ca làm việc
     * @return Số giờ làm việc (không bao gồm nghỉ)
     */
    double calculateWorkHours(Integer shiftId);

    /**
     * Lấy ca làm việc có thời gian làm việc dài nhất
     * 
     * @return Ca làm việc có thời gian dài nhất
     */
    Shift getLongestShift();

    /**
     * Lấy ca làm việc có thời gian làm việc ngắn nhất
     * 
     * @return Ca làm việc có thời gian ngắn nhất
     */
    Shift getShortestShift();

    /**
     * Lấy ca làm việc có mức lương cao nhất
     * 
     * @return Ca làm việc có mức lương cao nhất
     */
    Shift getHighestPaidShift();

    /**
     * Lấy ca làm việc có mức lương thấp nhất
     * 
     * @return Ca làm việc có mức lương thấp nhất
     */
    Shift getLowestPaidShift();

    /**
     * Hiển thị thông tin ca làm việc
     * 
     * @param shift Ca làm việc cần hiển thị
     */
    void displayShiftInfo(Shift shift);

    /**
     * Hiển thị danh sách ca làm việc
     * 
     * @param shifts Danh sách ca làm việc
     */
    void displayShiftList(List<Shift> shifts);

    /**
     * Hiển thị thống kê ca làm việc
     */
    void displayShiftStatistics();

    /**
     * Tìm kiếm ca làm việc theo nhiều tiêu chí
     * 
     * @param name          Tên ca làm việc
     * @param isActive      Trạng thái hoạt động (null = tất cả)
     * @param minHourlyRate Mức lương theo giờ tối thiểu
     * @param maxHourlyRate Mức lương theo giờ tối đa
     * @return Danh sách ca làm việc thỏa mãn
     */
    List<Shift> searchShifts(String name, Boolean isActive, Double minHourlyRate, Double maxHourlyRate);

    /**
     * Sắp xếp ca làm việc theo thời gian bắt đầu
     * 
     * @param shifts Danh sách ca làm việc
     * @return Danh sách ca làm việc đã sắp xếp
     */
    List<Shift> sortShiftsByStartTime(List<Shift> shifts);

    /**
     * Sắp xếp ca làm việc theo mức lương
     * 
     * @param shifts Danh sách ca làm việc
     * @return Danh sách ca làm việc đã sắp xếp
     */
    List<Shift> sortShiftsByHourlyRate(List<Shift> shifts);
}

