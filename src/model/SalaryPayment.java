package model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Model class cho SalaryPayment entity
 * Ke thua tu BaseEntity va chua thong tin ve thanh toan luong
 */
public class SalaryPayment extends BaseEntity {

    // Enum cho phuong thuc thanh toan
    public enum PaymentMethod {
        CASH, BANK_TRANSFER, CHECK
    }

    // Cac thuoc tinh cua SalaryPayment
    private Integer salaryId;
    private LocalDate paymentDate;
    private PaymentMethod paymentMethod;
    private BigDecimal amount;
    private String transactionReference;
    private String notes;
    private Integer createdBy; // ID nguoi tao thanh toan

    /**
     * Constructor mac dinh
     */
    public SalaryPayment() {
        super();
        this.paymentMethod = PaymentMethod.CASH;
        this.amount = BigDecimal.ZERO;
    }

    /**
     * Constructor voi thong tin co ban
     */
    public SalaryPayment(Integer salaryId, LocalDate paymentDate, PaymentMethod paymentMethod, BigDecimal amount) {
        this();
        this.salaryId = salaryId;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.amount = amount;
    }

    /**
     * Constructor day du
     */
    public SalaryPayment(Integer salaryId, LocalDate paymentDate, PaymentMethod paymentMethod,
            BigDecimal amount, String transactionReference, String notes, Integer createdBy) {
        this();
        this.salaryId = salaryId;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.amount = amount;
        this.transactionReference = transactionReference;
        this.notes = notes;
        this.createdBy = createdBy;
    }

    // Getter va Setter
    public Integer getSalaryId() {
        return salaryId;
    }

    public void setSalaryId(Integer salaryId) {
        this.salaryId = salaryId;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Integer getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Integer createdBy) {
        this.createdBy = createdBy;
    }

    /**
     * Kiem tra thanh toan bang tien mat khong
     * 
     * @return true neu thanh toan bang tien mat, false neu khong
     */
    public boolean isCashPayment() {
        return paymentMethod == PaymentMethod.CASH;
    }

    /**
     * Kiem tra thanh toan bang chuyen khoan khong
     * 
     * @return true neu thanh toan bang chuyen khoan, false neu khong
     */
    public boolean isBankTransfer() {
        return paymentMethod == PaymentMethod.BANK_TRANSFER;
    }

    /**
     * Kiem tra thanh toan bang sec khong
     * 
     * @return true neu thanh toan bang sec, false neu khong
     */
    public boolean isCheckPayment() {
        return paymentMethod == PaymentMethod.CHECK;
    }

    /**
     * Kiem tra co ma giao dich khong
     * 
     * @return true neu co ma giao dich, false neu khong
     */
    public boolean hasTransactionReference() {
        return transactionReference != null && !transactionReference.trim().isEmpty();
    }

    /**
     * Kiem tra co ghi chu khong
     * 
     * @return true neu co ghi chu, false neu khong
     */
    public boolean hasNotes() {
        return notes != null && !notes.trim().isEmpty();
    }

    /**
     * Kiem tra co nguoi tao khong
     * 
     * @return true neu co nguoi tao, false neu khong
     */
    public boolean hasCreator() {
        return createdBy != null && createdBy > 0;
    }

    /**
     * Lay chuoi phuong thuc thanh toan
     * 
     * @return Chuoi phuong thuc thanh toan
     */
    public String getPaymentMethodString() {
        switch (paymentMethod) {
            case CASH:
                return "Tien mat";
            case BANK_TRANSFER:
                return "Chuyen khoan";
            case CHECK:
                return "Sec";
            default:
                return "Khong xac dinh";
        }
    }

    /**
     * Lay thong tin thanh toan dang chuoi
     * 
     * @return Chuoi thong tin thanh toan
     */
    public String getPaymentInfoString() {
        StringBuilder info = new StringBuilder();
        info.append("Ngay: ").append(paymentDate != null ? paymentDate.toString() : "Chua cau hinh");
        info.append(", Phuong thuc: ").append(getPaymentMethodString());
        info.append(", So tien: ").append(amount != null ? amount.toString() : "0");

        if (hasTransactionReference()) {
            info.append(", Ma GD: ").append(transactionReference);
        }

        return info.toString();
    }

    /**
     * Kiem tra so tien thanh toan co hop le khong
     * 
     * @return true neu hop le, false neu khong
     */
    public boolean isValidAmount() {
        return amount != null && amount.compareTo(BigDecimal.ZERO) > 0;
    }

    /**
     * Kiem tra ngay thanh toan co hop le khong
     * 
     * @return true neu hop le, false neu khong
     */
    public boolean isValidPaymentDate() {
        if (paymentDate == null) {
            return false;
        }

        // Ngay thanh toan khong the o tuong lai
        return !paymentDate.isAfter(LocalDate.now());
    }

    /**
     * Implement method abstract tu BaseEntity
     * Validate du lieu thanh toan luong
     * 
     * @return true neu du lieu hop le, false neu khong
     */
    @Override
    public boolean isValid() {
        // Kiem tra ID luong
        if (salaryId == null || salaryId <= 0) {
            return false;
        }

        // Kiem tra ngay thanh toan
        if (!isValidPaymentDate()) {
            return false;
        }

        // Kiem tra phuong thuc thanh toan
        if (paymentMethod == null) {
            return false;
        }

        // Kiem tra so tien thanh toan
        if (!isValidAmount()) {
            return false;
        }

        // Neu thanh toan bang chuyen khoan hoac sec thi phai co ma giao dich
        if ((isBankTransfer() || isCheckPayment()) && !hasTransactionReference()) {
            return false;
        }

        // Kiem tra nguoi tao
        if (!hasCreator()) {
            return false;
        }

        return true;
    }

    @Override
    public String toString() {
        return "SalaryPayment{" +
                "id=" + id +
                ", salaryId=" + salaryId +
                ", paymentDate=" + paymentDate +
                ", paymentMethod=" + paymentMethod +
                ", amount=" + amount +
                ", transactionReference='" + transactionReference + '\'' +
                ", notes='" + notes + '\'' +
                ", createdBy=" + createdBy +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
