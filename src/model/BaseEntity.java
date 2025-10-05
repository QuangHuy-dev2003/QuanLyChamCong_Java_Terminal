package model;

import java.time.LocalDateTime;

/**
 * Lop cha cho tat ca cac Entity trong he thong quan ly cham cong
 * Chua cac thuoc tinh chung va phuong thuc co ban
 */
public abstract class BaseEntity {
    // Thuoc tinh chung cho tat ca cac entity
    protected Integer id;
    protected LocalDateTime createdAt;
    protected LocalDateTime updatedAt;

    /**
     * Constructor mac dinh
     */
    public BaseEntity() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Constructor voi ID
     */
    public BaseEntity(Integer id) {
        this();
        this.id = id;
    }

    // Getter va Setter
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    /**
     * Cap nhat thoi gian updated_at
     * Goi method nay truoc khi luu vao database
     */
    public void updateTimestamp() {
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Kiem tra entity co hop le khong
     * Moi lop con se implement theo yeu cau rieng
     * 
     * @return true neu du lieu hop le, false neu khong
     */
    public abstract boolean isValid();

    /**
     * Kiem tra entity co ID chua
     * 
     * @return true neu co ID, false neu chua co
     */
    public boolean hasId() {
        return id != null && id > 0;
    }

    /**
     * Kiem tra entity co phai moi tao khong
     * 
     * @return true neu chua co ID (entity moi), false neu da co ID
     */
    public boolean isNew() {
        return !hasId();
    }

    /**
     * Lay ten lop entity (de debug va log)
     * 
     * @return Ten lop entity
     */
    public String getEntityName() {
        return this.getClass().getSimpleName();
    }

    @Override
    public String toString() {
        return getEntityName() + "{" +
                "id=" + id +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
