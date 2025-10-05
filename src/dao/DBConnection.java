package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Lop quan ly ket noi co so du lieu MySQL cho he thong quan ly cham cong
 * Su dung pattern Singleton de dam bao chi co mot ket noi duy nhat
 */
public class DBConnection {
    // Thong tin ket noi database - cau hinh theo moi truong cua ban
    private static final String DB_URL = "jdbc:mysql://localhost:3306/quanly_chamcong";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "daohuy2003";
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";

    // Bien luu tru ket noi database (Singleton pattern)
    private static Connection connection = null;

    /**
     * Tao (hoac tai su dung) ket noi den MySQL database
     * Su dung Singleton pattern de tranh tao nhieu ket noi khong can thiet
     * 
     * @return Connection neu thanh cong, null neu co loi
     */
    public static Connection getConnection() {
        try {
            // Kiem tra xem ket noi hien tai co con hoat dong khong
            if (connection != null && !connection.isClosed()) {
                return connection;
            }

            // Dang ky MySQL JDBC Driver
            Class.forName(DB_DRIVER);

            // Tao ket noi moi den database
            connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);

        } catch (ClassNotFoundException e) {
            System.out.println("Khong tim thay MySQL JDBC Driver: " + e.getMessage());
            System.out.println("Hay dam bao da them mysql-connector-j vao classpath (lib/mysql-connector-j-*.jar)");
        } catch (SQLException e) {
            System.out.println("Loi ket noi MySQL: " + e.getMessage());
            System.out.println("SQL State: " + e.getSQLState());
            System.out.println("Error Code: " + e.getErrorCode());
            System.out.println("Hay kiem tra:");
            System.out.println("   - MySQL server da chay chua?");
            System.out.println("   - Database 'quanly_chamcong' da ton tai chua?");
            System.out.println("   - Username/Password co dung khong?");
        } catch (Exception e) {
            System.out.println("Loi khong xac dinh: " + e.getMessage());
        }
        return connection;
    }

    /**
     * Dong ket noi database neu dang mo
     * Nen goi method nay khi thoat ung dung de giai phong tai nguyen
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.out.println("Loi khi dong ket noi: " + e.getMessage());
        }
    }

    /**
     * Kiem tra ket noi database co hoat dong khong
     * Method nay dung de test ket noi truoc khi chay ung dung
     * 
     * @return true neu ket noi thanh cong, false neu khong
     */
    public static boolean testConnection() {
        Connection conn = getConnection();
        if (conn != null) {
            try {
                return !conn.isClosed();
            } catch (SQLException e) {
                return false;
            }
        }
        return false;
    }

    /**
     * In thong tin ket noi database (de debug)
     */
    public static void printConnectionInfo() {
        System.out.println("=== THONG TIN KET NOI DATABASE ===");
        System.out.println("URL: " + DB_URL);
        System.out.println("Username: " + DB_USERNAME);
        System.out.println("Driver: " + DB_DRIVER);
        System.out.println("Ket noi hien tai: " + (connection != null ? "Co" : "Khong"));
        if (connection != null) {
            try {
                System.out.println("Trang thai ket noi: " + (connection.isClosed() ? "Dong" : "Mo"));
            } catch (SQLException e) {
                System.out.println("Loi kiem tra trang thai ket noi: " + e.getMessage());
            }
        }
        System.out.println("================================");
    }
}
