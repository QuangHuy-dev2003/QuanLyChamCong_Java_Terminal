package cli;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import model.Salary;
import model.SalaryPayment;
import service.SalaryPaymentService;
import service.SalaryService;
import utils.ConsoleUI;

/**
 * CLI cho chức năng Quản lý Thanh toán lương
 */
public class SalaryPaymentCLI {

    private final SalaryPaymentService salaryPaymentService; // Inject
    private final SalaryService salaryService; // De hien danh sach luong truoc khi tao thanh toan

    public SalaryPaymentCLI(SalaryPaymentService salaryPaymentService, SalaryService salaryService) {
        this.salaryPaymentService = salaryPaymentService;
        this.salaryService = salaryService;
    }

    public void start() {
        while (true) {
            int c = ConsoleUI.displayMenu(
                    "Quan ly thanh toan luong",
                    "Tao thanh toan",
                    "Cap nhat thanh toan",
                    "Xoa thanh toan",
                    "Tim theo ID",
                    "Danh sach tat ca",
                    "Tim theo ngay",
                    "Tim theo thang/nam");
            if (c == 0)
                break;
            switch (c) {
                case 1:
                    create();
                    break;
                case 2:
                    update();
                    break;
                case 3:
                    deleteById();
                    break;
                case 4:
                    getById();
                    break;
                case 5:
                    listAll();
                    break;
                case 6:
                    listByDate();
                    break;
                case 7:
                    listByMonthYear();
                    break;
                default:
                    ConsoleUI.displayError("Lua chon khong hop le!");
            }
            ConsoleUI.waitForEnter();
        }
    }

    private void create() {
        // Hien danh sach luong de chon
        List<Salary> salaries = salaryService.getAllSalaries();
        salaryService.displaySalaryList(salaries);
        Integer salaryId = ConsoleUI.readPositiveInteger("Nhap ID luong", "ID luong");
        LocalDate date = ConsoleUI.readDate("Nhap ngay thanh toan");
        // Chon phuong thuc theo ID de tranh nhap sai
        String[] headers = new String[] { "ID", "Phuong thuc" };
        String[][] rows = new String[][] {
                { "1", "CASH" },
                { "2", "BANK_TRANSFER" },
                { "3", "CHECK" }
        };
        ConsoleUI.displayTable(headers, rows);
        Integer methodId = ConsoleUI.readPositiveInteger("Nhap ID phuong thuc (1-3)", "ID phuong thuc");
        SalaryPayment.PaymentMethod method = SalaryPayment.PaymentMethod.CASH;
        if (methodId != null) {
            if (methodId == 2)
                method = SalaryPayment.PaymentMethod.BANK_TRANSFER;
            else if (methodId == 3)
                method = SalaryPayment.PaymentMethod.CHECK;
        }
        // Tu dong lay so tien = Net Salary cua ban ghi luong
        Salary salary = salaryService.getSalaryById(salaryId);
        if (salary == null) {
            ConsoleUI.displayWarning("Khong tim thay ban ghi luong!");
            return;
        }
        BigDecimal amount = salary.getNetSalary() != null ? salary.getNetSalary() : salary.calculateNetSalary();
        // Tu dong tao ma giao dich
        String ref = generateTransactionReference();
        // Khong co phan quyen user → dat co dinh 1
        Integer createdBy = 1;

        SalaryPayment p = new SalaryPayment();
        p.setSalaryId(salaryId);
        p.setPaymentDate(date);
        p.setPaymentMethod(method);
        p.setAmount(amount);
        p.setTransactionReference(ref);
        p.setCreatedBy(createdBy);

        boolean ok = salaryPaymentService.createPayment(p);
        if (ok) {
            ConsoleUI.displaySuccess("Da tao thanh toan!");
            SalaryPayment saved = salaryPaymentService.getPaymentBySalaryId(salaryId);
            if (saved != null)
                salaryPaymentService.displayPaymentInfo(saved);
        }
    }

    private void update() {
        // Hien danh sach thanh toan truoc khi chon
        salaryPaymentService.displayPaymentList(salaryPaymentService.getAllPayments());
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID thanh toan", "ID thanh toan");
        SalaryPayment p = salaryPaymentService.getPaymentById(id);
        if (p == null) {
            ConsoleUI.displayWarning("Khong tim thay!");
            return;
        }
        BigDecimal amount = ConsoleUI.readPositiveBigDecimal("Nhap so tien moi", "So tien");
        boolean ok = salaryPaymentService.updatePaymentAmount(id, amount);
        if (ok) {
            ConsoleUI.displaySuccess("Da cap nhat thanh toan!");
            SalaryPayment refreshed = salaryPaymentService.getPaymentById(id);
            if (refreshed != null)
                salaryPaymentService.displayPaymentInfo(refreshed);
        }
    }

    private void deleteById() {
        salaryPaymentService.displayPaymentList(salaryPaymentService.getAllPayments());
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID thanh toan", "ID thanh toan");
        boolean ok = salaryPaymentService.deletePayment(id);
        if (ok)
            ConsoleUI.displaySuccess("Da xoa thanh toan!");
    }

    private void getById() {
        salaryPaymentService.displayPaymentList(salaryPaymentService.getAllPayments());
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID thanh toan", "ID thanh toan");
        SalaryPayment p = salaryPaymentService.getPaymentById(id);
        if (p == null) {
            ConsoleUI.displayWarning("Khong tim thay!");
            return;
        }
        salaryPaymentService.displayPaymentInfo(p);
    }

    private void listAll() {
        List<SalaryPayment> list = salaryPaymentService.getAllPayments();
        salaryPaymentService.displayPaymentList(list);
    }

    private void listByDate() {
        LocalDate date = ConsoleUI.readDate("Nhap ngay");
        List<SalaryPayment> list = salaryPaymentService.getPaymentsByDate(date);
        salaryPaymentService.displayPaymentList(list);
    }

    private void listByMonthYear() {
        Integer month = ConsoleUI.readMonth("Nhap thang");
        Integer year = ConsoleUI.readYear("Nhap nam");
        if (month == null || year == null) {
            ConsoleUI.displayError("Thang/nam khong hop le!");
            return;
        }
        List<SalaryPayment> list = salaryPaymentService.getPaymentsByMonth(month, year);
        salaryPaymentService.displayPaymentList(list);
    }

    private SalaryPayment.PaymentMethod parseMethod(String s) {
        if (s == null)
            return SalaryPayment.PaymentMethod.CASH;
        String v = s.trim().toUpperCase();
        try {
            return SalaryPayment.PaymentMethod.valueOf(v);
        } catch (Exception e) {
            return SalaryPayment.PaymentMethod.CASH;
        }
    }

    // Tao ma giao dich don gian theo thoi gian + random
    private String generateTransactionReference() {
        String ts = java.time.LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        int rand = (int) (Math.random() * 9000) + 1000;
        return "PAY-" + ts + "-" + rand;
    }
}
