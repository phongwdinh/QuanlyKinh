package app.dao;

import app.database.DatabaseConnection;
import app.model.SanPham;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO xu ly San pham
 * 
 * @author admin
 */
public class SanPhamDAO {

    public List<SanPham> layTatCaSanPham() {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT sp.*, dm.TenDanhMuc, th.TenThuongHieu, ncc.TenNhaCungCap " +
                "FROM SanPham sp " +
                "LEFT JOIN DanhMuc dm ON sp.MaDanhMuc = dm.MaDanhMuc " +
                "LEFT JOIN ThuongHieu th ON sp.MaThuongHieu = th.MaThuongHieu " +
                "LEFT JOIN NhaCungCap ncc ON sp.MaNhaCungCap = ncc.MaNhaCungCap " +
                "WHERE sp.TrangThai = 1";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                SanPham sp = mapResultSetToSanPham(rs);
                list.add(sp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public SanPham layTheoMa(int maSanPham) {
        String sql = "SELECT sp.*, dm.TenDanhMuc, th.TenThuongHieu, ncc.TenNhaCungCap " +
                "FROM SanPham sp " +
                "LEFT JOIN DanhMuc dm ON sp.MaDanhMuc = dm.MaDanhMuc " +
                "LEFT JOIN ThuongHieu th ON sp.MaThuongHieu = th.MaThuongHieu " +
                "LEFT JOIN NhaCungCap ncc ON sp.MaNhaCungCap = ncc.MaNhaCungCap " +
                "WHERE sp.MaSanPham = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maSanPham);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapResultSetToSanPham(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<SanPham> timKiem(String tuKhoa, Integer maDanhMuc, Integer maThuongHieu,
            String mauSac, String kieuDang) {
        List<SanPham> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT sp.*, dm.TenDanhMuc, th.TenThuongHieu, ncc.TenNhaCungCap ");
        sql.append("FROM SanPham sp ");
        sql.append("LEFT JOIN DanhMuc dm ON sp.MaDanhMuc = dm.MaDanhMuc ");
        sql.append("LEFT JOIN ThuongHieu th ON sp.MaThuongHieu = th.MaThuongHieu ");
        sql.append("LEFT JOIN NhaCungCap ncc ON sp.MaNhaCungCap = ncc.MaNhaCungCap ");
        sql.append("WHERE sp.TrangThai = 1 ");

        List<Object> params = new ArrayList<>();

        if (tuKhoa != null && !tuKhoa.trim().isEmpty()) {
            sql.append("AND (sp.TenSanPham LIKE ? OR sp.MoTa LIKE ?) ");
            params.add("%" + tuKhoa + "%");
            params.add("%" + tuKhoa + "%");
        }

        if (maDanhMuc != null && maDanhMuc > 0) {
            sql.append("AND sp.MaDanhMuc = ? ");
            params.add(maDanhMuc);
        }

        if (maThuongHieu != null && maThuongHieu > 0) {
            sql.append("AND sp.MaThuongHieu = ? ");
            params.add(maThuongHieu);
        }

        if (mauSac != null && !mauSac.trim().isEmpty()) {
            sql.append("AND sp.MauSac LIKE ? ");
            params.add("%" + mauSac + "%");
        }

        if (kieuDang != null && !kieuDang.trim().isEmpty()) {
            sql.append("AND sp.KieuDang LIKE ? ");
            params.add("%" + kieuDang + "%");
        }

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToSanPham(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean themSanPham(SanPham sp) {
        String sql = "INSERT INTO SanPham (TenSanPham, MaDanhMuc, MaThuongHieu, MaNhaCungCap, " +
                "GiaNhap, GiaBan, SoLuongTon, MauSac, ChatLieu, KichThuoc, KieuDang, " +
                "MoTa, HinhAnh, HuongDanBaoQuan, TrangThai) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setNString(1, sp.getTenSanPham());
            ps.setInt(2, sp.getMaDanhMuc());
            ps.setInt(3, sp.getMaThuongHieu());
            ps.setInt(4, sp.getMaNhaCungCap());
            ps.setBigDecimal(5, sp.getGiaNhap());
            ps.setBigDecimal(6, sp.getGiaBan());
            ps.setInt(7, sp.getSoLuongTon());
            ps.setNString(8, sp.getMauSac());
            ps.setNString(9, sp.getChatLieu());
            ps.setNString(10, sp.getKichThuoc());
            ps.setNString(11, sp.getKieuDang());
            ps.setNString(12, sp.getMoTa());
            ps.setString(13, sp.getHinhAnh());
            ps.setNString(14, sp.getHuongDanBaoQuan());
            ps.setBoolean(15, sp.isTrangThai());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean capNhatSanPham(SanPham sp) {
        String sql = "UPDATE SanPham SET TenSanPham = ?, MaDanhMuc = ?, MaThuongHieu = ?, " +
                "MaNhaCungCap = ?, GiaNhap = ?, GiaBan = ?, SoLuongTon = ?, MauSac = ?, " +
                "ChatLieu = ?, KichThuoc = ?, KieuDang = ?, MoTa = ?, HinhAnh = ?, " +
                "HuongDanBaoQuan = ?, TrangThai = ? WHERE MaSanPham = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setNString(1, sp.getTenSanPham());
            ps.setInt(2, sp.getMaDanhMuc());
            ps.setInt(3, sp.getMaThuongHieu());
            ps.setInt(4, sp.getMaNhaCungCap());
            ps.setBigDecimal(5, sp.getGiaNhap());
            ps.setBigDecimal(6, sp.getGiaBan());
            ps.setInt(7, sp.getSoLuongTon());
            ps.setNString(8, sp.getMauSac());
            ps.setNString(9, sp.getChatLieu());
            ps.setNString(10, sp.getKichThuoc());
            ps.setNString(11, sp.getKieuDang());
            ps.setNString(12, sp.getMoTa());
            ps.setString(13, sp.getHinhAnh());
            ps.setNString(14, sp.getHuongDanBaoQuan());
            ps.setBoolean(15, sp.isTrangThai());
            ps.setInt(16, sp.getMaSanPham());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean xoaSanPham(int maSanPham) {
        String sql = "UPDATE SanPham SET TrangThai = 0 WHERE MaSanPham = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maSanPham);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean capNhatSoLuong(int maSanPham, int soLuong) {
        String sql = "UPDATE SanPham SET SoLuongTon = SoLuongTon + ? WHERE MaSanPham = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, soLuong);
            ps.setInt(2, maSanPham);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<SanPham> laySanPhamSapHet(int nguong) {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT sp.*, dm.TenDanhMuc, th.TenThuongHieu, ncc.TenNhaCungCap " +
                "FROM SanPham sp " +
                "LEFT JOIN DanhMuc dm ON sp.MaDanhMuc = dm.MaDanhMuc " +
                "LEFT JOIN ThuongHieu th ON sp.MaThuongHieu = th.MaThuongHieu " +
                "LEFT JOIN NhaCungCap ncc ON sp.MaNhaCungCap = ncc.MaNhaCungCap " +
                "WHERE sp.TrangThai = 1 AND sp.SoLuongTon <= ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, nguong);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToSanPham(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private SanPham mapResultSetToSanPham(ResultSet rs) throws SQLException {
        SanPham sp = new SanPham();
        sp.setMaSanPham(rs.getInt("MaSanPham"));
        sp.setTenSanPham(rs.getNString("TenSanPham"));
        sp.setMaDanhMuc(rs.getInt("MaDanhMuc"));
        sp.setMaThuongHieu(rs.getInt("MaThuongHieu"));
        sp.setMaNhaCungCap(rs.getInt("MaNhaCungCap"));
        sp.setGiaNhap(rs.getBigDecimal("GiaNhap"));
        sp.setGiaBan(rs.getBigDecimal("GiaBan"));
        sp.setSoLuongTon(rs.getInt("SoLuongTon"));
        sp.setMauSac(rs.getNString("MauSac"));
        sp.setChatLieu(rs.getNString("ChatLieu"));
        sp.setKichThuoc(rs.getNString("KichThuoc"));
        sp.setKieuDang(rs.getNString("KieuDang"));
        sp.setMoTa(rs.getNString("MoTa"));
        sp.setHinhAnh(rs.getString("HinhAnh"));
        sp.setHuongDanBaoQuan(rs.getNString("HuongDanBaoQuan"));
        sp.setNgayTao(rs.getTimestamp("NgayTao"));
        sp.setTrangThai(rs.getBoolean("TrangThai"));

        // Thong tin bo sung
        sp.setTenDanhMuc(rs.getNString("TenDanhMuc"));
        sp.setTenThuongHieu(rs.getNString("TenThuongHieu"));
        sp.setTenNhaCungCap(rs.getNString("TenNhaCungCap"));

        return sp;
    }
}
