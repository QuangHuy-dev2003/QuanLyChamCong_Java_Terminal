package service.impl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import dao.impl.SalaryPaymentDAOImpl;
import model.SalaryPayment;
import service.SalaryPaymentService;
import utils.ConsoleUI;
import utils.ValidationUtils;

/**
 * Implementation của SalaryPaymentService
 * Cung cấp các phương thức nghiệp vụ cho quản lý thanh toán lương
 */
public class SalaryPaymentServiceImpl implements SalaryPaymentService {

    private final SalaryPaymentDAOImpl salaryPaymentDAO;

    /**
     * Khởi tạo DAO cần thiết
     */
    public SalaryPaymentServiceImpl() {
        this.salaryPaymentDAO = new SalaryPaymentDAOImpl();
    }

    // ==============================
    // CRUD CƠ BẢN
    // ==============================

    /**
     * Tạo mới bản ghi thanh toán lương với validation dữ liệu đầu vào
     */
    @Override
    public boolean createPayment(SalaryPayment payment) {
        try {
            if (payment == null) {
                ConsoleUI.displayError("Thanh toan khong duoc rong!");
                return false;
            }

            if (!payment.isValid()) {
                ConsoleUI.displayError("Du lieu thanh toan khong hop le!");
                return false;
            }

            // Kiểm tra trùng mã giao dịch nếu có
            if (payment.hasTransactionReference()
                    && salaryPaymentDAO.isTransactionReferenceExists(payment.getTransactionReference())) {
                ConsoleUI.displayError("Ma giao dich da ton tai!");
                return false;
            }

            boolean ok = salaryPaymentDAO.create(payment);
            if (ok) {
                ConsoleUI.displaySuccess("Tao thanh toan thanh cong!");
                displayPaymentInfo(payment);
            } else {
                ConsoleUI.displayError("Tao thanh toan that bai!");
            }
            return ok;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tao thanh toan: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cập nhật bản ghi thanh toán lương
     */
    @Override
    public boolean updatePayment(SalaryPayment payment) {
        try {
            if (payment == null || !ValidationUtils.isValidId(payment.getId())) {
                ConsoleUI.displayError("ID thanh toan khong hop le!");
                return false;
            }

            if (!payment.isValid()) {
                ConsoleUI.displayError("Du lieu thanh toan khong hop le!");
                return false;
            }

            // Kiểm tra trùng mã giao dịch (loại trừ chính nó)
            if (payment.hasTransactionReference()
                    && salaryPaymentDAO.isTransactionReferenceExists(payment.getTransactionReference(),
                            payment.getId())) {
                ConsoleUI.displayError("Ma giao dich da ton tai!");
                return false;
            }

            boolean ok = salaryPaymentDAO.update(payment);
            if (ok) {
                ConsoleUI.displaySuccess("Cap nhat thanh toan thanh cong!");
            } else {
                ConsoleUI.displayError("Cap nhat thanh toan that bai!");
            }
            return ok;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat thanh toan: " + e.getMessage());
            return false;
        }
    }

    /**
     * Xóa bản ghi thanh toán lương
     */
    @Override
    public boolean deletePayment(Integer paymentId) {
        try {
            if (!ValidationUtils.isValidId(paymentId)) {
                ConsoleUI.displayError("ID thanh toan khong hop le!");
                return false;
            }
            boolean ok = salaryPaymentDAO.deleteById(paymentId);
            if (ok) {
                ConsoleUI.displaySuccess("Xoa thanh toan thanh cong!");
            } else {
                ConsoleUI.displayError("Xoa thanh toan that bai!");
            }
            return ok;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi xoa thanh toan: " + e.getMessage());
            return false;
        }
    }

    @Override
    public SalaryPayment getPaymentById(Integer id) {
        try {
            if (!ValidationUtils.isValidId(id)) {
                ConsoleUI.displayError("ID thanh toan khong hop le!");
                return null;
            }
            return salaryPaymentDAO.findById(id);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay thanh toan theo ID: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<SalaryPayment> getAllPayments() {
        try {
            return salaryPaymentDAO.findAll();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay danh sach thanh toan: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public SalaryPayment getPaymentBySalaryId(Integer salaryId) {
        try {
            return salaryPaymentDAO.findBySalaryId(salaryId);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay thanh toan theo luong: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<SalaryPayment> getPaymentsByDate(LocalDate paymentDate) {
        try {
            return salaryPaymentDAO.findByPaymentDate(paymentDate);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay thanh toan theo ngay: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public List<SalaryPayment> getPaymentsByDateRange(LocalDate startDate, LocalDate endDate) {
        try {
            return salaryPaymentDAO.findByPaymentDateRange(startDate, endDate);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay thanh toan theo khoang ngay: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public List<SalaryPayment> getPaymentsByMethod(SalaryPayment.PaymentMethod paymentMethod) {
        try {
            return salaryPaymentDAO.findByPaymentMethod(paymentMethod);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay thanh toan theo phuong thuc: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public List<SalaryPayment> getPaymentsByCreatedBy(Integer createdBy) {
        try {
            return salaryPaymentDAO.findByCreatedBy(createdBy);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay thanh toan theo nguoi tao: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public List<SalaryPayment> getPaymentsByAmountRange(BigDecimal minAmount, BigDecimal maxAmount) {
        try {
            return salaryPaymentDAO.findByAmountRange(minAmount, maxAmount);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay thanh toan theo khoang so tien: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public List<SalaryPayment> getPaymentsWithReference() {
        try {
            // Không có method chuyên biệt → dùng searchPayments với điều kiện ref not null
            // trong DAO không hỗ trợ.
            // Ở đây, fallback: lấy tất cả rồi lọc.
            List<SalaryPayment> all = salaryPaymentDAO.findAll();
            List<SalaryPayment> result = new ArrayList<>();
            for (SalaryPayment p : all) {
                if (p.hasTransactionReference())
                    result.add(p);
            }
            return result;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay danh sach co ma giao dich: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public List<SalaryPayment> getPaymentsWithoutReference() {
        try {
            List<SalaryPayment> all = salaryPaymentDAO.findAll();
            List<SalaryPayment> result = new ArrayList<>();
            for (SalaryPayment p : all) {
                if (!p.hasTransactionReference())
                    result.add(p);
            }
            return result;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay danh sach khong co ma giao dich: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public List<SalaryPayment> getPaymentsByMonth(int month, int year) {
        try {
            return salaryPaymentDAO.findByYearAndMonth(year, month);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay thanh toan theo thang/nam: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public List<SalaryPayment> getPaymentsByYear(int year) {
        try {
            return salaryPaymentDAO.findByYear(year);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi lay thanh toan theo nam: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // ==============================
    // CẬP NHẬT TRƯỜNG ĐƠN LẺ
    // ==============================

    @Override
    public boolean updatePaymentMethod(Integer paymentId, SalaryPayment.PaymentMethod paymentMethod) {
        try {
            SalaryPayment p = getPaymentById(paymentId);
            if (p == null)
                return false;
            p.setPaymentMethod(paymentMethod);
            return updatePayment(p);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat phuong thuc: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updatePaymentAmount(Integer paymentId, BigDecimal amount) {
        try {
            if (!ValidationUtils.isValidId(paymentId)) {
                ConsoleUI.displayError("ID thanh toan khong hop le!");
                return false;
            }
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                ConsoleUI.displayError("So tien khong hop le!");
                return false;
            }
            boolean ok = salaryPaymentDAO.updateAmount(paymentId, amount);
            if (ok)
                ConsoleUI.displaySuccess("Cap nhat so tien thanh cong!");
            return ok;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat so tien: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateTransactionReference(Integer paymentId, String transactionReference) {
        try {
            if (!ValidationUtils.isValidId(paymentId)) {
                ConsoleUI.displayError("ID thanh toan khong hop le!");
                return false;
            }
            if (transactionReference == null || transactionReference.trim().isEmpty()) {
                ConsoleUI.displayError("Ma giao dich khong duoc rong!");
                return false;
            }
            if (salaryPaymentDAO.isTransactionReferenceExists(transactionReference, paymentId)) {
                ConsoleUI.displayError("Ma giao dich da ton tai!");
                return false;
            }
            return salaryPaymentDAO.updateTransactionReference(paymentId, transactionReference);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat ma giao dich: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateNotes(Integer paymentId, String notes) {
        try {
            if (!ValidationUtils.isValidId(paymentId)) {
                ConsoleUI.displayError("ID thanh toan khong hop le!");
                return false;
            }
            return salaryPaymentDAO.updateNotes(paymentId, notes);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat ghi chu: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateCreatedBy(Integer paymentId, Integer createdBy) {
        try {
            SalaryPayment p = getPaymentById(paymentId);
            if (p == null)
                return false;
            p.setCreatedBy(createdBy);
            return updatePayment(p);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi cap nhat nguoi tao: " + e.getMessage());
            return false;
        }
    }

    // ==============================
    // KIỂM TRA/THỐNG KÊ
    // ==============================

    @Override
    public boolean isSalaryPaid(Integer salaryId) {
        try {
            return salaryPaymentDAO.isSalaryPaid(salaryId);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi kiem tra da thanh toan: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean isTransactionReferenceExists(String transactionReference, Integer excludeId) {
        try {
            return salaryPaymentDAO.isTransactionReferenceExists(transactionReference, excludeId);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi kiem tra ma giao dich: " + e.getMessage());
            return false;
        }
    }

    @Override
    public BigDecimal calculateTotalPaymentAmount(LocalDate paymentDate) {
        try {
            // Tính cho 1 ngày: dùng khoảng từ ngày đến ngày
            return salaryPaymentDAO.calculateTotalAmountByDateRange(paymentDate, paymentDate);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh tong tien theo ngay: " + e.getMessage());
            return BigDecimal.ZERO;
        }
    }

    @Override
    public BigDecimal calculateTotalPaymentAmount(LocalDate startDate, LocalDate endDate) {
        try {
            return salaryPaymentDAO.calculateTotalAmountByDateRange(startDate, endDate);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh tong tien theo khoang ngay: " + e.getMessage());
            return BigDecimal.ZERO;
        }
    }

    @Override
    public BigDecimal calculateTotalPaymentAmountByMethod(SalaryPayment.PaymentMethod paymentMethod,
            LocalDate startDate,
            LocalDate endDate) {
        try {
            return salaryPaymentDAO.calculateTotalAmountByMethodAndDateRange(paymentMethod, startDate, endDate);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh tong tien theo phuong thuc: " + e.getMessage());
            return BigDecimal.ZERO;
        }
    }

    @Override
    public BigDecimal calculateTotalPaymentAmount(int month, int year) {
        try {
            return salaryPaymentDAO.calculateTotalAmountByYearAndMonth(year, month);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh tong tien thang/nam: " + e.getMessage());
            return BigDecimal.ZERO;
        }
    }

    @Override
    public BigDecimal calculateTotalPaymentAmountByYear(int year) {
        try {
            return salaryPaymentDAO.calculateTotalAmountByYear(year);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh tong tien theo nam: " + e.getMessage());
            return BigDecimal.ZERO;
        }
    }

    @Override
    public BigDecimal calculateAveragePaymentAmount(LocalDate startDate, LocalDate endDate) {
        try {
            // Không có API riêng → lấy tổng/đếm để tính trung bình là khả dĩ; ở đây giữ
            // nguyên zero nếu không có.
            // Đơn giản: tổng trong khoảng / số bản ghi trong khoảng.
            BigDecimal total = salaryPaymentDAO.calculateTotalAmountByDateRange(startDate, endDate);
            List<SalaryPayment> list = salaryPaymentDAO.findByPaymentDateRange(startDate, endDate);
            if (list.isEmpty())
                return BigDecimal.ZERO;
            return total.divide(new BigDecimal(list.size()), java.math.RoundingMode.HALF_UP);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tinh trung binh khoang ngay: " + e.getMessage());
            return BigDecimal.ZERO;
        }
    }

    @Override
    public BigDecimal calculateHighestPaymentAmount(LocalDate startDate, LocalDate endDate) {
        try {
            List<SalaryPayment> list = salaryPaymentDAO.findByPaymentDateRange(startDate, endDate);
            BigDecimal max = BigDecimal.ZERO;
            for (SalaryPayment p : list) {
                if (p.getAmount() != null && p.getAmount().compareTo(max) > 0) {
                    max = p.getAmount();
                }
            }
            return max;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim so tien lon nhat: " + e.getMessage());
            return BigDecimal.ZERO;
        }
    }

    @Override
    public BigDecimal calculateLowestPaymentAmount(LocalDate startDate, LocalDate endDate) {
        try {
            List<SalaryPayment> list = salaryPaymentDAO.findByPaymentDateRange(startDate, endDate);
            BigDecimal min = null;
            for (SalaryPayment p : list) {
                if (p.getAmount() == null)
                    continue;
                if (min == null || p.getAmount().compareTo(min) < 0) {
                    min = p.getAmount();
                }
            }
            return min == null ? BigDecimal.ZERO : min;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim so tien nho nhat: " + e.getMessage());
            return BigDecimal.ZERO;
        }
    }

    @Override
    public long getPaymentCount() {
        try {
            return salaryPaymentDAO.count();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem thanh toan: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getPaymentCountByDate(LocalDate paymentDate) {
        try {
            List<SalaryPayment> list = salaryPaymentDAO.findByPaymentDate(paymentDate);
            return list.size();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem theo ngay: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getPaymentCountByDateRange(LocalDate startDate, LocalDate endDate) {
        try {
            return salaryPaymentDAO.findByPaymentDateRange(startDate, endDate).size();
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem trong khoang: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getPaymentCountByMethod(SalaryPayment.PaymentMethod paymentMethod) {
        try {
            return (int) salaryPaymentDAO.countByPaymentMethod(paymentMethod);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem theo phuong thuc: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getPaymentCountByMonth(int month, int year) {
        try {
            return (int) salaryPaymentDAO.countByYearAndMonth(year, month);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem theo thang/nam: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int getPaymentCountByYear(int year) {
        try {
            return (int) salaryPaymentDAO.countByYear(year);
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi dem theo nam: " + e.getMessage());
            return 0;
        }
    }

    // ==============================
    // BÁO CÁO/HIỂN THỊ
    // ==============================

    @Override
    public String getPaymentReport(LocalDate startDate, LocalDate endDate) {
        try {
            return salaryPaymentDAO.getPaymentStatistics(startDate, endDate);
        } catch (Exception e) {
            return "Loi khi tao bao cao: " + e.getMessage();
        }
    }

    @Override
    public String getMonthlyPaymentReport(int month, int year) {
        try {
            return salaryPaymentDAO.getMonthlyPaymentReport(year, month);
        } catch (Exception e) {
            return "Loi khi tao bao cao thang: " + e.getMessage();
        }
    }

    @Override
    public String getYearlyPaymentReport(int year) {
        try {
            return salaryPaymentDAO.getYearlyPaymentReport(year);
        } catch (Exception e) {
            return "Loi khi tao bao cao nam: " + e.getMessage();
        }
    }

    @Override
    public String getPaymentMethodReport(SalaryPayment.PaymentMethod paymentMethod, LocalDate startDate,
            LocalDate endDate) {
        try {
            return salaryPaymentDAO.getPaymentMethodReport(paymentMethod, startDate, endDate);
        } catch (Exception e) {
            return "Loi khi tao bao cao phuong thuc: " + e.getMessage();
        }
    }

    @Override
    public String getPaymentStatistics(LocalDate startDate, LocalDate endDate) {
        try {
            return salaryPaymentDAO.getPaymentStatistics(startDate, endDate);
        } catch (Exception e) {
            return "Loi khi lay thong ke: " + e.getMessage();
        }
    }

    @Override
    public void displayPaymentInfo(SalaryPayment payment) {
        if (payment == null) {
            ConsoleUI.displayWarning("Khong co du lieu thanh toan!");
            return;
        }
        // Hiển thị thông tin thanh toán dạng hộp
        ConsoleUI.displayInfoBox(
                "THONG TIN THANH TOAN",
                "ID: " + payment.getId(),
                "SalaryID: " + payment.getSalaryId(),
                "Ngay: " + (payment.getPaymentDate() != null ? payment.getPaymentDate() : ""),
                "Phuong thuc: " + (payment.getPaymentMethod() != null ? payment.getPaymentMethod() : ""),
                "So tien: " + ConsoleUI.formatCurrency(payment.getAmount()),
                "Ma giao dich: " + (payment.hasTransactionReference() ? payment.getTransactionReference() : "(khong)"),
                "Ghi chu: " + (payment.getNotes() != null ? payment.getNotes() : ""));
    }

    @Override
    public void displayPaymentList(List<SalaryPayment> payments) {
        if (payments == null || payments.isEmpty()) {
            ConsoleUI.displayWarning("Khong co du lieu!");
            return;
        }

        String[] headers = new String[] { "ID", "SalaryID", "Ngay", "Method", "Amount", "Ref" };
        String[][] rows = new String[payments.size()][headers.length];
        for (int i = 0; i < payments.size(); i++) {
            SalaryPayment p = payments.get(i);
            rows[i][0] = String.valueOf(p.getId());
            rows[i][1] = String.valueOf(p.getSalaryId());
            rows[i][2] = p.getPaymentDate() != null ? p.getPaymentDate().toString() : "";
            rows[i][3] = p.getPaymentMethod() != null ? p.getPaymentMethod().toString() : "";
            rows[i][4] = ConsoleUI.formatCurrency(p.getAmount());
            rows[i][5] = p.hasTransactionReference() ? p.getTransactionReference() : "";
        }
        ConsoleUI.displayTableSortedById(headers, rows);
    }

    @Override
    public void displayPaymentStatistics() {
        ConsoleUI.displayHeader("THONG KE THANH TOAN NHANH");
        LocalDate today = LocalDate.now();
        String stats = getPaymentStatistics(today.minusDays(30), today);
        ConsoleUI.displayMessage(stats);
    }

    @Override
    public List<SalaryPayment> searchPayments(Integer salaryId, LocalDate startDate, LocalDate endDate,
            SalaryPayment.PaymentMethod paymentMethod, BigDecimal minAmount, BigDecimal maxAmount) {
        try {
            // Interface khai báo tham số: (salaryId, startDate, endDate, paymentMethod,
            // minAmount, maxAmount)
            // DAO.searchPayments nhận (employeeId, method, start, end, min, max). Không có
            // salaryId trực tiếp.
            // Ở đây fallback: nếu salaryId được cung cấp, lọc ở tầng service.
            List<SalaryPayment> result = salaryPaymentDAO.searchPayments(null, paymentMethod, startDate, endDate,
                    minAmount, maxAmount);
            if (salaryId != null && salaryId > 0) {
                List<SalaryPayment> filtered = new ArrayList<>();
                for (SalaryPayment p : result) {
                    if (p.getSalaryId() != null && p.getSalaryId().equals(salaryId)) {
                        filtered.add(p);
                    }
                }
                return filtered;
            }
            return result;
        } catch (Exception e) {
            ConsoleUI.displayError("Loi khi tim kiem thanh toan: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public List<SalaryPayment> sortPaymentsByDate(List<SalaryPayment> payments) {
        if (payments == null)
            return new ArrayList<>();
        payments.sort((a, b) -> {
            LocalDate da = a != null ? a.getPaymentDate() : null;
            LocalDate db = b != null ? b.getPaymentDate() : null;
            if (da == null && db == null)
                return 0;
            if (da == null)
                return 1;
            if (db == null)
                return -1;
            return db.compareTo(da); // Giảm dần
        });
        return payments;
    }

    @Override
    public List<SalaryPayment> sortPaymentsByAmount(List<SalaryPayment> payments) {
        if (payments == null)
            return new ArrayList<>();
        payments.sort((a, b) -> {
            BigDecimal aa = a != null ? a.getAmount() : BigDecimal.ZERO;
            BigDecimal bb = b != null ? b.getAmount() : BigDecimal.ZERO;
            return bb.compareTo(aa); // Giảm dần
        });
        return payments;
    }

    @Override
    public String getEmployeeWithHighestPayment(LocalDate startDate, LocalDate endDate) {
        // Không có join trực tiếp ở DAO → có thể cần SalaryDAO. Ở đây trả về chuỗi
        // thống kê rỗng để đảm bảo compile.
        List<SalaryPayment> list = salaryPaymentDAO.findByPaymentDateRange(startDate, endDate);
        // Placeholder thông tin tối giản
        return "Chua ho tro thong ke chi tiet" + (list != null ? " (" + list.size() + " ban ghi)" : "");
    }

    @Override
    public String getEmployeeWithLowestPayment(LocalDate startDate, LocalDate endDate) {
        return getEmployeeWithHighestPayment(startDate, endDate);
    }

    @Override
    public String getMostUsedPaymentMethod(LocalDate startDate, LocalDate endDate) {
        try {
            String stats = salaryPaymentDAO.getPaymentStatistics(startDate, endDate);
            return stats;
        } catch (Exception e) {
            return "Loi khi thong ke phuong thuc: " + e.getMessage();
        }
    }

    @Override
    public boolean exportPaymentReport(LocalDate startDate, LocalDate endDate, String filePath) {
        // Chưa yêu cầu xuất file ở phạm vi này
        ConsoleUI.displayWarning("Chuc nang chua ho tro!");
        return false;
    }

    @Override
    public boolean exportMonthlyPaymentReport(int month, int year, String filePath) {
        ConsoleUI.displayWarning("Chuc nang chua ho tro!");
        return false;
    }

    @Override
    public boolean exportYearlyPaymentReport(int year, String filePath) {
        ConsoleUI.displayWarning("Chuc nang chua ho tro!");
        return false;
    }
}
