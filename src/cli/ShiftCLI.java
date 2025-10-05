package cli;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.List;
import model.Shift;
import service.ShiftService;
import utils.ConsoleUI;

/**
 * CLI cho chức năng Quản lý Ca làm việc
 */
public class ShiftCLI {

    private final ShiftService shiftService; // Inject

    public ShiftCLI(ShiftService shiftService) {
        this.shiftService = shiftService;
    }

    public void start() {
        while (true) {
            int c = ConsoleUI.displayMenu(
                    "Quan ly ca lam viec",
                    "Them ca",
                    "Cap nhat ca",
                    "Xoa ca",
                    "Tim theo ID",
                    "Danh sach tat ca",
                    "Tim theo ten",
                    "Cap nhat thoi gian ca",
                    "Cap nhat luong theo gio");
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
                    searchByName();
                    break;
                case 7:
                    updateTime();
                    break;
                case 8:
                    updateHourlyRate();
                    break;
                default:
                    ConsoleUI.displayError("Lua chon khong hop le!");
            }
            ConsoleUI.waitForEnter();
        }
    }

    private void create() {
        // Hien danh sach ca hien co de tham chieu
        shiftService.displayShiftList(shiftService.getAllShifts());
        String name = ConsoleUI.readRequiredName("Nhap ten ca");
        LocalTime start;
        LocalTime end;
        while (true) {
            start = ConsoleUI.readTime("Nhap gio bat dau");
            end = ConsoleUI.readTime("Nhap gio ket thuc");
            // Kiem tra trung thoi gian voi cac ca hien co
            boolean overlap = false;
            for (Shift sh : shiftService.getAllShifts()) {
                if (sh.getStartTime() == null || sh.getEndTime() == null)
                    continue;
                // Ca trong ngay
                boolean thisOverMid = end.isBefore(start);
                boolean otherOverMid = sh.getEndTime().isBefore(sh.getStartTime());
                java.time.LocalTime a1 = start;
                java.time.LocalTime a2 = end;
                java.time.LocalTime b1 = sh.getStartTime();
                java.time.LocalTime b2 = sh.getEndTime();
                // Chuan hoa: neu qua dem thi coi nhu 24h + end
                int a1m = a1.toSecondOfDay();
                int a2m = a2.toSecondOfDay() + (thisOverMid ? 24 * 3600 : 0);
                int b1m = b1.toSecondOfDay();
                int b2m = b2.toSecondOfDay() + (otherOverMid ? 24 * 3600 : 0);
                // Kiem tra giao nhau (mo phong theo cung ngay)
                if (a1m < b2m && b1m < a2m) {
                    overlap = true;
                    break;
                }
            }
            if (!overlap)
                break;
            ConsoleUI.displayError("Thoi gian ca lam viec bi trung! Vui long nhap lai.");
        }
        Integer breakMin = ConsoleUI.readPositiveInteger("Nhap thoi gian nghi (phut)", "Thoi gian nghi");
        BigDecimal rate = ConsoleUI.readPositiveBigDecimal("Nhap luong theo gio", "Luong theo gio");

        Shift s = new Shift();
        s.setName(name);
        s.setStartTime(start);
        s.setEndTime(end);
        s.setBreakDuration(breakMin);
        s.setHourlyRate(rate);
        s.setIsActive(true);
        boolean ok = shiftService.createShift(s);
        if (ok) {
            ConsoleUI.displaySuccess("Da them ca lam viec!");
            // Hien lai danh sach de thay ca moi
            shiftService.displayShiftList(shiftService.getAllShifts());
        }
    }

    private void update() {
        // Hien danh sach ca hien co
        shiftService.displayShiftList(shiftService.getAllShifts());
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID ca", "ID ca");
        Shift s = shiftService.getShiftById(id);
        if (s == null) {
            ConsoleUI.displayWarning("Khong tim thay!");
            return;
        }
        String name = ConsoleUI.readName("Nhap ten moi (bo trong neu giu nguyen)");
        if (!name.isEmpty())
            s.setName(name);
        boolean ok = shiftService.updateShift(s);
        if (ok) {
            ConsoleUI.displaySuccess("Da cap nhat ca!");
            Shift refreshed = shiftService.getShiftById(id);
            if (refreshed != null)
                shiftService.displayShiftInfo(refreshed);
        }
    }

    private void deleteById() {
        // Hien danh sach ca
        shiftService.displayShiftList(shiftService.getAllShifts());
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID ca", "ID ca");
        // Kiem tra co the xoa khong (khong co nhan vien thuoc ca)
        if (!shiftService.canDeleteShift(id)) {
            ConsoleUI.displayWarning("Ca dang co nhan vien, khong the xoa!");
            return;
        }
        boolean ok = shiftService.deleteShift(id);
        if (ok)
            ConsoleUI.displaySuccess("Da xoa ca!");
    }

    private void getById() {
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID ca", "ID ca");
        Shift s = shiftService.getShiftById(id);
        if (s == null) {
            ConsoleUI.displayWarning("Khong tim thay!");
            return;
        }
        shiftService.displayShiftInfo(s);
    }

    private void listAll() {
        List<Shift> list = shiftService.getAllShifts();
        shiftService.displayShiftList(list);
    }

    private void searchByName() {
        String name = ConsoleUI.readRequiredName("Nhap ten ca");
        List<Shift> list = shiftService.searchShiftsByName(name);
        shiftService.displayShiftList(list);
    }

    private void updateTime() {
        // Hien danh sach ca
        shiftService.displayShiftList(shiftService.getAllShifts());
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID ca", "ID ca");
        LocalTime start;
        LocalTime end;
        // Lay ca hien tai de so sanh neu nguoi dung giu nguyen gio
        Shift current = shiftService.getShiftById(id);
        while (true) {
            start = ConsoleUI.readTime("Nhap gio bat dau moi");
            end = ConsoleUI.readTime("Nhap gio ket thuc moi");
            // Neu khong thay doi gio → bo qua kiem tra trung
            if (current != null && current.getStartTime() != null && current.getEndTime() != null
                    && start != null && end != null
                    && start.equals(current.getStartTime()) && end.equals(current.getEndTime())) {
                break;
            }
            boolean overlap = false;
            for (Shift sh : shiftService.getAllShifts()) {
                if (sh.getId() != null && sh.getId().equals(id))
                    continue; // bo qua chinh no
                if (sh.getStartTime() == null || sh.getEndTime() == null)
                    continue;
                boolean thisOverMid = end.isBefore(start);
                boolean otherOverMid = sh.getEndTime().isBefore(sh.getStartTime());
                int a1m = start.toSecondOfDay();
                int a2m = end.toSecondOfDay() + (thisOverMid ? 24 * 3600 : 0);
                int b1m = sh.getStartTime().toSecondOfDay();
                int b2m = sh.getEndTime().toSecondOfDay() + (otherOverMid ? 24 * 3600 : 0);
                if (a1m < b2m && b1m < a2m) {
                    overlap = true;
                    break;
                }
            }
            if (!overlap)
                break;
            ConsoleUI.displayError("Thoi gian ca lam viec bi trung! Vui long nhap lai.");
        }
        boolean ok = shiftService.updateShiftTime(id, start, end);
        if (ok) {
            ConsoleUI.displaySuccess("Da cap nhat thoi gian ca!");
            Shift refreshed = shiftService.getShiftById(id);
            if (refreshed != null)
                shiftService.displayShiftInfo(refreshed);
        }
    }

    private void updateHourlyRate() {
        // Hien danh sach ca
        shiftService.displayShiftList(shiftService.getAllShifts());
        Integer id = ConsoleUI.readPositiveInteger("Nhap ID ca", "ID ca");
        java.math.BigDecimal rate = ConsoleUI.readPositiveBigDecimal("Nhap luong theo gio moi", "Luong theo gio");
        boolean ok = shiftService.updateHourlyRate(id, rate.doubleValue());
        if (ok) {
            ConsoleUI.displaySuccess("Da cap nhat luong theo gio!");
            Shift refreshed = shiftService.getShiftById(id);
            if (refreshed != null)
                shiftService.displayShiftInfo(refreshed);
        }
    }
}
