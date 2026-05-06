package ui;

import dto.SanPhamDto;
import dto.LoaiSanPhamDto;
import service.SanPhamService;
import service.LoaiSanPhamService;
import service.impl.SanPhamServiceImpl;
import service.impl.LoaiSanPhamServiceImpl;
import dto.NhaCungCapDto;
import service.NhaCungCapService;
import service.impl.NhaCungCapServiceImpl;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class QuanLySanPhamPanel extends JPanel {
    private final SanPhamService sanPhamService = new SanPhamServiceImpl();
    private final LoaiSanPhamService loaiSanPhamService = new LoaiSanPhamServiceImpl();
    private JTable tableSanPham;
    private DefaultTableModel tableModel;
    private JTextField txtSearch;
    private JComboBox<String> cboSort;
    private JComboBox<String> cboLoai;
    private JComboBox<String> cboNhaCungCap;
    private List<LoaiSanPhamDto> loaiListCache;
    private List<NhaCungCapDto> nccListCache;

    public QuanLySanPhamPanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(new EmptyBorder(10, 10, 10, 10));

        // Load caches
        loaiListCache = loaiSanPhamService.findAll();
        nccListCache = new NhaCungCapServiceImpl().findAll();

        // Filter panel
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        filterPanel.setBackground(Color.WHITE);
        txtSearch = new JTextField(15);
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtSearch.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(228, 228, 231), 1),
                new EmptyBorder(8, 12, 8, 12)
        ));

        JButton btnSearch = createButton("Tìm kiếm", new Color(24, 24, 27), Color.WHITE);
        btnSearch.addActionListener(e -> applyFilters());
        
        cboLoai = new JComboBox<>();
        cboLoai.addItem("Tất cả loại");
        for (LoaiSanPhamDto l : loaiListCache) cboLoai.addItem(l.getTenLoai());
        cboLoai.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        cboLoai.setBackground(Color.WHITE);
        cboLoai.addActionListener(e -> applyFilters());

        cboNhaCungCap = new JComboBox<>();
        cboNhaCungCap.addItem("Tất cả NCC");
        for (NhaCungCapDto n : nccListCache) cboNhaCungCap.addItem(n.getTenNhaCungCap());
        cboNhaCungCap.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        cboNhaCungCap.setBackground(Color.WHITE);
        cboNhaCungCap.addActionListener(e -> applyFilters());

        cboSort = new JComboBox<>(new String[]{"Sắp xếp theo giá", "Giá tăng dần", "Giá giảm dần"});
        cboSort.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        cboSort.setBackground(Color.WHITE);
        cboSort.addActionListener(e -> applyFilters());

        filterPanel.add(new JLabel("Tìm kiếm:"));
        filterPanel.add(txtSearch);
        filterPanel.add(btnSearch);
        filterPanel.add(new JLabel("Loại:"));
        filterPanel.add(cboLoai);
        filterPanel.add(new JLabel("NCC:"));
        filterPanel.add(cboNhaCungCap);
        filterPanel.add(cboSort);

        add(filterPanel, BorderLayout.NORTH);

        // Table panel
        String[] cols = {"Mã SP", "Tên SP", "Loại", "NCC", "Giá", "Số Lượng"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableSanPham = new JTable(tableModel);
        styleTable(tableSanPham);

        JScrollPane scrollPane = new JScrollPane(tableSanPham);
        scrollPane.setBorder(new MatteBorder(1, 1, 1, 1, new Color(228, 228, 231)));
        scrollPane.getViewport().setBackground(Color.WHITE);
        add(scrollPane, BorderLayout.CENTER);

        // Action panel
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        actionPanel.setBackground(Color.WHITE);
        JButton btnAdd = createButton("Thêm", new Color(22, 163, 74), Color.WHITE);
        JButton btnEdit = createButton("Sửa", new Color(37, 99, 235), Color.WHITE);
        JButton btnDelete = createButton("Xóa", new Color(220, 38, 38), Color.WHITE);
        JButton btnRefresh = createButton("Làm mới", new Color(228, 228, 231), new Color(24, 24, 27));

        btnAdd.addActionListener(e -> showProductDialog(null));
        btnEdit.addActionListener(e -> editProduct());
        btnDelete.addActionListener(e -> deleteProduct());
        btnRefresh.addActionListener(e -> {
            txtSearch.setText("");
            cboLoai.setSelectedIndex(0);
            cboNhaCungCap.setSelectedIndex(0);
            cboSort.setSelectedIndex(0);
            applyFilters();
        });

        actionPanel.add(btnAdd);
        actionPanel.add(btnEdit);
        actionPanel.add(btnDelete);
        actionPanel.add(btnRefresh);

        add(actionPanel, BorderLayout.SOUTH);

        applyFilters();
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
        b.setBorder(new EmptyBorder(8, 20, 8, 20));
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

    private void applyFilters() {
        String kw = txtSearch.getText().trim().toLowerCase();
        int sortIdx = cboSort.getSelectedIndex();
        int loaiIdx = cboLoai.getSelectedIndex();
        int nccIdx = cboNhaCungCap.getSelectedIndex();

        String maLoaiFilter = loaiIdx > 0 ? loaiListCache.get(loaiIdx - 1).getMaLoai() : null;
        String maNccFilter = nccIdx > 0 ? nccListCache.get(nccIdx - 1).getMaNhaCungCap() : null;

        List<SanPhamDto> list = new java.util.ArrayList<>(sanPhamService.findAll());

        // Apply filters
        List<SanPhamDto> filtered = list.stream().filter(sp -> {
            boolean matchKw = kw.isEmpty() || sp.getTenSanPham().toLowerCase().contains(kw) || sp.getMaSanPham().toLowerCase().contains(kw);
            boolean matchLoai = maLoaiFilter == null || maLoaiFilter.equals(sp.getMaLoaiSanPham());
            boolean matchNcc = maNccFilter == null || maNccFilter.equals(sp.getMaNhaCungCap());
            return matchKw && matchLoai && matchNcc;
        }).collect(Collectors.toList());

        // Apply sort
        if (sortIdx == 1) filtered.sort(Comparator.comparingDouble(SanPhamDto::getGia));
        else if (sortIdx == 2) filtered.sort((a, b) -> Double.compare(b.getGia(), a.getGia()));

        tableModel.setRowCount(0);
        for (SanPhamDto sp : filtered) {
            LoaiSanPhamDto loai = sp.getMaLoaiSanPham() != null ? loaiSanPhamService.findById(sp.getMaLoaiSanPham()) : null;
            String tenLoai = loai != null ? loai.getTenLoai() : "";
            tableModel.addRow(new Object[]{
                    sp.getMaSanPham(), sp.getTenSanPham(), tenLoai,
                    sp.getMaNhaCungCap(), sp.getGia(), sp.getSoLuong()
            });
        }
    }

    private void editProduct() {
        int row = tableSanPham.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm cần sửa!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String maSP = tableModel.getValueAt(row, 0).toString();
        SanPhamDto sp = sanPhamService.findById(maSP);
        if (sp != null) {
            showProductDialog(sp);
        }
    }

    private void deleteProduct() {
        int row = tableSanPham.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm cần xóa!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String maSP = tableModel.getValueAt(row, 0).toString();
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa sản phẩm " + maSP + "?", "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                sanPhamService.delete(maSP);
                JOptionPane.showMessageDialog(this, "Xóa thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                applyFilters();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi khi xóa: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showProductDialog(SanPhamDto sp) {
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), sp == null ? "Thêm Sản Phẩm" : "Sửa Sản Phẩm", Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setSize(450, 450);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 15));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JTextField txtMa = new JTextField(sp == null ? "" : sp.getMaSanPham());
        if (sp != null) txtMa.setEditable(false);
        JTextField txtTen = new JTextField(sp == null ? "" : sp.getTenSanPham());
        
        JComboBox<String> cbLoai = new JComboBox<>();
        for (LoaiSanPhamDto l : loaiListCache) cbLoai.addItem(l.getMaLoai() + " - " + l.getTenLoai());
        if (sp != null && sp.getMaLoaiSanPham() != null) {
            for (int i = 0; i < loaiListCache.size(); i++) {
                if (loaiListCache.get(i).getMaLoai().equals(sp.getMaLoaiSanPham())) {
                    cbLoai.setSelectedIndex(i);
                    break;
                }
            }
        }
        
        JComboBox<String> cbNcc = new JComboBox<>();
        for (NhaCungCapDto n : nccListCache) cbNcc.addItem(n.getMaNhaCungCap() + " - " + n.getTenNhaCungCap());
        if (sp != null && sp.getMaNhaCungCap() != null) {
            for (int i = 0; i < nccListCache.size(); i++) {
                if (nccListCache.get(i).getMaNhaCungCap().equals(sp.getMaNhaCungCap())) {
                    cbNcc.setSelectedIndex(i);
                    break;
                }
            }
        }
        
        JTextField txtGia = new JTextField(sp == null ? "" : String.valueOf(sp.getGia()));
        JTextField txtSoLuong = new JTextField(sp == null ? "" : String.valueOf(sp.getSoLuong()));
        
        panel.add(new JLabel("Mã Sản Phẩm:")); panel.add(txtMa);
        panel.add(new JLabel("Tên Sản Phẩm:")); panel.add(txtTen);
        panel.add(new JLabel("Loại Sản Phẩm:")); panel.add(cbLoai);
        panel.add(new JLabel("Nhà Cung Cấp:")); panel.add(cbNcc);
        panel.add(new JLabel("Giá Bán:")); panel.add(txtGia);
        panel.add(new JLabel("Số Lượng:")); panel.add(txtSoLuong);
        
        JButton btnSave = new JButton("Lưu");
        btnSave.setBackground(new Color(22, 163, 74));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFocusPainted(false);
        btnSave.addActionListener(e -> {
            try {
                String ma = txtMa.getText().trim();
                String ten = txtTen.getText().trim();
                String loai = loaiListCache.get(cbLoai.getSelectedIndex()).getMaLoai();
                String ncc = nccListCache.get(cbNcc.getSelectedIndex()).getMaNhaCungCap();
                double gia = Double.parseDouble(txtGia.getText().trim());
                int sl = Integer.parseInt(txtSoLuong.getText().trim());
                
                if (ma.isEmpty() || ten.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Vui lòng nhập đầy đủ thông tin!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                SanPhamDto newSp = new SanPhamDto();
                newSp.setMaSanPham(ma);
                newSp.setTenSanPham(ten);
                newSp.setMaLoaiSanPham(loai);
                newSp.setMaNhaCungCap(ncc);
                newSp.setGia(gia);
                newSp.setSoLuong(sl);
                
                if (sp == null) {
                    sanPhamService.save(newSp);
                } else {
                    sanPhamService.update(newSp);
                }
                
                dialog.dispose();
                applyFilters();
                JOptionPane.showMessageDialog(QuanLySanPhamPanel.this, "Lưu thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Giá và số lượng phải là số hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Lỗi: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        panel.add(new JLabel());
        panel.add(btnSave);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
}
