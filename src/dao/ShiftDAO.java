package dao;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.List;
import model.Shift;

/**
 * DAO interface cho Shift
 * Dinh nghia cac phuong thuc truy van du lieu cho ca lam viec
 */
public interface ShiftDAO {

    /**
     * Tim ca lam viec theo ten
     * 
     * @param name Ten ca can tim
     * @return Ca lam viec neu tim thay, null neu khong
     */
    Shift findByName(String name);

    /**
     * Tim tat ca ca lam viec dang hoat dong
     * 
     * @return Danh sach ca lam viec dang hoat dong
     */
    List<Shift> findActiveShifts();

    /**
     * Tim tat ca ca lam viec da ngung hoat dong
     * 
     * @return Danh sach ca lam viec da ngung hoat dong
     */
    List<Shift> findInactiveShifts();

    /**
     * Tim ca lam viec theo thoi gian bat dau
     * 
     * @param startTime Thoi gian bat dau
     * @return Danh sach ca lam viec co thoi gian bat dau tuong ung
     */
    List<Shift> findByStartTime(LocalTime startTime);

    /**
     * Tim ca lam viec theo muc luong theo gio
     * 
     * @param minRate Muc luong toi thieu
     * @param maxRate Muc luong toi da
     * @return Danh sach ca lam viec trong khoang luong
     */
    List<Shift> findByHourlyRateRange(BigDecimal minRate, BigDecimal maxRate);

    /**
     * Tim ca lam viec co thoi gian lam viec lon hon mot so gio nhat dinh
     * 
     * @param minHours So gio toi thieu
     * @return Danh sach ca lam viec co thoi gian lam viec >= minHours
     */
    List<Shift> findByMinWorkHours(double minHours);

    /**
     * Tim ca lam viec co thoi gian lam viec nho hon mot so gio nhat dinh
     * 
     * @param maxHours So gio toi da
     * @return Danh sach ca lam viec co thoi gian lam viec <= maxHours
     */
    List<Shift> findByMaxWorkHours(double maxHours);

    /**
     * Tim ca lam viec theo khoang thoi gian lam viec
     * 
     * @param minHours So gio toi thieu
     * @param maxHours So gio toi da
     * @return Danh sach ca lam viec trong khoang thoi gian
     */
    List<Shift> findByWorkHoursRange(double minHours, double maxHours);

    /**
     * Tim ca lam viec co thoi gian nghi trong khoang nhat dinh
     * 
     * @param minBreakDuration Thoi gian nghi toi thieu (phut)
     * @param maxBreakDuration Thoi gian nghi toi da (phut)
     * @return Danh sach ca lam viec co thoi gian nghi trong khoang
     */
    List<Shift> findByBreakDurationRange(int minBreakDuration, int maxBreakDuration);

    /**
     * Kiem tra ten ca da ton tai chua
     * 
     * @param name Ten ca can kiem tra
     * @return true neu da ton tai, false neu chua
     */
    boolean isNameExists(String name);

    /**
     * Kiem tra ten ca da ton tai chua (tru mot ID cu the)
     * 
     * @param name      Ten ca can kiem tra
     * @param excludeId ID ca can loai tru
     * @return true neu da ton tai, false neu chua
     */
    boolean isNameExists(String name, Integer excludeId);

    /**
     * Kiem tra co ca nao dang hoat dong khong
     * 
     * @return true neu co ca dang hoat dong, false neu khong
     */
    boolean hasActiveShifts();

    /**
     * Dem so ca lam viec dang hoat dong
     * 
     * @return So luong ca lam viec dang hoat dong
     */
    long countActiveShifts();

    /**
     * Cap nhat trang thai hoat dong cua ca
     * 
     * @param shiftId  ID ca lam viec
     * @param isActive Trang thai hoat dong
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateActiveStatus(Integer shiftId, boolean isActive);

    /**
     * Cap nhat muc luong theo gio cua ca
     * 
     * @param shiftId    ID ca lam viec
     * @param hourlyRate Muc luong moi
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateHourlyRate(Integer shiftId, BigDecimal hourlyRate);

    /**
     * Cap nhat thoi gian nghi cua ca
     * 
     * @param shiftId       ID ca lam viec
     * @param breakDuration Thoi gian nghi moi (phut)
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateBreakDuration(Integer shiftId, int breakDuration);

    /**
     * Tim kiem ca lam viec theo nhieu tieu chi
     * 
     * @param name     Ten ca (co the null)
     * @param isActive Trang thai hoat dong (co the null)
     * @param minRate  Muc luong toi thieu (co the null)
     * @param maxRate  Muc luong toi da (co the null)
     * @return Danh sach ca lam viec thoa man dieu kien
     */
    List<Shift> searchShifts(String name, Boolean isActive, BigDecimal minRate, BigDecimal maxRate);

    /**
     * Lay thong ke ca lam viec
     * 
     * @return Chuoi thong ke (so ca hoat dong, so ca ngung, muc luong trung
     *         binh...)
     */
    String getShiftStatistics();

    /**
     * Tim ca lam viec theo trang thai
     * 
     * @param isActive Trang thai hoat dong
     * @return Danh sach ca lam viec theo trang thai
     */
    List<Shift> findByStatus(boolean isActive);

    /**
     * Tim ca lam viec theo khoang thoi gian
     * 
     * @param startTime Thoi gian bat dau
     * @param endTime   Thoi gian ket thuc
     * @return Danh sach ca lam viec trong khoang thoi gian
     */
    List<Shift> findByTimeRange(LocalTime startTime, LocalTime endTime);

    /**
     * Cap nhat trang thai ca lam viec
     * 
     * @param shiftId  ID ca lam viec
     * @param isActive Trang thai hoat dong
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateStatus(Integer shiftId, boolean isActive);

    /**
     * Dem so luong nhan vien trong ca lam viec
     * 
     * @param shiftId ID ca lam viec
     * @return So luong nhan vien
     */
    int countEmployees(Integer shiftId);
}
