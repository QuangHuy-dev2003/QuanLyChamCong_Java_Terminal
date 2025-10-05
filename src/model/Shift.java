package model;

import java.math.BigDecimal;
import java.time.LocalTime;

/**
 * Model class cho Shift entity
 * Ke thua tu BaseEntity va chua thong tin ve ca lam viec
 */
public class Shift extends BaseEntity {

    // Cac thuoc tinh cua Shift
    private String name;
    private LocalTime startTime;
    private LocalTime endTime;
    private Integer breakDuration; // Thoi gian nghi (phut)
    private BigDecimal hourlyRate;
    private Boolean isActive;

    /**
     * Constructor mac dinh
     */
    public Shift() {
        super();
        this.isActive = true;
        this.breakDuration = 60; // Mac dinh nghi 60 phut
        this.hourlyRate = BigDecimal.ZERO;
    }

    /**
     * Constructor voi ten ca va thoi gian
     */
    public Shift(String name, LocalTime startTime, LocalTime endTime, BigDecimal hourlyRate) {
        this();
        this.name = name;
        this.startTime = startTime;
        this.endTime = endTime;
        this.hourlyRate = hourlyRate;
    }

    /**
     * Constructor day du
     */
    public Shift(String name, LocalTime startTime, LocalTime endTime,
            Integer breakDuration, BigDecimal hourlyRate, Boolean isActive) {
        this();
        this.name = name;
        this.startTime = startTime;
        this.endTime = endTime;
        this.breakDuration = breakDuration;
        this.hourlyRate = hourlyRate;
        this.isActive = isActive;
    }

    // Getter va Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public Integer getBreakDuration() {
        return breakDuration;
    }

    public void setBreakDuration(Integer breakDuration) {
        this.breakDuration = breakDuration;
    }

    public BigDecimal getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(BigDecimal hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    /**
     * Kiem tra ca co dang hoat dong khong
     * 
     * @return true neu ca dang hoat dong, false neu khong
     */
    public boolean isActive() {
        return isActive != null && isActive;
    }

    /**
     * Tinh so gio lam viec trong ca (tru thoi gian nghi)
     * 
     * @return So gio lam viec
     */
    public double getWorkHours() {
        if (startTime == null || endTime == null) {
            return 0.0;
        }

        // Tinh tong thoi gian lam viec
        int totalMinutes = endTime.toSecondOfDay() / 60 - startTime.toSecondOfDay() / 60;

        // Tru thoi gian nghi
        int workMinutes = totalMinutes - (breakDuration != null ? breakDuration : 0);

        return workMinutes / 60.0;
    }

    /**
     * Kiem tra ca lam viec co hop le khong
     * 
     * @return true neu hop le, false neu khong
     */
    public boolean isValidTimeRange() {
        if (startTime == null || endTime == null) {
            return false;
        }

        // Neu ca ket thuc truoc khi bat dau (ca dem qua ngay)
        if (endTime.isBefore(startTime)) {
            return true; // Ca dem hop le
        }

        // Kiem tra thoi gian nghi khong vuot qua thoi gian lam viec
        int totalMinutes = endTime.toSecondOfDay() / 60 - startTime.toSecondOfDay() / 60;
        return breakDuration == null || breakDuration < totalMinutes;
    }

    /**
     * Lay thoi gian lam viec dang chuoi
     * 
     * @return Chuoi thoi gian lam viec
     */
    public String getTimeRangeString() {
        if (startTime == null || endTime == null) {
            return "Chua cau hinh";
        }
        return startTime.toString() + " - " + endTime.toString();
    }

    /**
     * Implement method abstract tu BaseEntity
     * Validate du lieu ca lam viec
     * 
     * @return true neu du lieu hop le, false neu khong
     */
    @Override
    public boolean isValid() {
        // Kiem tra ten ca
        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        // Ten ca phai it nhat 2 ky tu
        if (name.trim().length() < 2) {
            return false;
        }

        // Kiem tra thoi gian bat dau va ket thuc
        if (startTime == null || endTime == null) {
            return false;
        }

        // Kiem tra thoi gian nghi
        if (breakDuration != null && breakDuration < 0) {
            return false;
        }

        // Kiem tra muc luong theo gio
        if (hourlyRate == null || hourlyRate.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        // Kiem tra thoi gian lam viec hop le
        if (!isValidTimeRange()) {
            return false;
        }

        return true;
    }

    @Override
    public String toString() {
        return "Shift{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", breakDuration=" + breakDuration +
                ", hourlyRate=" + hourlyRate +
                ", isActive=" + isActive +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
