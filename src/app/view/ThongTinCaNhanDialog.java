package app.view;

import app.dao.NguoiDungDAO;
import app.model.NguoiDung;
import app.utils.Session;
import app.utils.Validator;
import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;

/**
 * Dialog thông tin cá nhân
 * 
 * @author admin
 */
public class ThongTinCaNhanDialog extends javax.swing.JDialog {

    private NguoiDungDAO nguoiDungDAO;
    private NguoiDung nguoiDungHienTai;

    public ThongTinCaNhanDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(parent);

        nguoiDungDAO = new NguoiDungDAO();
        nguoiDungHienTai = Session.getNguoiDungHienTai();

        loadThongTin();
    }

    private void initComponents() {
        setTitle("Thông Tin Cá Nhân");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(41, 128, 185));
        headerPanel.setPreferredSize(new Dimension(500, 60));

        JLabel lblTitle = new JLabel("THÔNG TIN CÁ NHÂN");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setForeground(Color.WHITE);
        headerPanel.add(lblTitle);

        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(15, 25, 15, 25),
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(new Color(41, 128, 185)),
                        "Thông tin tài khoản",
                        javax.swing.border.TitledBorder.LEFT,
                        javax.swing.border.TitledBorder.TOP,
                        new Font("Segoe UI", Font.BOLD, 13),
                        new Color(41, 128, 185))));
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // Tên đăng nhập (chỉ hiển thị, không sửa được)
        JLabel lblTenDangNhap = new JLabel("Tên đăng nhập:");
        lblTenDangNhap.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        formPanel.add(lblTenDangNhap, gbc);

        txtTenDangNhap = new JTextField(20);
        txtTenDangNhap.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtTenDangNhap.setEditable(false);
        txtTenDangNhap.setBackground(new Color(245, 245, 245));
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.7;
        formPanel.add(txtTenDangNhap, gbc);

        // Họ và tên
        JLabel lblHoTen = new JLabel("Họ và tên: *");
        lblHoTen.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(lblHoTen, gbc);

        txtHoTen = new JTextField(20);
        txtHoTen.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 1;
        formPanel.add(txtHoTen, gbc);

        // Email
        JLabel lblEmail = new JLabel("Email: *");
        lblEmail.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(lblEmail, gbc);

        txtEmail = new JTextField(20);
        txtEmail.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 2;
        formPanel.add(txtEmail, gbc);

        // Số điện thoại
        JLabel lblSoDienThoai = new JLabel("Số điện thoại: *");
        lblSoDienThoai.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(lblSoDienThoai, gbc);

        txtSoDienThoai = new JTextField(20);
        txtSoDienThoai.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 3;
        formPanel.add(txtSoDienThoai, gbc);

        // Địa chỉ
        JLabel lblDiaChi = new JLabel("Địa chỉ:");
        lblDiaChi.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(lblDiaChi, gbc);

        txtDiaChi = new JTextField(20);
        txtDiaChi.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 4;
        formPanel.add(txtDiaChi, gbc);

        // Vai trò (chỉ hiển thị)
        JLabel lblVaiTro = new JLabel("Vai trò:");
        lblVaiTro.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 5;
        formPanel.add(lblVaiTro, gbc);

        txtVaiTro = new JTextField(20);
        txtVaiTro.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtVaiTro.setEditable(false);
        txtVaiTro.setBackground(new Color(245, 245, 245));
        gbc.gridx = 1;
        gbc.gridy = 5;
        formPanel.add(txtVaiTro, gbc);

        // Ngày tạo (chỉ hiển thị)
        JLabel lblNgayTao = new JLabel("Ngày tạo:");
        lblNgayTao.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 6;
        formPanel.add(lblNgayTao, gbc);

        txtNgayTao = new JTextField(20);
        txtNgayTao.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtNgayTao.setEditable(false);
        txtNgayTao.setBackground(new Color(245, 245, 245));
        gbc.gridx = 1;
        gbc.gridy = 6;
        formPanel.add(txtNgayTao, gbc);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(Color.WHITE);

        btnCapNhat = new JButton("Cập Nhật");
        btnCapNhat.setBackground(new Color(46, 204, 113));
        btnCapNhat.setForeground(Color.WHITE);
        btnCapNhat.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCapNhat.setPreferredSize(new Dimension(120, 40));
        btnCapNhat.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCapNhat.addActionListener(e -> capNhatThongTin());
        buttonPanel.add(btnCapNhat);

        btnDoiMatKhau = new JButton("Đổi Mật Khẩu");
        btnDoiMatKhau.setBackground(new Color(52, 152, 219));
        btnDoiMatKhau.setForeground(Color.WHITE);
        btnDoiMatKhau.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnDoiMatKhau.setPreferredSize(new Dimension(140, 40));
        btnDoiMatKhau.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDoiMatKhau.addActionListener(e -> {
            DoiMatKhauDialog dialog = new DoiMatKhauDialog((Frame) getParent(), true);
            dialog.setVisible(true);
        });
        buttonPanel.add(btnDoiMatKhau);

        btnDong = new JButton("Đóng");
        btnDong.setBackground(new Color(149, 165, 166));
        btnDong.setForeground(Color.WHITE);
        btnDong.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnDong.setPreferredSize(new Dimension(100, 40));
        btnDong.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDong.addActionListener(e -> dispose());
        buttonPanel.add(btnDong);

        // Main Layout
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(headerPanel, BorderLayout.NORTH);
        getContentPane().add(formPanel, BorderLayout.CENTER);
        getContentPane().add(buttonPanel, BorderLayout.SOUTH);

        pack();
    }

    private void loadThongTin() {
        if (nguoiDungHienTai != null) {
            txtTenDangNhap.setText(nguoiDungHienTai.getTenDangNhap());
            txtHoTen.setText(nguoiDungHienTai.getHoTen());
            txtEmail.setText(nguoiDungHienTai.getEmail());
            txtSoDienThoai.setText(nguoiDungHienTai.getSoDienThoai());
            txtDiaChi.setText(nguoiDungHienTai.getDiaChi() != null ? nguoiDungHienTai.getDiaChi() : "");
            txtVaiTro.setText(getVaiTroText(nguoiDungHienTai.getVaiTro()));

            if (nguoiDungHienTai.getNgayTao() != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                txtNgayTao.setText(sdf.format(nguoiDungHienTai.getNgayTao()));
            }
        }
    }

    private String getVaiTroText(String vaiTro) {
        switch (vaiTro) {
            case "ADMIN":
                return "Quản trị viên";
            case "NHANVIEN":
                return "Nhân viên";
            case "KHACHHANG":
                return "Khách hàng";
            default:
                return vaiTro;
        }
    }

    private void capNhatThongTin() {
        String hoTen = txtHoTen.getText().trim();
        String email = txtEmail.getText().trim();
        String soDienThoai = txtSoDienThoai.getText().trim();
        String diaChi = txtDiaChi.getText().trim();

        // Validate
        if (hoTen.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập họ và tên!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtHoTen.requestFocus();
            return;
        }

        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập email!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtEmail.requestFocus();
            return;
        }

        if (!Validator.isValidEmail(email)) {
            JOptionPane.showMessageDialog(this, "Email không đúng định dạng!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtEmail.requestFocus();
            return;
        }

        if (soDienThoai.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số điện thoại!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtSoDienThoai.requestFocus();
            return;
        }

        if (!Validator.isValidPhone(soDienThoai)) {
            JOptionPane.showMessageDialog(this, "Số điện thoại không đúng định dạng!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtSoDienThoai.requestFocus();
            return;
        }

        // Kiểm tra email có bị trùng không (trừ chính mình)
        NguoiDung existingUser = nguoiDungDAO.layNguoiDungTheoMa(nguoiDungHienTai.getMaNguoiDung());
        if (!email.equals(existingUser.getEmail()) && nguoiDungDAO.kiemTraEmail(email)) {
            JOptionPane.showMessageDialog(this, "Email này đã được sử dụng bởi tài khoản khác!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtEmail.requestFocus();
            return;
        }

        // Cập nhật thông tin
        nguoiDungHienTai.setHoTen(hoTen);
        nguoiDungHienTai.setEmail(email);
        nguoiDungHienTai.setSoDienThoai(soDienThoai);
        nguoiDungHienTai.setDiaChi(diaChi);

        if (nguoiDungDAO.capNhatNguoiDung(nguoiDungHienTai)) {
            // Cập nhật lại session
            Session.setNguoiDungHienTai(nguoiDungHienTai);

            JOptionPane.showMessageDialog(this, "Cập nhật thông tin thành công!",
                    "Thành công", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Cập nhật thông tin thất bại! Vui lòng thử lại.",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Components
    private JTextField txtTenDangNhap;
    private JTextField txtHoTen;
    private JTextField txtEmail;
    private JTextField txtSoDienThoai;
    private JTextField txtDiaChi;
    private JTextField txtVaiTro;
    private JTextField txtNgayTao;
    private JButton btnCapNhat;
    private JButton btnDoiMatKhau;
    private JButton btnDong;
}
