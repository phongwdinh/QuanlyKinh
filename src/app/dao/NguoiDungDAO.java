/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app.dao;

import app.database.DatabaseConnection;
import app.model.NguoiDung;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object cho NguoiDung
 * 
 * @author admin
 */
public class NguoiDungDAO {

    private Connection connection;

    public NguoiDungDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    /**
     * Đăng nhập hệ thống
     * 
     * @param tenDangNhap tên đăng nhập
     * @param matKhau     mật khẩu
     * @return NguoiDung nếu đăng nhập thành công, null nếu thất bại
     */
    public NguoiDung dangNhap(String tenDangNhap, String matKhau) {
        String sql = "SELECT * FROM NguoiDung WHERE TenDangNhap = ? AND MatKhau = ? AND TrangThai = 1";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, tenDangNhap);
            ps.setString(2, matKhau);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapResultSetToNguoiDung(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Đăng ký tài khoản mới
     * 
     * @param nguoiDung thông tin người dùng
     * @return true nếu đăng ký thành công
     */
    public boolean dangKy(NguoiDung nguoiDung) {
        String sql = "INSERT INTO NguoiDung (TenDangNhap, MatKhau, HoTen, Email, SoDienThoai, DiaChi, VaiTro, NgayTao, TrangThai) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, GETDATE(), 1)";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, nguoiDung.getTenDangNhap());
            ps.setString(2, nguoiDung.getMatKhau());
            ps.setString(3, nguoiDung.getHoTen());
            ps.setString(4, nguoiDung.getEmail());
            ps.setString(5, nguoiDung.getSoDienThoai());
            ps.setString(6, nguoiDung.getDiaChi());
            ps.setString(7, nguoiDung.getVaiTro());

            int result = ps.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Kiểm tra tên đăng nhập đã tồn tại chưa
     * 
     * @param tenDangNhap tên đăng nhập cần kiểm tra
     * @return true nếu đã tồn tại
     */
    public boolean kiemTraTenDangNhap(String tenDangNhap) {
        String sql = "SELECT COUNT(*) FROM NguoiDung WHERE TenDangNhap = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, tenDangNhap);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Kiểm tra email đã tồn tại chưa
     * 
     * @param email email cần kiểm tra
     * @return true nếu đã tồn tại
     */
    public boolean kiemTraEmail(String email) {
        String sql = "SELECT COUNT(*) FROM NguoiDung WHERE Email = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Lấy danh sách tất cả người dùng
     * 
     * @return List<NguoiDung>
     */
    public List<NguoiDung> layTatCaNguoiDung() {
        List<NguoiDung> danhSach = new ArrayList<>();
        String sql = "SELECT * FROM NguoiDung ORDER BY MaNguoiDung DESC";

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                danhSach.add(mapResultSetToNguoiDung(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return danhSach;
    }

    /**
     * Lấy người dùng theo mã
     * 
     * @param maNguoiDung mã người dùng
     * @return NguoiDung
     */
    public NguoiDung layNguoiDungTheoMa(int maNguoiDung) {
        String sql = "SELECT * FROM NguoiDung WHERE MaNguoiDung = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, maNguoiDung);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapResultSetToNguoiDung(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Cập nhật thông tin người dùng
     * 
     * @param nguoiDung thông tin người dùng cần cập nhật
     * @return true nếu cập nhật thành công
     */
    public boolean capNhatNguoiDung(NguoiDung nguoiDung) {
        String sql = "UPDATE NguoiDung SET HoTen = ?, Email = ?, SoDienThoai = ?, DiaChi = ?, VaiTro = ?, TrangThai = ? "
                + "WHERE MaNguoiDung = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, nguoiDung.getHoTen());
            ps.setString(2, nguoiDung.getEmail());
            ps.setString(3, nguoiDung.getSoDienThoai());
            ps.setString(4, nguoiDung.getDiaChi());
            ps.setString(5, nguoiDung.getVaiTro());
            ps.setBoolean(6, nguoiDung.isTrangThai());
            ps.setInt(7, nguoiDung.getMaNguoiDung());

            int result = ps.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Đổi mật khẩu
     * 
     * @param maNguoiDung mã người dùng
     * @param matKhauMoi  mật khẩu mới
     * @return true nếu đổi thành công
     */
    public boolean doiMatKhau(int maNguoiDung, String matKhauMoi) {
        String sql = "UPDATE NguoiDung SET MatKhau = ? WHERE MaNguoiDung = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, matKhauMoi);
            ps.setInt(2, maNguoiDung);

            int result = ps.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Xóa người dùng (thay đổi trạng thái)
     * 
     * @param maNguoiDung mã người dùng cần xóa
     * @return true nếu xóa thành công
     */
    public boolean xoaNguoiDung(int maNguoiDung) {
        String sql = "UPDATE NguoiDung SET TrangThai = 0 WHERE MaNguoiDung = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, maNguoiDung);

            int result = ps.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Lấy danh sách người dùng theo vai trò
     * 
     * @param vaiTro vai trò cần lọc
     * @return List<NguoiDung>
     */
    public List<NguoiDung> layNguoiDungTheoVaiTro(String vaiTro) {
        List<NguoiDung> danhSach = new ArrayList<>();
        String sql = "SELECT * FROM NguoiDung WHERE VaiTro = ? AND TrangThai = 1";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, vaiTro);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                danhSach.add(mapResultSetToNguoiDung(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return danhSach;
    }

    /**
     * Map ResultSet sang đối tượng NguoiDung
     * 
     * @param rs ResultSet
     * @return NguoiDung
     * @throws SQLException
     */
    private NguoiDung mapResultSetToNguoiDung(ResultSet rs) throws SQLException {
        NguoiDung nguoiDung = new NguoiDung();
        nguoiDung.setMaNguoiDung(rs.getInt("MaNguoiDung"));
        nguoiDung.setTenDangNhap(rs.getString("TenDangNhap"));
        nguoiDung.setMatKhau(rs.getString("MatKhau"));
        nguoiDung.setHoTen(rs.getString("HoTen"));
        nguoiDung.setEmail(rs.getString("Email"));
        nguoiDung.setSoDienThoai(rs.getString("SoDienThoai"));
        nguoiDung.setDiaChi(rs.getString("DiaChi"));
        nguoiDung.setVaiTro(rs.getString("VaiTro"));
        nguoiDung.setNgayTao(rs.getDate("NgayTao"));
        nguoiDung.setTrangThai(rs.getBoolean("TrangThai"));
        return nguoiDung;
    }
}
