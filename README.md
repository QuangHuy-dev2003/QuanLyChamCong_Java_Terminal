# HỆ THỐNG QUẢN LÝ CHẤM CÔNG VÀ TÍNH LƯƠNG

## MỤC LỤC

- [Giới thiệu](#giới-thiệu)
- [Tính năng chính](#tính-năng-chính)
- [Kiến trúc hệ thống](#kiến-trúc-hệ-thống)
- [Cấu trúc thư mục](#cấu-trúc-thư-mục)
- [Cài đặt và cấu hình](#cài-đặt-và-cấu-hình)
- [Cấu hình Database](#cấu-hình-database)
- [Hướng dẫn sử dụng](#hướng-dẫn-sử-dụng)
- [Luồng hoạt động](#luồng-hoạt-động)
- [Sơ đồ kiến trúc (Mermaid)](#sơ-đồ-kiến-trúc-mermaid)
- [Khối lệnh & ví dụ](#khối-lệnh--ví-dụ)
- [API Documentation](#api-documentation)
- [Phân tích thiết kế hệ thống](#phân-tích-thiết-kế-hệ-thống)
- [Báo cáo & Thống kê](#báo-cáo--thống-kê)
- [Troubleshooting](#troubleshooting)
- [Đóng góp](#đóng-góp)

## GIỚI THIỆU

Hệ thống console Java quản lý nhân sự, ca làm việc, chấm công, tính lương và thanh toán lương. Ứng dụng áp dụng Layered Architecture (Model-DAO-Service-CLI), dễ mở rộng và bảo trì.

### Mục tiêu dự án

- Quản lý toàn diện: Nhân viên, Phòng ban, Ca, Chấm công, Lương, Thanh toán
- Báo cáo chi tiết và thống kê nhanh
- Console UI rõ ràng, thân thiện
- Kiến trúc mở rộng, tách bạch

## TÍNH NĂNG CHÍNH

### 1. Quản lý Nhân viên

- CRUD, tìm kiếm theo tên/email/điện thoại
- Cập nhật phòng ban/ca; hiển thị danh sách trước khi chọn ID
- Sinh mã nhân viên; kiểm tra trùng thông tin; thống kê nhân sự

### 2. Quản lý Phòng ban

- CRUD; tìm kiếm theo tên
- Cập nhật/xóa trưởng phòng (chỉ chọn nhân viên thuộc phòng ban)
- Kiểm tra điều kiện xóa (không có nhân viên)

### 3. Quản lý Ca làm việc

- CRUD; cập nhật tên/giờ nghỉ/lương theo giờ
- Kiểm tra chồng lấn giờ (hỗ trợ ca qua đêm); bỏ kiểm tra nếu giữ nguyên giờ
- Kiểm tra điều kiện xóa (không có nhân viên); thống kê ca

### 4. Quản lý Chấm công

- Tạo/cập nhật/xóa; hiển thị danh sách trước khi chọn ID
- Validate thời gian: check-in < check-out; break trong khung làm việc
- Báo cáo chuỗi theo tháng/khoảng ngày; thống kê chấm công

### 5. Quản lý Lương

- Tính lương theo tháng: toàn bộ/nhân viên
- Cập nhật phụ cấp/thuê thưởng/khấu trừ; hiển thị bảng tháng
- Thống kê lương theo tháng

### 6. Quản lý Thanh toán lương

- Tạo thanh toán từ bản ghi lương (số tiền = net salary)
- Chọn phương thức theo ID (1: CASH, 2: BANK_TRANSFER, 3: CHECK)
- Tự sinh mã giao dịch; hiển thị chi tiết sau thao tác
- Thống kê thanh toán 30 ngày

### 7. Báo cáo & Thống kê

- Tổng quan nhân sự/phòng ban/ca
- Chấm công 30 ngày, thanh toán 30 ngày
- Lương theo tháng

## KIẾN TRÚC HỆ THỐNG

### Layered Architecture

```
┌─────────────────────────────────────┐
│           CLI Layer                 │
├─────────────────────────────────────┤
│          Service Layer              │
├─────────────────────────────────────┤
│           DAO Layer                 │
├─────────────────────────────────────┤
│           Model Layer               │
├─────────────────────────────────────┤
│         Database Layer              │
└─────────────────────────────────────┘
```

### Design Patterns

- Singleton (kết nối DB), DAO, Service, Template Method (BaseDAO)

### Database Schema (tổng quan)

```sql
-- Các bảng chính
employees, departments, shifts, attendance, salary, salary_payments;
```

## CẤU TRÚC THƯ MỤC

```
QuanLyChamCong/
├── README.md
├── database_schema.sql
├── database_schema_mermaid.txt
├── sample_data.sql
├── lib/
│   └── mysql-connector-j-9.4.0.jar
├── src/
│   ├── app/
│   │   └── Main.java
│   ├── cli/
│   │   ├── TimekeepingManagementCLI.java
│   │   ├── EmployeeCLI.java
│   │   ├── DepartmentCLI.java
│   │   ├── ShiftCLI.java
│   │   ├── AttendanceCLI.java
│   │   ├── SalaryCLI.java
│   │   ├── SalaryPaymentCLI.java
│   │   └── StatisticsCLI.java
│   ├── service/
│   ├── dao/
│   ├── model/
│   └── utils/
└── build/
```

## CÀI ĐẶT VÀ CẤU HÌNH

### Yêu cầu hệ thống

- Java: JDK 11+ (khuyến nghị 17)
- MySQL: 8.0+

### Cài đặt & chạy

```bash
cd "QuanLyChamCong"
javac -cp "lib/mysql-connector-j-9.4.0.jar:src" $(find src -name "*.java") -d build/classes
java -cp "lib/mysql-connector-j-9.4.0.jar:build/classes" app.Main
```

## CẤU HÌNH DATABASE

```sql
CREATE DATABASE IF NOT EXISTS quanly_chamcong CHARACTER SET utf8mb4;
USE quanly_chamcong;
```

```bash
mysql -u root -p quanly_chamcong < database_schema.sql
mysql -u root -p quanly_chamcong < sample_data.sql
```

Chỉnh `src/dao/DBConnection.java` (URL/username/password) cho phù hợp.

## HƯỚNG DẪN SỬ DỤNG

### Menu chính

```
1. Quan ly nhan vien
2. Quan ly phong ban
3. Quan ly ca lam viec
4. Quan ly cham cong
5. Quan ly luong
6. Quan ly thanh toan luong
7. Thong ke
0. Thoat
```

### Workflow ví dụ

- Tạo chấm công → nhập ngày → lưu
- Tính lương tháng → nhập tháng/năm → hiển thị bảng lương
- Thanh toán lương → chọn bản ghi lương → chọn phương thức theo ID → hệ thống tự lấy Net Salary

## LUỒNG HOẠT ĐỘNG

```mermaid
graph TD
    A[Khoi dong] --> B[Ket noi DB]
    B --> C[Menu chinh]
    C --> D{Chon chuc nang}
    D --> E[Nhan vien]
    D --> F[Phong ban]
    D --> G[Ca lam]
    D --> H[Cham cong]
    D --> I[Luong]
    D --> J[Thanh toan]
    D --> K[Thong ke]
```

## SƠ ĐỒ KIẾN TRÚC (Mermaid)

```mermaid
flowchart LR
  CLI[CLI Layer] --> Service[Service Layer]
  Service --> DAO[DAO Layer]
  DAO --> Model[Model Layer]
  Model --> DB[(MySQL)]
```

## KHỐI LỆNH & VÍ DỤ

### Biên dịch và chạy

```bash
javac -cp "lib/mysql-connector-j-9.4.0.jar:src" $(find src -name "*.java") -d build/classes
java -cp "lib/mysql-connector-j-9.4.0.jar:build/classes" app.Main
```

### Ví dụ SQL (trích từ database_schema.sql)

```sql
-- Index cho truy vấn chấm công
CREATE INDEX idx_attendance_date_range ON attendance(attendance_date, employee_id);
-- Index cho truy vấn lương theo tháng/năm
CREATE INDEX idx_salary_period ON salary(salary_year, salary_month, status);
-- Index cho truy vấn thanh toán theo tháng
CREATE INDEX idx_payment_period ON salary_payments(payment_date, payment_method);
```

## API DOCUMENTATION

- `EmployeeService`, `DepartmentService`, `ShiftService`
- `AttendanceService`, `SalaryService`, `SalaryPaymentService`
- Nhóm hàm: CRUD, tìm kiếm, báo cáo, thống kê; xem chi tiết trong `src/service/*.java`

## PHÂN TÍCH THIẾT KẾ HỆ THỐNG

- Separation of Concerns; Loose Coupling; High Cohesion
- Indexing theo truy vấn phổ biến (employee_id, date, month/year)
- Validation ở Service; nhập liệu an toàn ở CLI

## BÁO CÁO & THỐNG KÊ

- Attendance: `getAttendanceStatistics(start, end)`, các báo cáo theo tháng/khoảng ngày
- Salary: `getSalaryStatistics(month, year)`; hiển thị danh sách sau khi tính
- SalaryPayment: `getPaymentStatistics(start, end)`; chuẩn hóa format tiền tệ

## TROUBLESHOOTING

- Không thêm được: kiểm tra validate (tên ≥ 5 ký tự, ngày không ở tương lai, ID > 0)
- Trùng giờ ca: ca mới chồng lấn ca hiện có; chỉnh/tắt bớt ca trước khi thêm
- Thanh toán lương: cần có bản ghi lương (đã tính) trước khi tạo thanh toán

## ĐÓNG GÓP

- Quy trình: Fork → Branch → Commit → PR
- Coding standards: camelCase/PascalCase; comment tiếng Việt có dấu; xử lý exception rõ ràng
- Tài liệu tham khảo: `QuanLyKhachSan/README.md` (giữ sơ đồ Mermaid và code/SQL block)
