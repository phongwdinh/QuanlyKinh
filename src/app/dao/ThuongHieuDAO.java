package app.dao;

import app.database.DatabaseConnection;
import app.model.ThuongHieu;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO xu ly Thuong hieu
 * 
 * @author admin
 */
public class ThuongHieuDAO {

    public List<ThuongHieu> layTatCaThuongHieu() {
        List<ThuongHieu> list = new ArrayList<>();
        String sql = "SELECT * FROM ThuongHieu WHERE TrangThai = 1";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ThuongHieu th = new ThuongHieu();
                th.setMaThuongHieu(rs.getInt("MaThuongHieu"));
                th.setTenThuongHieu(rs.getNString("TenThuongHieu"));
                th.setMoTa(rs.getNString("MoTa"));
                th.setTrangThai(rs.getBoolean("TrangThai"));
                list.add(th);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public ThuongHieu layTheoMa(int maThuongHieu) {
        String sql = "SELECT * FROM ThuongHieu WHERE MaThuongHieu = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maThuongHieu);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                ThuongHieu th = new ThuongHieu();
                th.setMaThuongHieu(rs.getInt("MaThuongHieu"));
                th.setTenThuongHieu(rs.getNString("TenThuongHieu"));
                th.setMoTa(rs.getNString("MoTa"));
                th.setTrangThai(rs.getBoolean("TrangThai"));
                return th;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean themThuongHieu(ThuongHieu th) {
        String sql = "INSERT INTO ThuongHieu (TenThuongHieu, MoTa, TrangThai) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setNString(1, th.getTenThuongHieu());
            ps.setNString(2, th.getMoTa());
            ps.setBoolean(3, th.isTrangThai());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean capNhatThuongHieu(ThuongHieu th) {
        String sql = "UPDATE ThuongHieu SET TenThuongHieu = ?, MoTa = ?, TrangThai = ? WHERE MaThuongHieu = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setNString(1, th.getTenThuongHieu());
            ps.setNString(2, th.getMoTa());
            ps.setBoolean(3, th.isTrangThai());
            ps.setInt(4, th.getMaThuongHieu());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean xoaThuongHieu(int maThuongHieu) {
        String sql = "UPDATE ThuongHieu SET TrangThai = 0 WHERE MaThuongHieu = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maThuongHieu);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
