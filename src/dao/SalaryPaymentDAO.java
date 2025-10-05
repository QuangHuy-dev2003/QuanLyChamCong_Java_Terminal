package dao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import model.SalaryPayment;

/**
 * DAO interface cho SalaryPayment
 * Dinh nghia cac phuong thuc truy van du lieu cho thanh toan luong
 */
public interface SalaryPaymentDAO {

    /**
     * Tim thanh toan theo ID luong
     * 
     * @param salaryId ID luong
     * @return Thanh toan neu tim thay, null neu khong
     */
    SalaryPayment findBySalaryId(Integer salaryId);

    /**
     * Tim tat ca thanh toan cua mot nhan vien
     * 
     * @param employeeId ID nhan vien
     * @return Danh sach thanh toan cua nhan vien
     */
    List<SalaryPayment> findByEmployee(Integer employeeId);

    /**
     * Tim thanh toan theo ngay thanh toan
     * 
     * @param paymentDate Ngay thanh toan
     * @return Danh sach thanh toan trong ngay
     */
    List<SalaryPayment> findByPaymentDate(LocalDate paymentDate);

    /**
     * Tim thanh toan trong khoang thoi gian
     * 
     * @param startDate Ngay bat dau
     * @param endDate   Ngay ket thuc
     * @return Danh sach thanh toan trong khoang thoi gian
     */
    List<SalaryPayment> findByPaymentDateRange(LocalDate startDate, LocalDate endDate);

    /**
     * Tim thanh toan theo phuong thuc thanh toan
     * 
     * @param paymentMethod Phuong thuc thanh toan
     * @return Danh sach thanh toan theo phuong thuc
     */
    List<SalaryPayment> findByPaymentMethod(SalaryPayment.PaymentMethod paymentMethod);

    /**
     * Tim thanh toan theo phuong thuc trong khoang thoi gian
     * 
     * @param paymentMethod Phuong thuc thanh toan
     * @param startDate     Ngay bat dau
     * @param endDate       Ngay ket thuc
     * @return Danh sach thanh toan theo phuong thuc trong khoang thoi gian
     */
    List<SalaryPayment> findByPaymentMethodAndDateRange(SalaryPayment.PaymentMethod paymentMethod,
            LocalDate startDate, LocalDate endDate);

    /**
     * Tim thanh toan bang tien mat
     * 
     * @return Danh sach thanh toan bang tien mat
     */
    List<SalaryPayment> findCashPayments();

    /**
     * Tim thanh toan bang chuyen khoan
     * 
     * @return Danh sach thanh toan bang chuyen khoan
     */
    List<SalaryPayment> findBankTransferPayments();

    /**
     * Tim thanh toan bang sec
     * 
     * @return Danh sach thanh toan bang sec
     */
    List<SalaryPayment> findCheckPayments();

    /**
     * Tim thanh toan theo ma giao dich
     * 
     * @param transactionReference Ma giao dich
     * @return Thanh toan neu tim thay, null neu khong
     */
    SalaryPayment findByTransactionReference(String transactionReference);

    /**
     * Tim thanh toan theo nguoi tao
     * 
     * @param createdBy ID nguoi tao
     * @return Danh sach thanh toan cua nguoi tao
     */
    List<SalaryPayment> findByCreatedBy(Integer createdBy);

    /**
     * Tim thanh toan theo so tien
     * 
     * @param minAmount So tien toi thieu
     * @param maxAmount So tien toi da
     * @return Danh sach thanh toan trong khoang so tien
     */
    List<SalaryPayment> findByAmountRange(BigDecimal minAmount, BigDecimal maxAmount);

    /**
     * Tim thanh toan theo thang/nam
     * 
     * @param year  Nam thanh toan
     * @param month Thang thanh toan (1-12)
     * @return Danh sach thanh toan trong thang/nam
     */
    List<SalaryPayment> findByYearAndMonth(int year, int month);

    /**
     * Tim thanh toan theo nam
     * 
     * @param year Nam thanh toan
     * @return Danh sach thanh toan trong nam
     */
    List<SalaryPayment> findByYear(int year);

    /**
     * Tim thanh toan theo quy
     * 
     * @param year    Nam thanh toan
     * @param quarter Quy (1-4)
     * @return Danh sach thanh toan trong quy
     */
    List<SalaryPayment> findByQuarter(int year, int quarter);

    /**
     * Dem so thanh toan theo phuong thuc
     * 
     * @param paymentMethod Phuong thuc thanh toan
     * @return So luong thanh toan theo phuong thuc
     */
    long countByPaymentMethod(SalaryPayment.PaymentMethod paymentMethod);

    /**
     * Dem so thanh toan trong thang/nam
     * 
     * @param year  Nam thanh toan
     * @param month Thang thanh toan
     * @return So luong thanh toan trong thang/nam
     */
    long countByYearAndMonth(int year, int month);

    /**
     * Dem so thanh toan trong nam
     * 
     * @param year Nam thanh toan
     * @return So luong thanh toan trong nam
     */
    long countByYear(int year);

    /**
     * Tinh tong tien thanh toan theo thang/nam
     * 
     * @param year  Nam thanh toan
     * @param month Thang thanh toan
     * @return Tong tien thanh toan trong thang/nam
     */
    BigDecimal calculateTotalAmountByYearAndMonth(int year, int month);

    /**
     * Tinh tong tien thanh toan theo nam
     * 
     * @param year Nam thanh toan
     * @return Tong tien thanh toan trong nam
     */
    BigDecimal calculateTotalAmountByYear(int year);

    /**
     * Tinh tong tien thanh toan theo phuong thuc trong khoang thoi gian
     * 
     * @param paymentMethod Phuong thuc thanh toan
     * @param startDate     Ngay bat dau
     * @param endDate       Ngay ket thuc
     * @return Tong tien thanh toan theo phuong thuc
     */
    BigDecimal calculateTotalAmountByMethodAndDateRange(SalaryPayment.PaymentMethod paymentMethod,
            LocalDate startDate, LocalDate endDate);

    /**
     * Tinh tong tien thanh toan trong khoang thoi gian
     * 
     * @param startDate Ngay bat dau
     * @param endDate   Ngay ket thuc
     * @return Tong tien thanh toan trong khoang thoi gian
     */
    BigDecimal calculateTotalAmountByDateRange(LocalDate startDate, LocalDate endDate);

    /**
     * Tinh so tien thanh toan trung binh theo thang/nam
     * 
     * @param year  Nam thanh toan
     * @param month Thang thanh toan
     * @return So tien thanh toan trung binh
     */
    BigDecimal calculateAverageAmountByYearAndMonth(int year, int month);

    /**
     * Tinh so tien thanh toan trung binh theo nam
     * 
     * @param year Nam thanh toan
     * @return So tien thanh toan trung binh
     */
    BigDecimal calculateAverageAmountByYear(int year);

    /**
     * Kiem tra luong da duoc thanh toan chua
     * 
     * @param salaryId ID luong
     * @return true neu da thanh toan, false neu chua
     */
    boolean isSalaryPaid(Integer salaryId);

    /**
     * Kiem tra ma giao dich da ton tai chua
     * 
     * @param transactionReference Ma giao dich can kiem tra
     * @return true neu da ton tai, false neu chua
     */
    boolean isTransactionReferenceExists(String transactionReference);

    /**
     * Kiem tra ma giao dich da ton tai chua (tru mot ID cu the)
     * 
     * @param transactionReference Ma giao dich can kiem tra
     * @param excludeId            ID thanh toan can loai tru
     * @return true neu da ton tai, false neu chua
     */
    boolean isTransactionReferenceExists(String transactionReference, Integer excludeId);

    /**
     * Cap nhat ma giao dich
     * 
     * @param paymentId            ID thanh toan
     * @param transactionReference Ma giao dich moi
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateTransactionReference(Integer paymentId, String transactionReference);

    /**
     * Cap nhat ghi chu thanh toan
     * 
     * @param paymentId ID thanh toan
     * @param notes     Ghi chu moi
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateNotes(Integer paymentId, String notes);

    /**
     * Cap nhat so tien thanh toan
     * 
     * @param paymentId ID thanh toan
     * @param amount    So tien moi
     * @return true neu cap nhat thanh cong, false neu that bai
     */
    boolean updateAmount(Integer paymentId, BigDecimal amount);

    /**
     * Tim kiem thanh toan theo nhieu tieu chi
     * 
     * @param employeeId    ID nhan vien (co the null)
     * @param paymentMethod Phuong thuc thanh toan (co the null)
     * @param startDate     Ngay bat dau (co the null)
     * @param endDate       Ngay ket thuc (co the null)
     * @param minAmount     So tien toi thieu (co the null)
     * @param maxAmount     So tien toi da (co the null)
     * @return Danh sach thanh toan thoa man dieu kien
     */
    List<SalaryPayment> searchPayments(Integer employeeId, SalaryPayment.PaymentMethod paymentMethod,
            LocalDate startDate, LocalDate endDate,
            BigDecimal minAmount, BigDecimal maxAmount);

    /**
     * Lay bao cao thanh toan theo thang
     * 
     * @param year  Nam thanh toan
     * @param month Thang thanh toan
     * @return Chuoi bao cao thanh toan theo thang
     */
    String getMonthlyPaymentReport(int year, int month);

    /**
     * Lay bao cao thanh toan theo nam
     * 
     * @param year Nam thanh toan
     * @return Chuoi bao cao thanh toan theo nam
     */
    String getYearlyPaymentReport(int year);

    /**
     * Lay bao cao thanh toan theo phuong thuc
     * 
     * @param paymentMethod Phuong thuc thanh toan
     * @param startDate     Ngay bat dau
     * @param endDate       Ngay ket thuc
     * @return Chuoi bao cao thanh toan theo phuong thuc
     */
    String getPaymentMethodReport(SalaryPayment.PaymentMethod paymentMethod, LocalDate startDate, LocalDate endDate);

    /**
     * Lay thong ke thanh toan
     * 
     * @param startDate Ngay bat dau
     * @param endDate   Ngay ket thuc
     * @return Chuoi thong ke thanh toan
     */
    String getPaymentStatistics(LocalDate startDate, LocalDate endDate);
}
