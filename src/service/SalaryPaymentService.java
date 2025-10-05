package service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import model.SalaryPayment;

/**
 * Interface Service cho SalaryPayment
 * Định nghĩa các phương thức business logic cho quản lý thanh toán lương
 */
public interface SalaryPaymentService {

    /**
     * Tạo mới bản ghi thanh toán lương với validation và thông báo kết quả
     * 
     * @param payment Bản ghi thanh toán lương cần tạo
     * @return true nếu tạo thành công
     */
    boolean createPayment(SalaryPayment payment);

    /**
     * Cập nhật bản ghi thanh toán lương với validation và thông báo kết quả
     * 
     * @param payment Bản ghi thanh toán lương cần cập nhật
     * @return true nếu cập nhật thành công
     */
    boolean updatePayment(SalaryPayment payment);

    /**
     * Xóa bản ghi thanh toán lương với thông báo kết quả
     * 
     * @param paymentId ID bản ghi thanh toán lương cần xóa
     * @return true nếu xóa thành công
     */
    boolean deletePayment(Integer paymentId);

    /**
     * Lấy bản ghi thanh toán lương theo ID
     * 
     * @param id ID bản ghi thanh toán lương
     * @return Bản ghi thanh toán lương nếu tìm thấy, null nếu không
     */
    SalaryPayment getPaymentById(Integer id);

    /**
     * Lấy tất cả bản ghi thanh toán lương
     * 
     * @return Danh sách tất cả bản ghi thanh toán lương
     */
    List<SalaryPayment> getAllPayments();

    /**
     * Lấy bản ghi thanh toán lương theo ID lương
     * 
     * @param salaryId ID bản ghi lương
     * @return Bản ghi thanh toán lương nếu tìm thấy, null nếu không
     */
    SalaryPayment getPaymentBySalaryId(Integer salaryId);

    /**
     * Lấy bản ghi thanh toán lương theo ngày thanh toán
     * 
     * @param paymentDate Ngày thanh toán
     * @return Danh sách bản ghi thanh toán lương trong ngày
     */
    List<SalaryPayment> getPaymentsByDate(LocalDate paymentDate);

    /**
     * Lấy bản ghi thanh toán lương theo khoảng ngày
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Danh sách bản ghi thanh toán lương trong khoảng
     */
    List<SalaryPayment> getPaymentsByDateRange(LocalDate startDate, LocalDate endDate);

    /**
     * Lấy bản ghi thanh toán lương theo phương thức thanh toán
     * 
     * @param paymentMethod Phương thức thanh toán
     * @return Danh sách bản ghi thanh toán lương theo phương thức
     */
    List<SalaryPayment> getPaymentsByMethod(SalaryPayment.PaymentMethod paymentMethod);

    /**
     * Lấy bản ghi thanh toán lương theo người tạo
     * 
     * @param createdBy ID người tạo
     * @return Danh sách bản ghi thanh toán lương theo người tạo
     */
    List<SalaryPayment> getPaymentsByCreatedBy(Integer createdBy);

    /**
     * Lấy bản ghi thanh toán lương theo khoảng số tiền
     * 
     * @param minAmount Số tiền tối thiểu
     * @param maxAmount Số tiền tối đa
     * @return Danh sách bản ghi thanh toán lương trong khoảng
     */
    List<SalaryPayment> getPaymentsByAmountRange(BigDecimal minAmount, BigDecimal maxAmount);

    /**
     * Lấy bản ghi thanh toán lương có mã tham chiếu
     * 
     * @return Danh sách bản ghi thanh toán lương có mã tham chiếu
     */
    List<SalaryPayment> getPaymentsWithReference();

    /**
     * Lấy bản ghi thanh toán lương không có mã tham chiếu
     * 
     * @return Danh sách bản ghi thanh toán lương không có mã tham chiếu
     */
    List<SalaryPayment> getPaymentsWithoutReference();

    /**
     * Lấy bản ghi thanh toán lương theo tháng
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Danh sách bản ghi thanh toán lương trong tháng
     */
    List<SalaryPayment> getPaymentsByMonth(int month, int year);

    /**
     * Lấy bản ghi thanh toán lương theo năm
     * 
     * @param year Năm
     * @return Danh sách bản ghi thanh toán lương trong năm
     */
    List<SalaryPayment> getPaymentsByYear(int year);

    /**
     * Cập nhật phương thức thanh toán
     * 
     * @param paymentId     ID bản ghi thanh toán lương
     * @param paymentMethod Phương thức thanh toán mới
     * @return true nếu cập nhật thành công
     */
    boolean updatePaymentMethod(Integer paymentId, SalaryPayment.PaymentMethod paymentMethod);

    /**
     * Cập nhật số tiền thanh toán
     * 
     * @param paymentId ID bản ghi thanh toán lương
     * @param amount    Số tiền mới
     * @return true nếu cập nhật thành công
     */
    boolean updatePaymentAmount(Integer paymentId, BigDecimal amount);

    /**
     * Cập nhật mã tham chiếu giao dịch
     * 
     * @param paymentId            ID bản ghi thanh toán lương
     * @param transactionReference Mã tham chiếu mới
     * @return true nếu cập nhật thành công
     */
    boolean updateTransactionReference(Integer paymentId, String transactionReference);

    /**
     * Cập nhật ghi chú
     * 
     * @param paymentId ID bản ghi thanh toán lương
     * @param notes     Ghi chú mới
     * @return true nếu cập nhật thành công
     */
    boolean updateNotes(Integer paymentId, String notes);

    /**
     * Cập nhật người tạo
     * 
     * @param paymentId ID bản ghi thanh toán lương
     * @param createdBy ID người tạo mới
     * @return true nếu cập nhật thành công
     */
    boolean updateCreatedBy(Integer paymentId, Integer createdBy);

    /**
     * Kiểm tra lương đã được thanh toán chưa
     * 
     * @param salaryId ID bản ghi lương
     * @return true nếu đã được thanh toán
     */
    boolean isSalaryPaid(Integer salaryId);

    /**
     * Kiểm tra mã tham chiếu có trùng không
     * 
     * @param transactionReference Mã tham chiếu
     * @param excludeId            ID bản ghi cần loại trừ
     * @return true nếu đã tồn tại
     */
    boolean isTransactionReferenceExists(String transactionReference, Integer excludeId);

    /**
     * Tính tổng số tiền thanh toán trong ngày
     * 
     * @param paymentDate Ngày thanh toán
     * @return Tổng số tiền thanh toán
     */
    BigDecimal calculateTotalPaymentAmount(LocalDate paymentDate);

    /**
     * Tính tổng số tiền thanh toán trong khoảng ngày
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Tổng số tiền thanh toán
     */
    BigDecimal calculateTotalPaymentAmount(LocalDate startDate, LocalDate endDate);

    /**
     * Tính tổng số tiền thanh toán theo phương thức
     * 
     * @param paymentMethod Phương thức thanh toán
     * @param startDate     Ngày bắt đầu
     * @param endDate       Ngày kết thúc
     * @return Tổng số tiền thanh toán
     */
    BigDecimal calculateTotalPaymentAmountByMethod(SalaryPayment.PaymentMethod paymentMethod,
            LocalDate startDate, LocalDate endDate);

    /**
     * Tính tổng số tiền thanh toán trong tháng
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Tổng số tiền thanh toán
     */
    BigDecimal calculateTotalPaymentAmount(int month, int year);

    /**
     * Tính tổng số tiền thanh toán trong năm
     * 
     * @param year Năm
     * @return Tổng số tiền thanh toán
     */
    BigDecimal calculateTotalPaymentAmountByYear(int year);

    /**
     * Tính số tiền thanh toán trung bình
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Số tiền thanh toán trung bình
     */
    BigDecimal calculateAveragePaymentAmount(LocalDate startDate, LocalDate endDate);

    /**
     * Tính số tiền thanh toán cao nhất
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Số tiền thanh toán cao nhất
     */
    BigDecimal calculateHighestPaymentAmount(LocalDate startDate, LocalDate endDate);

    /**
     * Tính số tiền thanh toán thấp nhất
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Số tiền thanh toán thấp nhất
     */
    BigDecimal calculateLowestPaymentAmount(LocalDate startDate, LocalDate endDate);

    /**
     * Lấy số lượng bản ghi thanh toán lương
     * 
     * @return Tổng số bản ghi thanh toán lương
     */
    long getPaymentCount();

    /**
     * Lấy số lượng bản ghi thanh toán lương theo ngày
     * 
     * @param paymentDate Ngày thanh toán
     * @return Số lượng bản ghi thanh toán lương
     */
    int getPaymentCountByDate(LocalDate paymentDate);

    /**
     * Lấy số lượng bản ghi thanh toán lương theo khoảng ngày
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Số lượng bản ghi thanh toán lương
     */
    int getPaymentCountByDateRange(LocalDate startDate, LocalDate endDate);

    /**
     * Lấy số lượng bản ghi thanh toán lương theo phương thức
     * 
     * @param paymentMethod Phương thức thanh toán
     * @return Số lượng bản ghi thanh toán lương
     */
    int getPaymentCountByMethod(SalaryPayment.PaymentMethod paymentMethod);

    /**
     * Lấy số lượng bản ghi thanh toán lương theo tháng
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Số lượng bản ghi thanh toán lương
     */
    int getPaymentCountByMonth(int month, int year);

    /**
     * Lấy số lượng bản ghi thanh toán lương theo năm
     * 
     * @param year Năm
     * @return Số lượng bản ghi thanh toán lương
     */
    int getPaymentCountByYear(int year);

    /**
     * Lấy báo cáo thanh toán lương
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Thông tin báo cáo thanh toán lương
     */
    String getPaymentReport(LocalDate startDate, LocalDate endDate);

    /**
     * Lấy báo cáo thanh toán lương theo tháng
     * 
     * @param month Tháng
     * @param year  Năm
     * @return Thông tin báo cáo thanh toán lương
     */
    String getMonthlyPaymentReport(int month, int year);

    /**
     * Lấy báo cáo thanh toán lương theo năm
     * 
     * @param year Năm
     * @return Thông tin báo cáo thanh toán lương
     */
    String getYearlyPaymentReport(int year);

    /**
     * Lấy báo cáo thanh toán lương theo phương thức
     * 
     * @param paymentMethod Phương thức thanh toán
     * @param startDate     Ngày bắt đầu
     * @param endDate       Ngày kết thúc
     * @return Thông tin báo cáo thanh toán lương
     */
    String getPaymentMethodReport(SalaryPayment.PaymentMethod paymentMethod,
            LocalDate startDate, LocalDate endDate);

    /**
     * Lấy báo cáo thống kê thanh toán lương
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Thông tin thống kê thanh toán lương
     */
    String getPaymentStatistics(LocalDate startDate, LocalDate endDate);

    /**
     * Hiển thị thông tin bản ghi thanh toán lương
     * 
     * @param payment Bản ghi thanh toán lương cần hiển thị
     */
    void displayPaymentInfo(SalaryPayment payment);

    /**
     * Hiển thị danh sách bản ghi thanh toán lương
     * 
     * @param payments Danh sách bản ghi thanh toán lương
     */
    void displayPaymentList(List<SalaryPayment> payments);

    /**
     * Hiển thị thống kê thanh toán lương
     */
    void displayPaymentStatistics();

    /**
     * Tìm kiếm bản ghi thanh toán lương theo nhiều tiêu chí
     * 
     * @param salaryId      ID bản ghi lương (null = tất cả)
     * @param startDate     Ngày bắt đầu
     * @param endDate       Ngày kết thúc
     * @param paymentMethod Phương thức thanh toán (null = tất cả)
     * @param minAmount     Số tiền tối thiểu (null = không giới hạn)
     * @param maxAmount     Số tiền tối đa (null = không giới hạn)
     * @return Danh sách bản ghi thanh toán lương thỏa mãn
     */
    List<SalaryPayment> searchPayments(Integer salaryId, LocalDate startDate, LocalDate endDate,
            SalaryPayment.PaymentMethod paymentMethod,
            BigDecimal minAmount, BigDecimal maxAmount);

    /**
     * Sắp xếp bản ghi thanh toán lương theo ngày
     * 
     * @param payments Danh sách bản ghi thanh toán lương
     * @return Danh sách bản ghi thanh toán lương đã sắp xếp
     */
    List<SalaryPayment> sortPaymentsByDate(List<SalaryPayment> payments);

    /**
     * Sắp xếp bản ghi thanh toán lương theo số tiền
     * 
     * @param payments Danh sách bản ghi thanh toán lương
     * @return Danh sách bản ghi thanh toán lương đã sắp xếp
     */
    List<SalaryPayment> sortPaymentsByAmount(List<SalaryPayment> payments);

    /**
     * Lấy nhân viên có số tiền thanh toán cao nhất
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Nhân viên có số tiền thanh toán cao nhất
     */
    String getEmployeeWithHighestPayment(LocalDate startDate, LocalDate endDate);

    /**
     * Lấy nhân viên có số tiền thanh toán thấp nhất
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Nhân viên có số tiền thanh toán thấp nhất
     */
    String getEmployeeWithLowestPayment(LocalDate startDate, LocalDate endDate);

    /**
     * Lấy phương thức thanh toán được sử dụng nhiều nhất
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @return Phương thức thanh toán được sử dụng nhiều nhất
     */
    String getMostUsedPaymentMethod(LocalDate startDate, LocalDate endDate);

    /**
     * Xuất báo cáo thanh toán lương ra file
     * 
     * @param startDate Ngày bắt đầu
     * @param endDate   Ngày kết thúc
     * @param filePath  Đường dẫn file
     * @return true nếu xuất thành công
     */
    boolean exportPaymentReport(LocalDate startDate, LocalDate endDate, String filePath);

    /**
     * Xuất báo cáo thanh toán lương theo tháng ra file
     * 
     * @param month    Tháng
     * @param year     Năm
     * @param filePath Đường dẫn file
     * @return true nếu xuất thành công
     */
    boolean exportMonthlyPaymentReport(int month, int year, String filePath);

    /**
     * Xuất báo cáo thanh toán lương theo năm ra file
     * 
     * @param year     Năm
     * @param filePath Đường dẫn file
     * @return true nếu xuất thành công
     */
    boolean exportYearlyPaymentReport(int year, String filePath);
}

