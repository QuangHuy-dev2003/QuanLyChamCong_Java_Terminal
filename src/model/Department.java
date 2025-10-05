package model;

/**
 * Model class cho Department entity
 * Ke thua tu BaseEntity va chua thong tin ve phong ban
 */
public class Department extends BaseEntity {

    // Cac thuoc tinh cua Department
    private String name;
    private String description;
    private Integer managerId;

    /**
     * Constructor mac dinh
     */
    public Department() {
        super();
    }

    /**
     * Constructor voi ten phong ban
     */
    public Department(String name) {
        this();
        this.name = name;
    }

    /**
     * Constructor day du
     */
    public Department(String name, String description, Integer managerId) {
        this();
        this.name = name;
        this.description = description;
        this.managerId = managerId;
    }

    // Getter va Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getManagerId() {
        return managerId;
    }

    public void setManagerId(Integer managerId) {
        this.managerId = managerId;
    }

    /**
     * Kiem tra phong ban co quan ly chua
     * 
     * @return true neu co quan ly, false neu chua co
     */
    public boolean hasManager() {
        return managerId != null && managerId > 0;
    }

    /**
     * Xoa quan ly phong ban
     */
    public void removeManager() {
        this.managerId = null;
    }

    /**
     * Implement method abstract tu BaseEntity
     * Validate du lieu phong ban
     * 
     * @return true neu du lieu hop le, false neu khong
     */
    @Override
    public boolean isValid() {
        // Kiem tra ten phong ban
        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        // Ten phong ban phai it nhat 2 ky tu
        if (name.trim().length() < 2) {
            return false;
        }

        // Kiem tra managerId neu co
        if (managerId != null && managerId <= 0) {
            return false;
        }

        return true;
    }

    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", managerId=" + managerId +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
