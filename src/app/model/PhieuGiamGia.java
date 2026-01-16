package app.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Model Phieu Giam Gia (Coupon)
 * 
 * @author admin
 */
public class PhieuGiamGia {
    private int maPhieu;
    private String maCode; // Ma code phieu giam gia (VD: GIAM10, SALE50)
    private String tenPhieu; // Ten phieu giam gia
    private int loaiGiam; // 0: Giam theo %, 1: Giam theo so tien
    private BigDecimal giaTriGiam; // Gia tri giam (% hoac so tien)
    private BigDecimal giaTriToiThieu; // Gia tri don hang toi thieu de ap dung
    private BigDecimal giamToiDa; // Gia tri giam toi da (neu giam theo %)
    private int soLuong; // So luong phieu phat hanh
    private int soLuongDaSuDung; // So luong da su dung
    private Timestamp ngayBatDau; // Ngay bat dau hieu luc
    private Timestamp ngayKetThuc; // Ngay het han
    private String moTa; // Mo ta phieu
    private Timestamp ngayTao;
    private boolean trangThai; // true: Hoat dong, false: Ngung

    public PhieuGiamGia() {
    }

    public int getMaPhieu() {
        return maPhieu;
    }

    public void setMaPhieu(int maPhieu) {
        this.maPhieu = maPhieu;
    }

    public String getMaCode() {
        return maCode;
    }

    public void setMaCode(String maCode) {
        this.maCode = maCode;
    }

    public String getTenPhieu() {
        return tenPhieu;
    }

    public void setTenPhieu(String tenPhieu) {
        this.tenPhieu = tenPhieu;
    }

    public int getLoaiGiam() {
        return loaiGiam;
    }

    public void setLoaiGiam(int loaiGiam) {
        this.loaiGiam = loaiGiam;
    }

    public BigDecimal getGiaTriGiam() {
        return giaTriGiam;
    }

    public void setGiaTriGiam(BigDecimal giaTriGiam) {
        this.giaTriGiam = giaTriGiam;
    }

    public BigDecimal getGiaTriToiThieu() {
        return giaTriToiThieu;
    }

    public void setGiaTriToiThieu(BigDecimal giaTriToiThieu) {
        this.giaTriToiThieu = giaTriToiThieu;
    }

    public BigDecimal getGiamToiDa() {
        return giamToiDa;
    }

    public void setGiamToiDa(BigDecimal giamToiDa) {
        this.giamToiDa = giamToiDa;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public int getSoLuongDaSuDung() {
        return soLuongDaSuDung;
    }

    public void setSoLuongDaSuDung(int soLuongDaSuDung) {
        this.soLuongDaSuDung = soLuongDaSuDung;
    }

    public Timestamp getNgayBatDau() {
        return ngayBatDau;
    }

    public void setNgayBatDau(Timestamp ngayBatDau) {
        this.ngayBatDau = ngayBatDau;
    }

    public Timestamp getNgayKetThuc() {
        return ngayKetThuc;
    }

    public void setNgayKetThuc(Timestamp ngayKetThuc) {
        this.ngayKetThuc = ngayKetThuc;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public Timestamp getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(Timestamp ngayTao) {
        this.ngayTao = ngayTao;
    }

    public boolean isTrangThai() {
        return trangThai;
    }

    public void setTrangThai(boolean trangThai) {
        this.trangThai = trangThai;
    }

    /**
     * Kiem tra phieu con hieu luc khong
     */
    public boolean conHieuLuc() {
        if (!trangThai)
            return false;
        Timestamp now = new Timestamp(System.currentTimeMillis());
        return now.after(ngayBatDau) && now.before(ngayKetThuc);
    }

    /**
     * Kiem tra phieu con so luong khong
     */
    public boolean conSoLuong() {
        return soLuongDaSuDung < soLuong;
    }

    /**
     * Tinh gia tri giam cho don hang
     */
    public BigDecimal tinhGiamGia(BigDecimal tongTien) {
        if (tongTien.compareTo(giaTriToiThieu) < 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal soTienGiam;
        if (loaiGiam == 0) {
            // Giam theo %
            soTienGiam = tongTien.multiply(giaTriGiam).divide(new BigDecimal(100));
            if (giamToiDa != null && soTienGiam.compareTo(giamToiDa) > 0) {
                soTienGiam = giamToiDa;
            }
        } else {
            // Giam theo so tien co dinh
            soTienGiam = giaTriGiam;
        }

        return soTienGiam;
    }
}
