-- =====================================================
-- DATABASE SCHEMA: QUẢN LÝ CHẤM CÔNG VÀ TÍNH LƯƠNG
-- Công ty may - Hệ thống quản lý nhân sự
-- =====================================================

-- Tạo database
CREATE DATABASE IF NOT EXISTS quanly_chamcong;
USE quanly_chamcong;

-- =====================================================
-- 1. BẢNG PHÒNG BAN (DEPARTMENTS)
-- =====================================================
CREATE TABLE departments (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL COMMENT 'Tên phòng ban',
    description TEXT COMMENT 'Mô tả phòng ban',
    manager_id INT COMMENT 'ID người quản lý phòng ban',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_department_name (name),
    INDEX idx_department_manager (manager_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Bảng phòng ban';

-- =====================================================
-- 2. BẢNG CA LÀM VIỆC (SHIFTS)
-- =====================================================
CREATE TABLE shifts (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL COMMENT 'Tên ca làm việc',
    start_time TIME NOT NULL COMMENT 'Giờ bắt đầu ca',
    end_time TIME NOT NULL COMMENT 'Giờ kết thúc ca',
    break_duration INT DEFAULT 0 COMMENT 'Thời gian nghỉ (phút)',
    hourly_rate DECIMAL(10,2) NOT NULL COMMENT 'Mức lương theo giờ',
    is_active BOOLEAN DEFAULT TRUE COMMENT 'Ca có đang hoạt động',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_shift_name (name),
    INDEX idx_shift_active (is_active)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Bảng ca làm việc';

-- =====================================================
-- 3. BẢNG NHÂN VIÊN (EMPLOYEES)
-- =====================================================
CREATE TABLE employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    employee_code VARCHAR(20) UNIQUE NOT NULL COMMENT 'Mã nhân viên',
    full_name VARCHAR(100) NOT NULL COMMENT 'Họ và tên',
    email VARCHAR(100) UNIQUE COMMENT 'Email',
    phone VARCHAR(15) COMMENT 'Số điện thoại',
    address TEXT COMMENT 'Địa chỉ',
    date_of_birth DATE COMMENT 'Ngày sinh',
    hire_date DATE NOT NULL COMMENT 'Ngày vào làm',
    position VARCHAR(100) COMMENT 'Chức vụ',
    department_id INT NOT NULL COMMENT 'ID phòng ban',
    shift_id INT NOT NULL COMMENT 'ID ca làm việc',
    base_salary DECIMAL(12,2) NOT NULL COMMENT 'Lương cơ bản',
    status ENUM('ACTIVE', 'INACTIVE', 'SUSPENDED') DEFAULT 'ACTIVE' COMMENT 'Trạng thái',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_employee_code (employee_code),
    INDEX idx_employee_name (full_name),
    INDEX idx_employee_department (department_id),
    INDEX idx_employee_shift (shift_id),
    INDEX idx_employee_status (status),
    FOREIGN KEY (department_id) REFERENCES departments(id) ON DELETE RESTRICT,
    FOREIGN KEY (shift_id) REFERENCES shifts(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Bảng nhân viên';

-- Cập nhật khóa ngoại cho departments.manager_id
ALTER TABLE departments 
ADD FOREIGN KEY (manager_id) REFERENCES employees(id) ON DELETE SET NULL;

-- =====================================================
-- 4. BẢNG CHẤM CÔNG (ATTENDANCE)
-- =====================================================
CREATE TABLE attendance (
    id INT PRIMARY KEY AUTO_INCREMENT,
    employee_id INT NOT NULL COMMENT 'ID nhân viên',
    attendance_date DATE NOT NULL COMMENT 'Ngày chấm công',
    check_in_time TIME COMMENT 'Giờ vào làm',
    check_out_time TIME COMMENT 'Giờ tan làm',
    break_start TIME COMMENT 'Giờ bắt đầu nghỉ',
    break_end TIME COMMENT 'Giờ kết thúc nghỉ',
    total_hours DECIMAL(4,2) DEFAULT 0 COMMENT 'Tổng số giờ làm việc',
    overtime_hours DECIMAL(4,2) DEFAULT 0 COMMENT 'Số giờ làm thêm',
    status ENUM('PRESENT', 'ABSENT', 'LATE', 'EARLY_LEAVE') DEFAULT 'PRESENT' COMMENT 'Trạng thái',
    notes TEXT COMMENT 'Ghi chú',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_attendance_employee (employee_id),
    INDEX idx_attendance_date (attendance_date),
    INDEX idx_attendance_status (status),
    INDEX idx_attendance_employee_date (employee_id, attendance_date),
    FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE CASCADE,
    UNIQUE KEY unique_attendance_per_day (employee_id, attendance_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Bảng chấm công';

-- =====================================================
-- 5. BẢNG LƯƠNG (SALARY)
-- =====================================================
CREATE TABLE salary (
    id INT PRIMARY KEY AUTO_INCREMENT,
    employee_id INT NOT NULL COMMENT 'ID nhân viên',
    salary_month INT NOT NULL COMMENT 'Tháng lương (1-12)',
    salary_year INT NOT NULL COMMENT 'Năm lương',
    base_salary DECIMAL(12,2) NOT NULL COMMENT 'Lương cơ bản',
    total_hours DECIMAL(6,2) DEFAULT 0 COMMENT 'Tổng giờ làm việc',
    overtime_hours DECIMAL(6,2) DEFAULT 0 COMMENT 'Tổng giờ làm thêm',
    hourly_rate DECIMAL(10,2) NOT NULL COMMENT 'Mức lương theo giờ',
    overtime_rate DECIMAL(10,2) DEFAULT 0 COMMENT 'Mức lương làm thêm',
    gross_salary DECIMAL(12,2) NOT NULL COMMENT 'Tổng lương trước khấu trừ',
    allowance DECIMAL(10,2) DEFAULT 0 COMMENT 'Phụ cấp',
    bonus DECIMAL(10,2) DEFAULT 0 COMMENT 'Thưởng',
    deduction DECIMAL(10,2) DEFAULT 0 COMMENT 'Khấu trừ',
    net_salary DECIMAL(12,2) NOT NULL COMMENT 'Lương thực nhận',
    status ENUM('PENDING', 'APPROVED', 'PAID') DEFAULT 'PENDING' COMMENT 'Trạng thái',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_salary_employee (employee_id),
    INDEX idx_salary_month_year (salary_month, salary_year),
    INDEX idx_salary_status (status),
    INDEX idx_salary_employee_month_year (employee_id, salary_month, salary_year),
    FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE CASCADE,
    UNIQUE KEY unique_salary_per_month (employee_id, salary_month, salary_year)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Bảng lương';

-- =====================================================
-- 6. BẢNG THANH TOÁN LƯƠNG (SALARY_PAYMENTS)
-- =====================================================
CREATE TABLE salary_payments (
    id INT PRIMARY KEY AUTO_INCREMENT,
    salary_id INT NOT NULL COMMENT 'ID bảng lương',
    payment_date DATE NOT NULL COMMENT 'Ngày thanh toán',
    payment_method ENUM('CASH', 'BANK_TRANSFER', 'CHECK') NOT NULL COMMENT 'Phương thức thanh toán',
    amount DECIMAL(12,2) NOT NULL COMMENT 'Số tiền thanh toán',
    transaction_reference VARCHAR(100) COMMENT 'Mã giao dịch',
    notes TEXT COMMENT 'Ghi chú',
    created_by INT COMMENT 'Người tạo thanh toán',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_payment_salary (salary_id),
    INDEX idx_payment_date (payment_date),
    INDEX idx_payment_method (payment_method),
    FOREIGN KEY (salary_id) REFERENCES salary(id) ON DELETE CASCADE,
    FOREIGN KEY (created_by) REFERENCES employees(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Bảng thanh toán lương';

-- =====================================================
-- TRIGGERS VÀ STORED PROCEDURES
-- =====================================================

-- Trigger tính toán tổng giờ làm việc tự động
DELIMITER $$
CREATE TRIGGER tr_calculate_work_hours
BEFORE UPDATE ON attendance
FOR EACH ROW
BEGIN
    IF NEW.check_in_time IS NOT NULL AND NEW.check_out_time IS NOT NULL THEN
        -- Tính tổng giờ làm việc (trừ thời gian nghỉ)
        SET NEW.total_hours = TIMESTAMPDIFF(MINUTE, 
            CONCAT(NEW.attendance_date, ' ', NEW.check_in_time),
            CONCAT(NEW.attendance_date, ' ', NEW.check_out_time)
        ) / 60.0;
        
        -- Trừ thời gian nghỉ nếu có
        IF NEW.break_start IS NOT NULL AND NEW.break_end IS NOT NULL THEN
            SET NEW.total_hours = NEW.total_hours - (
                TIMESTAMPDIFF(MINUTE, 
                    CONCAT(NEW.attendance_date, ' ', NEW.break_start),
                    CONCAT(NEW.attendance_date, ' ', NEW.break_end)
                ) / 60.0
            );
        END IF;
        
        -- Tính giờ làm thêm (nếu > 8 giờ/ngày)
        IF NEW.total_hours > 8 THEN
            SET NEW.overtime_hours = NEW.total_hours - 8;
        ELSE
            SET NEW.overtime_hours = 0;
        END IF;
    END IF;
END$$
DELIMITER ;

-- =====================================================
-- VIEWS CHO BÁO CÁO
-- =====================================================

-- View tổng hợp chấm công theo tháng
CREATE VIEW v_monthly_attendance AS
SELECT 
    e.id as employee_id,
    e.employee_code,
    e.full_name,
    d.name as department_name,
    s.name as shift_name,
    MONTH(a.attendance_date) as month,
    YEAR(a.attendance_date) as year,
    COUNT(CASE WHEN a.status = 'PRESENT' THEN 1 END) as days_present,
    COUNT(CASE WHEN a.status = 'ABSENT' THEN 1 END) as days_absent,
    COUNT(CASE WHEN a.status = 'LATE' THEN 1 END) as days_late,
    SUM(a.total_hours) as total_hours,
    SUM(a.overtime_hours) as total_overtime_hours
FROM employees e
LEFT JOIN attendance a ON e.id = a.employee_id
LEFT JOIN departments d ON e.department_id = d.id
LEFT JOIN shifts s ON e.shift_id = s.id
WHERE a.attendance_date IS NOT NULL
GROUP BY e.id, e.employee_code, e.full_name, d.name, s.name, 
         MONTH(a.attendance_date), YEAR(a.attendance_date);

-- View báo cáo lương tháng
CREATE VIEW v_monthly_salary_report AS
SELECT 
    s.id as salary_id,
    e.employee_code,
    e.full_name,
    d.name as department_name,
    s.salary_month,
    s.salary_year,
    s.base_salary,
    s.total_hours,
    s.overtime_hours,
    s.gross_salary,
    s.allowance,
    s.bonus,
    s.deduction,
    s.net_salary,
    s.status,
    sp.payment_date,
    sp.payment_method,
    sp.amount as paid_amount
FROM salary s
JOIN employees e ON s.employee_id = e.id
JOIN departments d ON e.department_id = d.id
LEFT JOIN salary_payments sp ON s.id = sp.salary_id;

-- =====================================================
-- INDEXES BỔ SUNG CHO PERFORMANCE
-- =====================================================

-- Index cho truy vấn chấm công theo khoảng thời gian
CREATE INDEX idx_attendance_date_range ON attendance(attendance_date, employee_id);

-- Index cho truy vấn lương theo tháng/năm
CREATE INDEX idx_salary_period ON salary(salary_year, salary_month, status);

-- Index cho truy vấn thanh toán theo tháng
CREATE INDEX idx_payment_period ON salary_payments(payment_date, payment_method);
