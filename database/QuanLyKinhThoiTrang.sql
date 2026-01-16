-- =============================================
-- Database: QuanLyKinhThoiTrang
-- Mô tả: Script tạo database cho hệ thống quản lý kính thời trang
-- =============================================

-- Tạo database
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'QuanLyKinhThoiTrang')
BEGIN
    CREATE DATABASE QuanLyKinhThoiTrang;
END
GO

USE QuanLyKinhThoiTrang;
GO

-- =============================================
-- Bảng NguoiDung (Người dùng)
-- =============================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'NguoiDung')
BEGIN
    CREATE TABLE NguoiDung (
        MaNguoiDung INT IDENTITY(1,1) PRIMARY KEY,
        TenDangNhap NVARCHAR(50) NOT NULL UNIQUE,
        MatKhau NVARCHAR(255) NOT NULL,
        HoTen NVARCHAR(100) NOT NULL,
        Email NVARCHAR(100) UNIQUE,
        SoDienThoai NVARCHAR(15),
        DiaChi NVARCHAR(255),
        VaiTro NVARCHAR(20) NOT NULL DEFAULT 'KHACHHANG', -- ADMIN, NHANVIEN, KHACHHANG
        NgayTao DATETIME DEFAULT GETDATE(),
        TrangThai BIT DEFAULT 1
    );
END
GO

-- =============================================
-- Bảng NhaCungCap (Nhà cung cấp)
-- =============================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'NhaCungCap')
BEGIN
    CREATE TABLE NhaCungCap (
        MaNhaCungCap INT IDENTITY(1,1) PRIMARY KEY,
        TenNhaCungCap NVARCHAR(100) NOT NULL,
        DiaChi NVARCHAR(255),
        SoDienThoai NVARCHAR(15),
        Email NVARCHAR(100),
        MoTa NVARCHAR(500),
        NgayTao DATETIME DEFAULT GETDATE(),
        TrangThai BIT DEFAULT 1
    );
END
GO

-- =============================================
-- Bảng DanhMuc (Danh mục sản phẩm)
-- =============================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'DanhMuc')
BEGIN
    CREATE TABLE DanhMuc (
        MaDanhMuc INT IDENTITY(1,1) PRIMARY KEY,
        TenDanhMuc NVARCHAR(100) NOT NULL,
        MoTa NVARCHAR(500),
        TrangThai BIT DEFAULT 1
    );
END
GO

-- =============================================
-- Bảng ThuongHieu (Thương hiệu)
-- =============================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'ThuongHieu')
BEGIN
    CREATE TABLE ThuongHieu (
        MaThuongHieu INT IDENTITY(1,1) PRIMARY KEY,
        TenThuongHieu NVARCHAR(100) NOT NULL,
        MoTa NVARCHAR(500),
        TrangThai BIT DEFAULT 1
    );
END
GO

-- =============================================
-- Bảng SanPham (Sản phẩm kính)
-- =============================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'SanPham')
BEGIN
    CREATE TABLE SanPham (
        MaSanPham INT IDENTITY(1,1) PRIMARY KEY,
        TenSanPham NVARCHAR(200) NOT NULL,
        MaDanhMuc INT FOREIGN KEY REFERENCES DanhMuc(MaDanhMuc),
        MaThuongHieu INT FOREIGN KEY REFERENCES ThuongHieu(MaThuongHieu),
        MaNhaCungCap INT FOREIGN KEY REFERENCES NhaCungCap(MaNhaCungCap),
        GiaNhap DECIMAL(18,2) NOT NULL,
        GiaBan DECIMAL(18,2) NOT NULL,
        SoLuongTon INT DEFAULT 0,
        MauSac NVARCHAR(50),
        ChatLieu NVARCHAR(100),
        KichThuoc NVARCHAR(50),
        KieuDang NVARCHAR(100),
        MoTa NVARCHAR(1000),
        HinhAnh NVARCHAR(255),
        HuongDanBaoQuan NVARCHAR(500),
        NgayTao DATETIME DEFAULT GETDATE(),
        TrangThai BIT DEFAULT 1
    );
END
GO

-- =============================================
-- Bảng DotGiamGia (Đợt giảm giá)
-- =============================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'DotGiamGia')
BEGIN
    CREATE TABLE DotGiamGia (
        MaDotGiamGia INT IDENTITY(1,1) PRIMARY KEY,
        TenDotGiamGia NVARCHAR(100) NOT NULL,
        MoTa NVARCHAR(500),
        PhanTramGiam DECIMAL(5,2) NOT NULL,
        NgayBatDau DATETIME NOT NULL,
        NgayKetThuc DATETIME NOT NULL,
        TrangThai BIT DEFAULT 1
    );
END
GO

-- =============================================
-- Bảng SanPham_DotGiamGia (Liên kết sản phẩm với đợt giảm giá)
-- =============================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'SanPham_DotGiamGia')
BEGIN
    CREATE TABLE SanPham_DotGiamGia (
        MaSanPham INT FOREIGN KEY REFERENCES SanPham(MaSanPham),
        MaDotGiamGia INT FOREIGN KEY REFERENCES DotGiamGia(MaDotGiamGia),
        PRIMARY KEY (MaSanPham, MaDotGiamGia)
    );
END
GO

-- =============================================
-- Bảng PhieuGiamGia (Phiếu giảm giá/Coupon)
-- =============================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'PhieuGiamGia')
BEGIN
    CREATE TABLE PhieuGiamGia (
        MaPhieu INT IDENTITY(1,1) PRIMARY KEY,
        MaCode NVARCHAR(50) NOT NULL UNIQUE,
        TenPhieu NVARCHAR(200) NOT NULL,
        LoaiGiam INT NOT NULL DEFAULT 0, -- 0: Giảm theo %, 1: Giảm theo số tiền
        GiaTriGiam DECIMAL(18,2) NOT NULL,
        GiaTriToiThieu DECIMAL(18,2) DEFAULT 0, -- Giá trị đơn hàng tối thiểu
        GiamToiDa DECIMAL(18,2) NULL, -- Giảm tối đa (cho loại %)
        SoLuong INT NOT NULL DEFAULT 1, -- Số lượt sử dụng tối đa
        SoLuongDaSuDung INT NOT NULL DEFAULT 0,
        NgayBatDau DATETIME NOT NULL,
        NgayKetThuc DATETIME NOT NULL,
        MoTa NVARCHAR(500) NULL,
        NgayTao DATETIME DEFAULT GETDATE(),
        TrangThai BIT DEFAULT 1
    );
END
GO

-- =============================================
-- Bảng DonHang (Đơn hàng)
-- =============================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'DonHang')
BEGIN
    CREATE TABLE DonHang (
        MaDonHang INT IDENTITY(1,1) PRIMARY KEY,
        MaKhachHang INT FOREIGN KEY REFERENCES NguoiDung(MaNguoiDung),
        MaNhanVien INT FOREIGN KEY REFERENCES NguoiDung(MaNguoiDung),
        MaPhieu INT FOREIGN KEY REFERENCES PhieuGiamGia(MaPhieu),
        NgayDatHang DATETIME DEFAULT GETDATE(),
        TongTien DECIMAL(18,2) NOT NULL,
        GiamGia DECIMAL(18,2) DEFAULT 0,
        ThanhTien DECIMAL(18,2) NOT NULL,
        PhuongThucThanhToan NVARCHAR(50), -- TIENMAT, THE, VIEN, COD
        TrangThaiThanhToan NVARCHAR(50) DEFAULT N'Chưa thanh toán',
        TrangThaiDonHang NVARCHAR(50) DEFAULT N'Chờ xử lý', -- Chờ xử lý, Đang giao, Đã giao, Đã hủy
        DiaChiGiaoHang NVARCHAR(255),
        GhiChu NVARCHAR(500)
    );
END
GO

-- =============================================
-- Bảng ChiTietDonHang (Chi tiết đơn hàng)
-- =============================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'ChiTietDonHang')
BEGIN
    CREATE TABLE ChiTietDonHang (
        MaChiTiet INT IDENTITY(1,1) PRIMARY KEY,
        MaDonHang INT FOREIGN KEY REFERENCES DonHang(MaDonHang),
        MaSanPham INT FOREIGN KEY REFERENCES SanPham(MaSanPham),
        SoLuong INT NOT NULL,
        DonGia DECIMAL(18,2) NOT NULL,
        GiamGia DECIMAL(18,2) DEFAULT 0,
        ThanhTien DECIMAL(18,2) NOT NULL
    );
END
GO

-- =============================================
-- Bảng SanPhamYeuThich (Sản phẩm yêu thích)
-- =============================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'SanPhamYeuThich')
BEGIN
    CREATE TABLE SanPhamYeuThich (
        MaKhachHang INT FOREIGN KEY REFERENCES NguoiDung(MaNguoiDung),
        MaSanPham INT FOREIGN KEY REFERENCES SanPham(MaSanPham),
        NgayThem DATETIME DEFAULT GETDATE(),
        PRIMARY KEY (MaKhachHang, MaSanPham)
    );
END
GO

-- =============================================
-- Bảng ThongBao (Thông báo)
-- =============================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'ThongBao')
BEGIN
    CREATE TABLE ThongBao (
        MaThongBao INT IDENTITY(1,1) PRIMARY KEY,
        MaNguoiDung INT FOREIGN KEY REFERENCES NguoiDung(MaNguoiDung),
        TieuDe NVARCHAR(200) NOT NULL,
        NoiDung NVARCHAR(1000),
        LoaiThongBao NVARCHAR(50), -- KHUYENMAI, DONHANG, HETHONG
        DaDoc BIT DEFAULT 0,
        NgayTao DATETIME DEFAULT GETDATE()
    );
END
GO

-- =============================================
-- Thêm dữ liệu mẫu
-- =============================================

-- Thêm tài khoản Admin mặc định
IF NOT EXISTS (SELECT * FROM NguoiDung WHERE TenDangNhap = 'admin')
BEGIN
    INSERT INTO NguoiDung (TenDangNhap, MatKhau, HoTen, Email, SoDienThoai, DiaChi, VaiTro)
    VALUES ('admin', '123456', N'Quản trị viên', 'admin@gmail.com', '0901234567', N'TP. Hồ Chí Minh', 'ADMIN');
END
GO

-- Thêm tài khoản Nhân viên mẫu
IF NOT EXISTS (SELECT * FROM NguoiDung WHERE TenDangNhap = 'nhanvien1')
BEGIN
    INSERT INTO NguoiDung (TenDangNhap, MatKhau, HoTen, Email, SoDienThoai, DiaChi, VaiTro)
    VALUES ('nhanvien1', '123456', N'Nguyễn Văn A', 'nhanvien1@gmail.com', '0912345678', N'Quận 1, TP.HCM', 'NHANVIEN');
END
GO

-- Thêm tài khoản Khách hàng mẫu
IF NOT EXISTS (SELECT * FROM NguoiDung WHERE TenDangNhap = 'khachhang1')
BEGIN
    INSERT INTO NguoiDung (TenDangNhap, MatKhau, HoTen, Email, SoDienThoai, DiaChi, VaiTro)
    VALUES ('khachhang1', '123456', N'Trần Thị B', 'khachhang1@gmail.com', '0923456789', N'Quận 3, TP.HCM', 'KHACHHANG');
END
GO

-- Thêm danh mục mẫu
INSERT INTO DanhMuc (TenDanhMuc, MoTa) VALUES 
(N'Kính mát', N'Các loại kính mát thời trang'),
(N'Kính cận', N'Các loại gọng kính cận'),
(N'Kính râm', N'Các loại kính râm cao cấp'),
(N'Kính thể thao', N'Kính dành cho hoạt động thể thao');
GO

-- Thêm thương hiệu mẫu
INSERT INTO ThuongHieu (TenThuongHieu, MoTa) VALUES
(N'Ray-Ban', N'Thương hiệu kính mắt nổi tiếng của Mỹ'),
(N'Oakley', N'Thương hiệu kính thể thao cao cấp'),
(N'Gucci', N'Thương hiệu thời trang cao cấp Ý'),
(N'Prada', N'Thương hiệu thời trang luxury');
GO

-- Thêm nhà cung cấp mẫu
INSERT INTO NhaCungCap (TenNhaCungCap, DiaChi, SoDienThoai, Email, MoTa) VALUES
(N'Công ty TNHH Kính Mắt Việt', N'123 Nguyễn Huệ, Q.1, TP.HCM', '0281234567', 'kinhmaviet@gmail.com', N'Nhà cung cấp kính mắt lớn nhất miền Nam'),
(N'Optical Center', N'456 Lê Lợi, Q.1, TP.HCM', '0282345678', 'opticalcenter@gmail.com', N'Chuyên kính mắt cao cấp nhập khẩu');
GO

PRINT N'Database QuanLyKinhThoiTrang đã được tạo thành công!';
PRINT N'Tài khoản mặc định:';
PRINT N'  - Admin: admin / 123456';
PRINT N'  - Nhân viên: nhanvien1 / 123456';
PRINT N'  - Khách hàng: khachhang1 / 123456';
GO
