/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app.utils;

import app.model.NguoiDung;

/**
 * Lớp quản lý phiên đăng nhập
 * 
 * @author admin
 */
public class Session {

    private static NguoiDung nguoiDungHienTai = null;

    /**
     * Lấy người dùng hiện tại đang đăng nhập
     * 
     * @return NguoiDung
     */
    public static NguoiDung getNguoiDungHienTai() {
        return nguoiDungHienTai;
    }

    /**
     * Đặt người dùng hiện tại
     * 
     * @param nguoiDung người dùng đăng nhập
     */
    public static void setNguoiDungHienTai(NguoiDung nguoiDung) {
        nguoiDungHienTai = nguoiDung;
    }

    /**
     * Kiểm tra đã đăng nhập chưa
     * 
     * @return true nếu đã đăng nhập
     */
    public static boolean daDangNhap() {
        return nguoiDungHienTai != null;
    }

    /**
     * Đăng xuất
     */
    public static void dangXuat() {
        nguoiDungHienTai = null;
    }

    /**
     * Kiểm tra quyền Admin
     * 
     * @return true nếu là Admin
     */
    public static boolean isAdmin() {
        return nguoiDungHienTai != null && nguoiDungHienTai.isAdmin();
    }

    /**
     * Kiểm tra quyền Nhân viên
     * 
     * @return true nếu là Nhân viên
     */
    public static boolean isNhanVien() {
        return nguoiDungHienTai != null && nguoiDungHienTai.isNhanVien();
    }

    /**
     * Kiểm tra quyền Khách hàng
     * 
     * @return true nếu là Khách hàng
     */
    public static boolean isKhachHang() {
        return nguoiDungHienTai != null && nguoiDungHienTai.isKhachHang();
    }

    /**
     * Kiểm tra quyền Admin hoặc Nhân viên
     * 
     * @return true nếu là Admin hoặc Nhân viên
     */
    public static boolean isAdminOrNhanVien() {
        return isAdmin() || isNhanVien();
    }
}
