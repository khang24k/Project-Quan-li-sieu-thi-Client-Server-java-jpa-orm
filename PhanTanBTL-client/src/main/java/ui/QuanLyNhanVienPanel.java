package ui;

import dto.NhanVienDto;
import service.NhanVienService;
import service.impl.NhanVienServiceImpl;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class QuanLyNhanVienPanel extends JPanel {
    private final NhanVienService nhanVienService = new NhanVienServiceImpl();
    private JTable tableNhanVien;
    private DefaultTableModel tableModel;

    public QuanLyNhanVienPanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(new EmptyBorder(10, 10, 10, 10));

        // Header panel
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBackground(Color.WHITE);
        JLabel lblTitle = new JLabel("Danh sách Nhân viên");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(new Color(24, 24, 27));
        headerPanel.add(lblTitle);
        add(headerPanel, BorderLayout.NORTH);

        // Table panel
        String[] cols = {"Mã NV", "Họ tên", "Chức danh", "Số điện thoại", "Vai trò"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableNhanVien = new JTable(tableModel);
        styleTable(tableNhanVien);

        JScrollPane scrollPane = new JScrollPane(tableNhanVien);
        scrollPane.setBorder(new MatteBorder(1, 1, 1, 1, new Color(228, 228, 231)));
        scrollPane.getViewport().setBackground(Color.WHITE);
        add(scrollPane, BorderLayout.CENTER);

        // Action panel
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        actionPanel.setBackground(Color.WHITE);
        
        JButton btnAdd = createButton("Thêm", new Color(22, 163, 74), Color.WHITE);
        JButton btnEdit = createButton("Sửa", new Color(37, 99, 235), Color.WHITE);
        JButton btnDelete = createButton("Xóa", new Color(220, 38, 38), Color.WHITE);
        JButton btnDetail = createButton("Chi tiết", new Color(82, 82, 91), Color.WHITE);
        JButton btnPass = createButton("Đổi MK", new Color(234, 88, 12), Color.WHITE);
        JButton btnRefresh = createButton("Làm mới", new Color(228, 228, 231), new Color(24, 24, 27));

        btnAdd.addActionListener(e -> showNhanVienDialog(null, false));
        btnEdit.addActionListener(e -> editNhanVien());
        btnDelete.addActionListener(e -> deleteNhanVien());
        btnDetail.addActionListener(e -> viewNhanVien());
        btnPass.addActionListener(e -> changePassword());
        btnRefresh.addActionListener(e -> loadNhanVienData());

        actionPanel.add(btnAdd);
        actionPanel.add(btnEdit);
        actionPanel.add(btnDelete);
        actionPanel.add(btnDetail);
        actionPanel.add(btnPass);
        actionPanel.add(btnRefresh);

        add(actionPanel, BorderLayout.SOUTH);

        loadNhanVienData();
    }

    private JButton createButton(String text, Color bg, Color fg) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setBorder(new EmptyBorder(8, 15, 8, 15));
        return b;
    }

    private void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        table.setRowHeight(40);
        table.setShowGrid(true);
        table.setGridColor(new Color(228, 228, 231)); 
        table.setSelectionBackground(new Color(244, 244, 245)); 
        table.setSelectionForeground(new Color(24, 24, 27)); 

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 15));
        header.setBackground(new Color(250, 250, 250)); 
        header.setForeground(new Color(82, 82, 91)); 
        header.setBorder(new MatteBorder(0, 0, 1, 0, new Color(228, 228, 231)));
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 45));

        DefaultTableCellRenderer cr = new DefaultTableCellRenderer();
        cr.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) table.getColumnModel().getColumn(i).setCellRenderer(cr);
    }

    private void loadNhanVienData() {
        tableModel.setRowCount(0);
        List<NhanVienDto> list = nhanVienService.findAll();
        for (NhanVienDto nv : list) {
            tableModel.addRow(new Object[]{
                    nv.getMaNhanVien(),
                    nv.getHoTen(),
                    nv.getChucDanh(),
                    nv.getSoDienThoai(),
                    nv.getRole()
            });
        }
    }

    private void editNhanVien() {
        int row = tableNhanVien.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần sửa!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String maNV = tableModel.getValueAt(row, 0).toString();
        NhanVienDto nv = nhanVienService.findById(maNV);
        if (nv != null) {
            showNhanVienDialog(nv, false);
        }
    }

    private void viewNhanVien() {
        int row = tableNhanVien.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên để xem!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String maNV = tableModel.getValueAt(row, 0).toString();
        NhanVienDto nv = nhanVienService.findById(maNV);
        if (nv != null) {
            showNhanVienDialog(nv, true);
        }
    }

    private void deleteNhanVien() {
        int row = tableNhanVien.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần xóa!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String maNV = tableModel.getValueAt(row, 0).toString();
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa nhân viên " + maNV + "? Hệ thống sẽ xóa luôn tài khoản liên kết.", "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                nhanVienService.delete(maNV);
                JOptionPane.showMessageDialog(this, "Xóa thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                loadNhanVienData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi khi xóa: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void changePassword() {
        int row = tableNhanVien.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần đổi mật khẩu!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String maNV = tableModel.getValueAt(row, 0).toString();
        
        String newPass = JOptionPane.showInputDialog(this, "Nhập mật khẩu mới cho nhân viên " + maNV + ":");
        if (newPass != null && !newPass.trim().isEmpty()) {
            try {
                nhanVienService.changePassword(maNV, newPass.trim());
                JOptionPane.showMessageDialog(this, "Đổi mật khẩu thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi khi đổi mật khẩu: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showNhanVienDialog(NhanVienDto nv, boolean isViewOnly) {
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), 
                isViewOnly ? "Chi Tiết Nhân Viên" : (nv == null ? "Thêm Nhân Viên" : "Sửa Nhân Viên"), 
                Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setSize(450, 480);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 15));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JTextField txtMa = new JTextField(nv == null ? "" : nv.getMaNhanVien());
        if (nv != null) txtMa.setEditable(false);
        JTextField txtTen = new JTextField(nv == null ? "" : nv.getHoTen());
        
        JTextField txtNgaySinh = new JTextField(nv == null ? "" : nv.getNgaySinh());
        JTextField txtSdt = new JTextField(nv == null ? "" : nv.getSoDienThoai());
        JTextField txtDiaChi = new JTextField(nv == null ? "" : nv.getDiaChi());
        JTextField txtChucDanh = new JTextField(nv == null ? "" : nv.getChucDanh());
        
        JComboBox<String> cbRole = new JComboBox<>(new String[]{"NhanVien", "QuanLy"});
        if (nv != null && "QuanLy".equals(nv.getRole())) cbRole.setSelectedIndex(1);
        
        if (isViewOnly) {
            txtMa.setEditable(false); txtTen.setEditable(false);
            txtNgaySinh.setEditable(false); txtSdt.setEditable(false);
            txtDiaChi.setEditable(false); txtChucDanh.setEditable(false);
            cbRole.setEnabled(false);
        }

        panel.add(new JLabel("Mã Nhân Viên:")); panel.add(txtMa);
        panel.add(new JLabel("Họ Tên:")); panel.add(txtTen);
        panel.add(new JLabel("Ngày Sinh (YYYY-MM-DD):")); panel.add(txtNgaySinh);
        panel.add(new JLabel("Số Điện Thoại:")); panel.add(txtSdt);
        panel.add(new JLabel("Địa Chỉ:")); panel.add(txtDiaChi);
        panel.add(new JLabel("Chức Danh:")); panel.add(txtChucDanh);
        panel.add(new JLabel("Vai Trò:")); panel.add(cbRole);
        
        if (!isViewOnly) {
            JButton btnSave = new JButton("Lưu");
            btnSave.setBackground(new Color(22, 163, 74));
            btnSave.setForeground(Color.GREEN);
            btnSave.setFocusPainted(false);
            btnSave.addActionListener(e -> {
                try {
                    String ma = txtMa.getText().trim();
                    String ten = txtTen.getText().trim();
                    String ns = txtNgaySinh.getText().trim();
                    String sdt = txtSdt.getText().trim();
                    String dc = txtDiaChi.getText().trim();
                    String cd = txtChucDanh.getText().trim();
                    String role = cbRole.getSelectedItem().toString();
                    
                    if (ma.isEmpty() || ten.isEmpty()) {
                        JOptionPane.showMessageDialog(dialog, "Vui lòng nhập đầy đủ thông tin bắt buộc!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                    NhanVienDto newNv = new NhanVienDto(ma, ten, ns, sdt, dc, cd, role);
                    
                    if (nv == null) {
                        nhanVienService.save(newNv, "1111");
                    } else {
                        nhanVienService.update(newNv);
                    }
                    
                    dialog.dispose();
                    loadNhanVienData();
                    JOptionPane.showMessageDialog(QuanLyNhanVienPanel.this, "Lưu thành công! (Mật khẩu mặc định: 1111 nếu thêm mới)", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "Lỗi: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            });
            panel.add(new JLabel());
            panel.add(btnSave);
        } else {
            JButton btnClose = new JButton("Đóng");
            btnClose.addActionListener(e -> dialog.dispose());
            panel.add(new JLabel());
            panel.add(btnClose);
        }
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
}
