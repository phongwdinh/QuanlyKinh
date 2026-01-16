package app.dao;

import app.database.DatabaseConnection;
import app.model.NhaCungCap;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO xu ly Nha cung cap
 * 
 * @author admin
 */
public class NhaCungCapDAO {

    public List<NhaCungCap> layTatCaNhaCungCap() {
        List<NhaCungCap> list = new ArrayList<>();
        String sql = "SELECT * FROM NhaCungCap WHERE TrangThai = 1";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                NhaCungCap ncc = new NhaCungCap();
                ncc.setMaNhaCungCap(rs.getInt("MaNhaCungCap"));
                ncc.setTenNhaCungCap(rs.getNString("TenNhaCungCap"));
                ncc.setDiaChi(rs.getNString("DiaChi"));
                ncc.setSoDienThoai(rs.getString("SoDienThoai"));
                ncc.setEmail(rs.getString("Email"));
                ncc.setMoTa(rs.getNString("MoTa"));
                ncc.setNgayTao(rs.getTimestamp("NgayTao"));
                ncc.setTrangThai(rs.getBoolean("TrangThai"));
                list.add(ncc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public NhaCungCap layTheoMa(int maNhaCungCap) {
        String sql = "SELECT * FROM NhaCungCap WHERE MaNhaCungCap = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maNhaCungCap);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                NhaCungCap ncc = new NhaCungCap();
                ncc.setMaNhaCungCap(rs.getInt("MaNhaCungCap"));
                ncc.setTenNhaCungCap(rs.getNString("TenNhaCungCap"));
                ncc.setDiaChi(rs.getNString("DiaChi"));
                ncc.setSoDienThoai(rs.getString("SoDienThoai"));
                ncc.setEmail(rs.getString("Email"));
                ncc.setMoTa(rs.getNString("MoTa"));
                ncc.setNgayTao(rs.getTimestamp("NgayTao"));
                ncc.setTrangThai(rs.getBoolean("TrangThai"));
                return ncc;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean themNhaCungCap(NhaCungCap ncc) {
        String sql = "INSERT INTO NhaCungCap (TenNhaCungCap, DiaChi, SoDienThoai, Email, MoTa, TrangThai) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setNString(1, ncc.getTenNhaCungCap());
            ps.setNString(2, ncc.getDiaChi());
            ps.setString(3, ncc.getSoDienThoai());
            ps.setString(4, ncc.getEmail());
            ps.setNString(5, ncc.getMoTa());
            ps.setBoolean(6, ncc.isTrangThai());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean capNhatNhaCungCap(NhaCungCap ncc) {
        String sql = "UPDATE NhaCungCap SET TenNhaCungCap = ?, DiaChi = ?, SoDienThoai = ?, Email = ?, MoTa = ?, TrangThai = ? WHERE MaNhaCungCap = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setNString(1, ncc.getTenNhaCungCap());
            ps.setNString(2, ncc.getDiaChi());
            ps.setString(3, ncc.getSoDienThoai());
            ps.setString(4, ncc.getEmail());
            ps.setNString(5, ncc.getMoTa());
            ps.setBoolean(6, ncc.isTrangThai());
            ps.setInt(7, ncc.getMaNhaCungCap());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean xoaNhaCungCap(int maNhaCungCap) {
        String sql = "UPDATE NhaCungCap SET TrangThai = 0 WHERE MaNhaCungCap = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maNhaCungCap);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
