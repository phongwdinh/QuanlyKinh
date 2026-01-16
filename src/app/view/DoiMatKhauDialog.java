package app.view;

import app.dao.NguoiDungDAO;
import app.model.NguoiDung;
import app.utils.Session;
import javax.swing.*;
import java.awt.*;

/**
 * Dialog đổi mật khẩu
 * 
 * @author admin
 */
public class DoiMatKhauDialog extends javax.swing.JDialog {

    private NguoiDungDAO nguoiDungDAO;
    private NguoiDung nguoiDungHienTai;

    public DoiMatKhauDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(parent);

        nguoiDungDAO = new NguoiDungDAO();
        nguoiDungHienTai = Session.getNguoiDungHienTai();
    }

    private void initComponents() {
        setTitle("Đổi Mật Khẩu");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(41, 128, 185));
        headerPanel.setPreferredSize(new Dimension(400, 60));

        JLabel lblTitle = new JLabel("ĐỔI MẬT KHẨU");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setForeground(Color.WHITE);
        headerPanel.add(lblTitle);

        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 5, 8, 5);

        // Mật khẩu hiện tại
        JLabel lblMatKhauCu = new JLabel("Mật khẩu hiện tại:");
        lblMatKhauCu.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(lblMatKhauCu, gbc);

        txtMatKhauCu = new JPasswordField(20);
        txtMatKhauCu.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 0;
        formPanel.add(txtMatKhauCu, gbc);

        // Mật khẩu mới
        JLabel lblMatKhauMoi = new JLabel("Mật khẩu mới:");
        lblMatKhauMoi.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(lblMatKhauMoi, gbc);

        txtMatKhauMoi = new JPasswordField(20);
        txtMatKhauMoi.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 1;
        formPanel.add(txtMatKhauMoi, gbc);

        // Xác nhận mật khẩu mới
        JLabel lblXacNhan = new JLabel("Xác nhận mật khẩu:");
        lblXacNhan.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(lblXacNhan, gbc);

        txtXacNhanMatKhau = new JPasswordField(20);
        txtXacNhanMatKhau.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 2;
        formPanel.add(txtXacNhanMatKhau, gbc);

        // Checkbox hiện mật khẩu
        chkHienMatKhau = new JCheckBox("Hiện mật khẩu");
        chkHienMatKhau.setBackground(Color.WHITE);
        chkHienMatKhau.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        chkHienMatKhau.addActionListener(e -> {
            char echoChar = chkHienMatKhau.isSelected() ? (char) 0 : '•';
            txtMatKhauCu.setEchoChar(echoChar);
            txtMatKhauMoi.setEchoChar(echoChar);
            txtXacNhanMatKhau.setEchoChar(echoChar);
        });
        gbc.gridx = 1;
        gbc.gridy = 3;
        formPanel.add(chkHienMatKhau, gbc);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(Color.WHITE);

        btnDoiMatKhau = new JButton("Đổi Mật Khẩu");
        btnDoiMatKhau.setBackground(new Color(46, 204, 113));
        btnDoiMatKhau.setForeground(Color.WHITE);
        btnDoiMatKhau.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnDoiMatKhau.setPreferredSize(new Dimension(140, 40));
        btnDoiMatKhau.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDoiMatKhau.addActionListener(e -> doiMatKhau());
        buttonPanel.add(btnDoiMatKhau);

        btnHuy = new JButton("Hủy");
        btnHuy.setBackground(new Color(149, 165, 166));
        btnHuy.setForeground(Color.WHITE);
        btnHuy.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnHuy.setPreferredSize(new Dimension(100, 40));
        btnHuy.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnHuy.addActionListener(e -> dispose());
        buttonPanel.add(btnHuy);

        // Main Layout
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(headerPanel, BorderLayout.NORTH);
        getContentPane().add(formPanel, BorderLayout.CENTER);
        getContentPane().add(buttonPanel, BorderLayout.SOUTH);

        pack();
    }

    private void doiMatKhau() {
        String matKhauCu = new String(txtMatKhauCu.getPassword());
        String matKhauMoi = new String(txtMatKhauMoi.getPassword());
        String xacNhanMatKhau = new String(txtXacNhanMatKhau.getPassword());

        // Validate
        if (matKhauCu.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mật khẩu hiện tại!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtMatKhauCu.requestFocus();
            return;
        }

        if (matKhauMoi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mật khẩu mới!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtMatKhauMoi.requestFocus();
            return;
        }

        if (matKhauMoi.length() < 6) {
            JOptionPane.showMessageDialog(this, "Mật khẩu mới phải có ít nhất 6 ký tự!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtMatKhauMoi.requestFocus();
            return;
        }

        if (!matKhauMoi.equals(xacNhanMatKhau)) {
            JOptionPane.showMessageDialog(this, "Xác nhận mật khẩu không khớp!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtXacNhanMatKhau.requestFocus();
            return;
        }

        // Kiểm tra mật khẩu cũ
        if (!matKhauCu.equals(nguoiDungHienTai.getMatKhau())) {
            JOptionPane.showMessageDialog(this, "Mật khẩu hiện tại không đúng!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtMatKhauCu.requestFocus();
            return;
        }

        // Kiểm tra mật khẩu mới không trùng mật khẩu cũ
        if (matKhauMoi.equals(matKhauCu)) {
            JOptionPane.showMessageDialog(this, "Mật khẩu mới không được trùng với mật khẩu hiện tại!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtMatKhauMoi.requestFocus();
            return;
        }

        // Thực hiện đổi mật khẩu
        if (nguoiDungDAO.doiMatKhau(nguoiDungHienTai.getMaNguoiDung(), matKhauMoi)) {
            // Cập nhật lại session
            nguoiDungHienTai.setMatKhau(matKhauMoi);
            Session.setNguoiDungHienTai(nguoiDungHienTai);

            JOptionPane.showMessageDialog(this, "Đổi mật khẩu thành công!",
                    "Thành công", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Đổi mật khẩu thất bại! Vui lòng thử lại.",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Components
    private JPasswordField txtMatKhauCu;
    private JPasswordField txtMatKhauMoi;
    private JPasswordField txtXacNhanMatKhau;
    private JCheckBox chkHienMatKhau;
    private JButton btnDoiMatKhau;
    private JButton btnHuy;
}
