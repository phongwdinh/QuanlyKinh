/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Lớp kết nối cơ sở dữ liệu SQL Server
 * 
 * @author admin
 */
public class DatabaseConnection {

    // Cấu hình kết nối - thay đổi theo cấu hình của bạn
    private static final String SERVER_NAME = "localhost";
    private static final String DATABASE_NAME = "QuanLyKinhThoiTrang";
    private static final String USER = "sa";
    private static final String PASSWORD = "123456";

    private static Connection connection = null;

    /**
     * Lấy kết nối đến database
     * 
     * @return Connection object
     */
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // Load SQL Server JDBC Driver
                Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

                // Connection string
                String connectionUrl = "jdbc:sqlserver://" + SERVER_NAME + ":1433;"
                        + "databaseName=" + DATABASE_NAME + ";"
                        + "user=" + USER + ";"
                        + "password=" + PASSWORD + ";"
                        + "encrypt=false;"
                        + "trustServerCertificate=true;";

                connection = DriverManager.getConnection(connectionUrl);
                System.out.println("Kết nối database thành công!");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("Không tìm thấy SQL Server JDBC Driver!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Lỗi kết nối database!");
            e.printStackTrace();
        }
        return connection;
    }

    /**
     * Đóng kết nối database
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Đã đóng kết nối database!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Test kết nối database
     * 
     * @return true nếu kết nối thành công
     */
    public static boolean testConnection() {
        try {
            Connection conn = getConnection();
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}
