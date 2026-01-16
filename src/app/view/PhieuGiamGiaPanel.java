package app.view;

import app.dao.PhieuGiamGiaDAO;
import app.model.PhieuGiamGia;
import app.utils.Session;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * Form Quan ly Phieu Giam Gia (Coupon)
 * 
 * @author admin
 */
public class PhieuGiamGiaPanel extends javax.swing.JInternalFrame {

    private PhieuGiamGiaDAO phieuGiamGiaDAO;
    private DefaultTableModel tableModel;
    private int selectedId = -1;
    private DecimalFormat priceFormat = new DecimalFormat("#,###");
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

    public PhieuGiamGiaPanel() {
        initComponents();
        phieuGiamGiaDAO = new PhieuGiamGiaDAO();

        setupTable();
        loadData();
        setupPermissions();
        setupNumberOnlyFields();

        // Mac dinh ngay bat dau va ket thuc
        spnNgayBatDau.setValue(new Date());
        // Ket thuc sau 30 ngay
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.add(java.util.Calendar.DAY_OF_MONTH, 30);
        spnNgayKetThuc.setValue(cal.getTime());
    }

    private void setupTable() {
        tableModel = new DefaultTableModel(
                new Object[] { "Mã", "Mã Code", "Tên Phiếu", "Loại", "Giá Trị", "Đã Dùng/Tổng", "Thời Gian",
                        "Trạng Thái" },
                0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblPhieuGiamGia.setModel(tableModel);
        tblPhieuGiamGia.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblPhieuGiamGia.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = tblPhieuGiamGia.getSelectedRow();
                if (row >= 0) {
                    displaySelectedRow(row);
                }
            }
        });
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<PhieuGiamGia> list = phieuGiamGiaDAO.layTatCaPhieuGiamGia();
        for (PhieuGiamGia p : list) {
            String loai = p.getLoaiGiam() == 0 ? "Giam %" : "Giam tien";
            String giaTri = p.getLoaiGiam() == 0 ? p.getGiaTriGiam().intValue() + "%"
                    : priceFormat.format(p.getGiaTriGiam().longValue()) + " VND";
            String daDung = p.getSoLuongDaSuDung() + "/" + p.getSoLuong();
            String thoiGian = dateFormat.format(p.getNgayBatDau()) + " - " + dateFormat.format(p.getNgayKetThuc());

            String trangThai;
            if (!p.isTrangThai()) {
                trangThai = "Ngung";
            } else if (p.conHieuLuc() && p.conSoLuong()) {
                trangThai = "Con hieu luc";
            } else if (!p.conSoLuong()) {
                trangThai = "Het luot";
            } else {
                trangThai = "Het han";
            }

            tableModel.addRow(new Object[] {
                    p.getMaPhieu(),
                    p.getMaCode(),
                    p.getTenPhieu(),
                    loai,
                    giaTri,
                    daDung,
                    thoiGian,
                    trangThai
            });
        }
    }

    private void displaySelectedRow(int row) {
        selectedId = (int) tableModel.getValueAt(row, 0);
        PhieuGiamGia p = phieuGiamGiaDAO.layTheoMa(selectedId);
        if (p != null) {
            txtMaCode.setText(p.getMaCode());
            txtTenPhieu.setText(p.getTenPhieu());
            cboLoaiGiam.setSelectedIndex(p.getLoaiGiam());
            txtGiaTriGiam.setText(String.valueOf(p.getGiaTriGiam().longValue()));
            txtGiaTriToiThieu
                    .setText(p.getGiaTriToiThieu() != null ? String.valueOf(p.getGiaTriToiThieu().longValue()) : "0");
            txtGiamToiDa.setText(p.getGiamToiDa() != null ? String.valueOf(p.getGiamToiDa().longValue()) : "");
            txtSoLuong.setText(String.valueOf(p.getSoLuong()));
            spnNgayBatDau.setValue(new Date(p.getNgayBatDau().getTime()));
            spnNgayKetThuc.setValue(new Date(p.getNgayKetThuc().getTime()));
            txtMoTa.setText(p.getMoTa() != null ? p.getMoTa() : "");
            chkTrangThai.setSelected(p.isTrangThai());
        }
    }

    private void clearForm() {
        selectedId = -1;
        txtMaCode.setText("");
        txtTenPhieu.setText("");
        cboLoaiGiam.setSelectedIndex(0);
        txtGiaTriGiam.setText("");
        txtGiaTriToiThieu.setText("0");
        txtGiamToiDa.setText("");
        txtSoLuong.setText("");
        txtMoTa.setText("");
        chkTrangThai.setSelected(true);
        spnNgayBatDau.setValue(new Date());
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.add(java.util.Calendar.DAY_OF_MONTH, 30);
        spnNgayKetThuc.setValue(cal.getTime());
        tblPhieuGiamGia.clearSelection();
    }

    private void setupPermissions() {
        boolean canEdit = !Session.isKhachHang();
        btnThem.setEnabled(canEdit);
        btnSua.setEnabled(canEdit);
        btnXoa.setEnabled(canEdit);
    }

    private void setupNumberOnlyFields() {
        DocumentFilter numberFilter = new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)
                    throws BadLocationException {
                if (string.matches("[0-9]*")) {
                    super.insertString(fb, offset, string, attr);
                }
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                    throws BadLocationException {
                if (text.matches("[0-9]*")) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }
        };

        ((AbstractDocument) txtGiaTriGiam.getDocument()).setDocumentFilter(numberFilter);
        ((AbstractDocument) txtGiaTriToiThieu.getDocument()).setDocumentFilter(numberFilter);
        ((AbstractDocument) txtGiamToiDa.getDocument()).setDocumentFilter(numberFilter);
        ((AbstractDocument) txtSoLuong.getDocument()).setDocumentFilter(numberFilter);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtMaCode = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtTenPhieu = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        cboLoaiGiam = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        txtGiaTriGiam = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtGiaTriToiThieu = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtGiamToiDa = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtSoLuong = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        spnNgayBatDau = new javax.swing.JSpinner();
        jLabel10 = new javax.swing.JLabel();
        spnNgayKetThuc = new javax.swing.JSpinner();
        jLabel11 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtMoTa = new javax.swing.JTextArea();
        chkTrangThai = new javax.swing.JCheckBox();
        jPanel3 = new javax.swing.JPanel();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnTimKiem = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPhieuGiamGia = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Quản Lý Phiếu Giảm Giá");

        jPanel1.setBackground(new java.awt.Color(153, 0, 153));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24));
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("QUẢN LÝ PHIẾU GIẢM GIÁ");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        jPanel1Layout.setVerticalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE));

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Thông Tin Phiếu Giảm Giá"));

        jLabel2.setText("Mã Code:");
        jLabel3.setText("Tên Phiếu:");
        jLabel4.setText("Loại Giảm:");
        jLabel5.setText("Giá Trị Giảm:");
        jLabel6.setText("Đơn Tối Thiểu:");
        jLabel7.setText("Giảm Tối Đa:");
        jLabel8.setText("Số Lượng:");
        jLabel9.setText("Ngày Bắt Đầu:");
        jLabel10.setText("Ngày Kết Thúc:");
        jLabel11.setText("Mô Tả:");

        cboLoaiGiam
                .setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Giảm theo %", "Giảm theo số tiền" }));

        spnNgayBatDau.setModel(new javax.swing.SpinnerDateModel());
        spnNgayBatDau.setEditor(new javax.swing.JSpinner.DateEditor(spnNgayBatDau, "dd/MM/yyyy"));

        spnNgayKetThuc.setModel(new javax.swing.SpinnerDateModel());
        spnNgayKetThuc.setEditor(new javax.swing.JSpinner.DateEditor(spnNgayKetThuc, "dd/MM/yyyy"));

        txtMoTa.setColumns(20);
        txtMoTa.setRows(2);
        jScrollPane2.setViewportView(txtMoTa);

        chkTrangThai.setText("Hoạt Động");
        chkTrangThai.setSelected(true);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
                jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel2)
                                        .addComponent(jLabel4)
                                        .addComponent(jLabel9))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel2Layout
                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtMaCode, javax.swing.GroupLayout.DEFAULT_SIZE, 120,
                                                Short.MAX_VALUE)
                                        .addComponent(cboLoaiGiam, 0, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                Short.MAX_VALUE)
                                        .addComponent(spnNgayBatDau))
                                .addGap(20, 20, 20)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel3)
                                        .addComponent(jLabel5)
                                        .addComponent(jLabel10))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel2Layout
                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtTenPhieu, javax.swing.GroupLayout.DEFAULT_SIZE, 150,
                                                Short.MAX_VALUE)
                                        .addComponent(txtGiaTriGiam)
                                        .addComponent(spnNgayKetThuc))
                                .addGap(20, 20, 20)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel6)
                                        .addComponent(jLabel7)
                                        .addComponent(jLabel11))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel2Layout
                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtGiaTriToiThieu, javax.swing.GroupLayout.DEFAULT_SIZE, 120,
                                                Short.MAX_VALUE)
                                        .addComponent(txtGiamToiDa)
                                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 200,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(20, 20, 20)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel8)
                                        .addComponent(chkTrangThai))
                                .addGap(18, 18, 18)
                                .addComponent(txtSoLuong, javax.swing.GroupLayout.PREFERRED_SIZE, 80,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(50, Short.MAX_VALUE)));
        jPanel2Layout.setVerticalGroup(
                jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel2)
                                        .addComponent(txtMaCode, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel3)
                                        .addComponent(txtTenPhieu, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel6)
                                        .addComponent(txtGiaTriToiThieu, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel8)
                                        .addComponent(txtSoLuong, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel4)
                                        .addComponent(cboLoaiGiam, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel5)
                                        .addComponent(txtGiaTriGiam, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel7)
                                        .addComponent(txtGiamToiDa, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(chkTrangThai))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel2Layout
                                                .createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(jLabel9)
                                                .addComponent(spnNgayBatDau, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel10)
                                                .addComponent(spnNgayKetThuc, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel11))
                                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 50,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(12, Short.MAX_VALUE)));

        btnThem.setBackground(new java.awt.Color(0, 153, 51));
        btnThem.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btnThem.setForeground(new java.awt.Color(255, 255, 255));
        btnThem.setText("Thêm Mới");
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });

        btnSua.setBackground(new java.awt.Color(0, 102, 204));
        btnSua.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btnSua.setForeground(new java.awt.Color(255, 255, 255));
        btnSua.setText("Cập Nhật");
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });

        btnXoa.setBackground(new java.awt.Color(204, 0, 0));
        btnXoa.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btnXoa.setForeground(new java.awt.Color(255, 255, 255));
        btnXoa.setText("Xóa");
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });

        btnLamMoi.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btnLamMoi.setText("Làm Mới");
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
                jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 100,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 100,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 100,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 100,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
        jPanel3Layout.setVerticalGroup(
                jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(btnThem)
                                        .addComponent(btnSua)
                                        .addComponent(btnXoa)
                                        .addComponent(btnLamMoi))
                                .addContainerGap(11, Short.MAX_VALUE)));

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder("Tìm Kiếm"));

        jLabel12.setText("Từ Khóa:");

        btnTimKiem.setBackground(new java.awt.Color(153, 0, 153));
        btnTimKiem.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btnTimKiem.setForeground(new java.awt.Color(255, 255, 255));
        btnTimKiem.setText("Tìm Kiếm");
        btnTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimKiemActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
                jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel4Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel12)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 300,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnTimKiem)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
        jPanel4Layout.setVerticalGroup(
                jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel4Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel12)
                                        .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnTimKiem))
                                .addContainerGap(11, Short.MAX_VALUE)));

        tblPhieuGiamGia.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {},
                new String[] { "Mã", "Mã Code", "Tên Phiếu", "Loại", "Giá Trị", "Đã Dùng/Tổng", "Thời Gian",
                        "Trạng Thái" }));
        jScrollPane1.setViewportView(tblPhieuGiamGia);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jScrollPane1))
                                .addContainerGap()));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE,
                                        javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE,
                                        javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE,
                                        javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE,
                                        javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                                .addContainerGap()));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnThemActionPerformed
        if (!validateInput())
            return;

        // Kiem tra ma code da ton tai
        if (phieuGiamGiaDAO.kiemTraMaCodeTonTai(txtMaCode.getText().trim(), -1)) {
            JOptionPane.showMessageDialog(this, "Ma code da ton tai!", "Loi", JOptionPane.ERROR_MESSAGE);
            txtMaCode.requestFocus();
            return;
        }

        PhieuGiamGia p = getPhieuFromForm();

        if (phieuGiamGiaDAO.themPhieuGiamGia(p)) {
            JOptionPane.showMessageDialog(this, "Thêm phiếu giảm giá thành công!");
            loadData();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, "Thêm phiếu giảm giá thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }// GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnSuaActionPerformed
        if (selectedId < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn phiếu cần sửa!");
            return;
        }
        if (!validateInput())
            return;

        // Kiem tra ma code da ton tai (tru phieu hien tai)
        if (phieuGiamGiaDAO.kiemTraMaCodeTonTai(txtMaCode.getText().trim(), selectedId)) {
            JOptionPane.showMessageDialog(this, "Ma code da ton tai!", "Loi", JOptionPane.ERROR_MESSAGE);
            txtMaCode.requestFocus();
            return;
        }

        PhieuGiamGia p = getPhieuFromForm();
        p.setMaPhieu(selectedId);

        if (phieuGiamGiaDAO.capNhatPhieuGiamGia(p)) {
            JOptionPane.showMessageDialog(this, "Cập nhật phiếu giảm giá thành công!");
            loadData();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, "Cập nhật phiếu giảm giá thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }// GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnXoaActionPerformed
        if (selectedId < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn phiếu cần xóa!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn xóa phiếu giảm giá này?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (phieuGiamGiaDAO.xoaPhieuGiamGia(selectedId)) {
                JOptionPane.showMessageDialog(this, "Xóa phiếu giảm giá thành công!");
                loadData();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Xóa phiếu giảm giá thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }// GEN-LAST:event_btnXoaActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnLamMoiActionPerformed
        clearForm();
        txtTimKiem.setText("");
        loadData();
    }// GEN-LAST:event_btnLamMoiActionPerformed

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnTimKiemActionPerformed
        String tuKhoa = txtTimKiem.getText().trim();
        tableModel.setRowCount(0);

        List<PhieuGiamGia> list = tuKhoa.isEmpty() ? phieuGiamGiaDAO.layTatCaPhieuGiamGia()
                : phieuGiamGiaDAO.timKiem(tuKhoa);

        for (PhieuGiamGia p : list) {
            String loai = p.getLoaiGiam() == 0 ? "Giam %" : "Giam tien";
            String giaTri = p.getLoaiGiam() == 0 ? p.getGiaTriGiam().intValue() + "%"
                    : priceFormat.format(p.getGiaTriGiam().longValue()) + " VND";
            String daDung = p.getSoLuongDaSuDung() + "/" + p.getSoLuong();
            String thoiGian = dateFormat.format(p.getNgayBatDau()) + " - " + dateFormat.format(p.getNgayKetThuc());

            String trangThai;
            if (!p.isTrangThai()) {
                trangThai = "Ngừng";
            } else if (p.conHieuLuc() && p.conSoLuong()) {
                trangThai = "Còn hiệu lực";
            } else if (!p.conSoLuong()) {
                trangThai = "Hết lượt";
            } else {
                trangThai = "Hết hạn";
            }

            tableModel.addRow(new Object[] {
                    p.getMaPhieu(),
                    p.getMaCode(),
                    p.getTenPhieu(),
                    loai,
                    giaTri,
                    daDung,
                    thoiGian,
                    trangThai
            });
        }
    }// GEN-LAST:event_btnTimKiemActionPerformed

    private boolean validateInput() {
        if (txtMaCode.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã code!");
            txtMaCode.requestFocus();
            return false;
        }
        if (txtTenPhieu.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên phiếu!");
            txtTenPhieu.requestFocus();
            return false;
        }
        if (txtGiaTriGiam.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập giá trị giảm!");
            txtGiaTriGiam.requestFocus();
            return false;
        }
        if (txtSoLuong.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số lượng!");
            txtSoLuong.requestFocus();
            return false;
        }

        // Kiem tra gia tri giam theo % khong qua 100
        if (cboLoaiGiam.getSelectedIndex() == 0) {
            int giaTri = Integer.parseInt(txtGiaTriGiam.getText().trim());
            if (giaTri > 100) {
                JOptionPane.showMessageDialog(this, "Giá trị giảm % không được quá 100!", "Lỗi",
                        JOptionPane.ERROR_MESSAGE);
                txtGiaTriGiam.requestFocus();
                return false;
            }
        }

        // Kiem tra ngay ket thuc sau ngay bat dau
        Date ngayBatDau = (Date) spnNgayBatDau.getValue();
        Date ngayKetThuc = (Date) spnNgayKetThuc.getValue();
        if (ngayKetThuc.before(ngayBatDau)) {
            JOptionPane.showMessageDialog(this, "Ngày kết thúc phải sau ngày bắt đầu!", "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    private PhieuGiamGia getPhieuFromForm() {
        PhieuGiamGia p = new PhieuGiamGia();
        p.setMaCode(txtMaCode.getText().trim().toUpperCase());
        p.setTenPhieu(txtTenPhieu.getText().trim());
        p.setLoaiGiam(cboLoaiGiam.getSelectedIndex());
        p.setGiaTriGiam(new BigDecimal(txtGiaTriGiam.getText().trim()));

        String giaTriToiThieu = txtGiaTriToiThieu.getText().trim();
        p.setGiaTriToiThieu(giaTriToiThieu.isEmpty() ? BigDecimal.ZERO : new BigDecimal(giaTriToiThieu));

        String giamToiDa = txtGiamToiDa.getText().trim();
        p.setGiamToiDa(giamToiDa.isEmpty() ? null : new BigDecimal(giamToiDa));

        p.setSoLuong(Integer.parseInt(txtSoLuong.getText().trim()));
        p.setNgayBatDau(new Timestamp(((Date) spnNgayBatDau.getValue()).getTime()));
        p.setNgayKetThuc(new Timestamp(((Date) spnNgayKetThuc.getValue()).getTime()));
        p.setMoTa(txtMoTa.getText().trim());
        p.setTrangThai(chkTrangThai.isSelected());

        return p;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboLoaiGiam;
    private javax.swing.JCheckBox chkTrangThai;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSpinner spnNgayBatDau;
    private javax.swing.JSpinner spnNgayKetThuc;
    private javax.swing.JTable tblPhieuGiamGia;
    private javax.swing.JTextField txtGiamToiDa;
    private javax.swing.JTextField txtGiaTriGiam;
    private javax.swing.JTextField txtGiaTriToiThieu;
    private javax.swing.JTextField txtMaCode;
    private javax.swing.JTextArea txtMoTa;
    private javax.swing.JTextField txtSoLuong;
    private javax.swing.JTextField txtTenPhieu;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
