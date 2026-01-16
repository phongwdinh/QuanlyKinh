package app.dao;

import app.database.DatabaseConnection;
import app.model.DanhMuc;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO xu ly Danh muc
 * 
 * @author admin
 */
public class DanhMucDAO {

    public List<DanhMuc> layTatCaDanhMuc() {
        List<DanhMuc> list = new ArrayList<>();
        String sql = "SELECT * FROM DanhMuc WHERE TrangThai = 1";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                DanhMuc dm = new DanhMuc();
                dm.setMaDanhMuc(rs.getInt("MaDanhMuc"));
                dm.setTenDanhMuc(rs.getNString("TenDanhMuc"));
                dm.setMoTa(rs.getNString("MoTa"));
                dm.setTrangThai(rs.getBoolean("TrangThai"));
                list.add(dm);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public DanhMuc layTheoMa(int maDanhMuc) {
        String sql = "SELECT * FROM DanhMuc WHERE MaDanhMuc = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maDanhMuc);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                DanhMuc dm = new DanhMuc();
                dm.setMaDanhMuc(rs.getInt("MaDanhMuc"));
                dm.setTenDanhMuc(rs.getNString("TenDanhMuc"));
                dm.setMoTa(rs.getNString("MoTa"));
                dm.setTrangThai(rs.getBoolean("TrangThai"));
                return dm;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean themDanhMuc(DanhMuc dm) {
        String sql = "INSERT INTO DanhMuc (TenDanhMuc, MoTa, TrangThai) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setNString(1, dm.getTenDanhMuc());
            ps.setNString(2, dm.getMoTa());
            ps.setBoolean(3, dm.isTrangThai());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean capNhatDanhMuc(DanhMuc dm) {
        String sql = "UPDATE DanhMuc SET TenDanhMuc = ?, MoTa = ?, TrangThai = ? WHERE MaDanhMuc = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setNString(1, dm.getTenDanhMuc());
            ps.setNString(2, dm.getMoTa());
            ps.setBoolean(3, dm.isTrangThai());
            ps.setInt(4, dm.getMaDanhMuc());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean xoaDanhMuc(int maDanhMuc) {
        String sql = "UPDATE DanhMuc SET TrangThai = 0 WHERE MaDanhMuc = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maDanhMuc);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
