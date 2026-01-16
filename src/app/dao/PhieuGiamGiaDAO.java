package app.dao;

import app.database.DatabaseConnection;
import app.model.PhieuGiamGia;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

/**
 * DAO xu ly Phieu Giam Gia
 * 
 * @author admin
 */
public class PhieuGiamGiaDAO {

    /**
     * Lay tat ca phieu giam gia
     */
    public List<PhieuGiamGia> layTatCaPhieuGiamGia() {
        List<PhieuGiamGia> list = new ArrayList<>();
        String sql = "SELECT * FROM PhieuGiamGia ORDER BY NgayTao DESC";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Lay phieu giam gia con hieu luc
     */
    public List<PhieuGiamGia> layPhieuConHieuLuc() {
        List<PhieuGiamGia> list = new ArrayList<>();
        String sql = "SELECT * FROM PhieuGiamGia WHERE TrangThai = 1 " +
                "AND NgayBatDau <= GETDATE() AND NgayKetThuc >= GETDATE() " +
                "AND SoLuongDaSuDung < SoLuong ORDER BY NgayKetThuc ASC";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Lay phieu theo ma
     */
    public PhieuGiamGia layTheoMa(int maPhieu) {
        String sql = "SELECT * FROM PhieuGiamGia WHERE MaPhieu = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maPhieu);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapResultSet(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Lay phieu theo ma code
     */
    public PhieuGiamGia layTheoCode(String maCode) {
        String sql = "SELECT * FROM PhieuGiamGia WHERE MaCode = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maCode.toUpperCase());
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapResultSet(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Them phieu giam gia moi
     */
    public boolean themPhieuGiamGia(PhieuGiamGia phieu) {
        String sql = "INSERT INTO PhieuGiamGia (MaCode, TenPhieu, LoaiGiam, GiaTriGiam, GiaTriToiThieu, " +
                "GiamToiDa, SoLuong, SoLuongDaSuDung, NgayBatDau, NgayKetThuc, MoTa, TrangThai) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, 0, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, phieu.getMaCode().toUpperCase());
            ps.setNString(2, phieu.getTenPhieu());
            ps.setInt(3, phieu.getLoaiGiam());
            ps.setBigDecimal(4, phieu.getGiaTriGiam());
            ps.setBigDecimal(5, phieu.getGiaTriToiThieu());
            ps.setBigDecimal(6, phieu.getGiamToiDa());
            ps.setInt(7, phieu.getSoLuong());
            ps.setTimestamp(8, phieu.getNgayBatDau());
            ps.setTimestamp(9, phieu.getNgayKetThuc());
            ps.setNString(10, phieu.getMoTa());
            ps.setBoolean(11, phieu.isTrangThai());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Loi them phieu giam gia: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Cap nhat phieu giam gia
     */
    public boolean capNhatPhieuGiamGia(PhieuGiamGia phieu) {
        String sql = "UPDATE PhieuGiamGia SET MaCode = ?, TenPhieu = ?, LoaiGiam = ?, GiaTriGiam = ?, " +
                "GiaTriToiThieu = ?, GiamToiDa = ?, SoLuong = ?, NgayBatDau = ?, NgayKetThuc = ?, " +
                "MoTa = ?, TrangThai = ? WHERE MaPhieu = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, phieu.getMaCode().toUpperCase());
            ps.setNString(2, phieu.getTenPhieu());
            ps.setInt(3, phieu.getLoaiGiam());
            ps.setBigDecimal(4, phieu.getGiaTriGiam());
            ps.setBigDecimal(5, phieu.getGiaTriToiThieu());
            ps.setBigDecimal(6, phieu.getGiamToiDa());
            ps.setInt(7, phieu.getSoLuong());
            ps.setTimestamp(8, phieu.getNgayBatDau());
            ps.setTimestamp(9, phieu.getNgayKetThuc());
            ps.setNString(10, phieu.getMoTa());
            ps.setBoolean(11, phieu.isTrangThai());
            ps.setInt(12, phieu.getMaPhieu());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Xoa phieu giam gia (soft delete)
     */
    public boolean xoaPhieuGiamGia(int maPhieu) {
        String sql = "UPDATE PhieuGiamGia SET TrangThai = 0 WHERE MaPhieu = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maPhieu);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Su dung phieu giam gia (tang so luong da su dung)
     */
    public boolean suDungPhieu(int maPhieu) {
        String sql = "UPDATE PhieuGiamGia SET SoLuongDaSuDung = SoLuongDaSuDung + 1 WHERE MaPhieu = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maPhieu);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Kiem tra ma code da ton tai chua
     */
    public boolean kiemTraMaCodeTonTai(String maCode, int excludeId) {
        String sql = "SELECT COUNT(*) FROM PhieuGiamGia WHERE MaCode = ? AND MaPhieu != ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maCode.toUpperCase());
            ps.setInt(2, excludeId);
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
     * Tim kiem phieu giam gia
     */
    public List<PhieuGiamGia> timKiem(String tuKhoa) {
        List<PhieuGiamGia> list = new ArrayList<>();
        String sql = "SELECT * FROM PhieuGiamGia WHERE MaCode LIKE ? OR TenPhieu LIKE ? ORDER BY NgayTao DESC";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            String keyword = "%" + tuKhoa + "%";
            ps.setString(1, keyword);
            ps.setString(2, keyword);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Map ResultSet sang PhieuGiamGia object
     */
    private PhieuGiamGia mapResultSet(ResultSet rs) throws SQLException {
        PhieuGiamGia p = new PhieuGiamGia();
        p.setMaPhieu(rs.getInt("MaPhieu"));
        p.setMaCode(rs.getString("MaCode"));
        p.setTenPhieu(rs.getNString("TenPhieu"));
        p.setLoaiGiam(rs.getInt("LoaiGiam"));
        p.setGiaTriGiam(rs.getBigDecimal("GiaTriGiam"));
        p.setGiaTriToiThieu(rs.getBigDecimal("GiaTriToiThieu"));
        p.setGiamToiDa(rs.getBigDecimal("GiamToiDa"));
        p.setSoLuong(rs.getInt("SoLuong"));
        p.setSoLuongDaSuDung(rs.getInt("SoLuongDaSuDung"));
        p.setNgayBatDau(rs.getTimestamp("NgayBatDau"));
        p.setNgayKetThuc(rs.getTimestamp("NgayKetThuc"));
        p.setMoTa(rs.getNString("MoTa"));
        p.setNgayTao(rs.getTimestamp("NgayTao"));
        p.setTrangThai(rs.getBoolean("TrangThai"));
        return p;
    }
}
