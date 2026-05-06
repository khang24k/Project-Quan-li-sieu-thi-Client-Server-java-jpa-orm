package ui;

import dto.LoaiSanPhamDto;
import dto.NhanVienDto;
import dto.SanPhamDto;
import service.LoaiSanPhamService;
import service.impl.LoaiSanPhamServiceImpl;
import service.SanPhamService;
import service.impl.SanPhamServiceImpl;
import entity.NhanVien;
import entity.HoaDon;
import entity.ChiTietHoaDon;
import entity.SanPham;
import dao.HoaDonDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class QuanLyBanHangPanel extends JPanel {

    private final SanPhamService sanPhamService = new SanPhamServiceImpl();
    private final LoaiSanPhamService loaiSanPhamService = new LoaiSanPhamServiceImpl();
    private JTable tableSanPham, tableGioHang;
    private DefaultTableModel tableModelSanPham, tableModelGioHang;
    private JTextField txtSearch;
    private JLabel lblTongTien;
    private JComboBox<String> cbLoaiSP;
    private JComboBox<String> cbSort;
    private List<LoaiSanPhamDto> listLoaiSP;
    private final NhanVienDto loggedInNhanVien;

    public QuanLyBanHangPanel(NhanVienDto nhanVien) {
        this.loggedInNhanVien = nhanVien;
        setLayout(new BorderLayout(20, 20));
        setBackground(Color.WHITE);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        // Tiêu đề
        JLabel lblHeader = new JLabel("Bán Hàng");
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblHeader.setForeground(new Color(24, 24, 27)); // Zinc-900
        add(lblHeader, BorderLayout.NORTH);

        // Content
        JPanel contentPanel = new JPanel(new BorderLayout(20, 20));
        contentPanel.setBackground(Color.WHITE);
        add(contentPanel, BorderLayout.CENTER);

        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(new MatteBorder(0, 0, 1, 0, new Color(228, 228, 231)));
        
        txtSearch = new JTextField(15);
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtSearch.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(228, 228, 231), 1),
                new EmptyBorder(6, 10, 6, 10)
        ));
        
        JButton btnSearch = createPrimaryButton("Tìm");
        btnSearch.setBorder(new EmptyBorder(6, 15, 6, 15));
        
        JLabel lblSearch = new JLabel("Tìm SP:");
        lblSearch.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblSearch.setForeground(new Color(82, 82, 91));

        cbLoaiSP = new JComboBox<>();
        cbLoaiSP.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cbLoaiSP.setBackground(Color.WHITE);
        loadLoaiSP();

        cbSort = new JComboBox<>(new String[]{"Giá: Mặc định", "Tăng dần", "Giảm dần"});
        cbSort.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cbSort.setBackground(Color.WHITE);
        
        searchPanel.add(lblSearch);
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(new JLabel(" Loại:"));
        searchPanel.add(cbLoaiSP);
        searchPanel.add(new JLabel(" Sắp xếp:"));
        searchPanel.add(cbSort);

        // Actions
        btnSearch.addActionListener(e -> applyFilters());
        txtSearch.addActionListener(e -> applyFilters());
        cbLoaiSP.addActionListener(e -> applyFilters());
        cbSort.addActionListener(e -> applyFilters());

        // SP Panel
        JPanel panelSP = new JPanel(new BorderLayout(0, 10));
        panelSP.setBackground(Color.WHITE);
        panelSP.add(searchPanel, BorderLayout.NORTH);
        
        String[] colsSP = {"Mã SP", "Tên SP", "Giá", "Số Lượng"};
        tableModelSanPham = new DefaultTableModel(colsSP, 0) { public boolean isCellEditable(int r, int c) { return false; } };
        tableSanPham = new JTable(tableModelSanPham);
        styleTable(tableSanPham);
        
        JScrollPane scrollSP = new JScrollPane(tableSanPham);
        scrollSP.setBorder(new LineBorder(new Color(228, 228, 231), 1));
        scrollSP.getViewport().setBackground(Color.WHITE);
        panelSP.add(scrollSP, BorderLayout.CENTER);
        
        JButton btnThemGio = createPrimaryButton("Thêm vào giỏ");
        btnThemGio.addActionListener(e -> themVaoGioHang());
        JPanel btnPSP = new JPanel(new FlowLayout(FlowLayout.RIGHT)); 
        btnPSP.setBackground(Color.WHITE); 
        btnPSP.add(btnThemGio);
        panelSP.add(btnPSP, BorderLayout.SOUTH);

        // Gio Hang Panel
        JPanel panelGH = new JPanel(new BorderLayout(0, 10));
        panelGH.setBackground(Color.WHITE);
        
        JLabel lblGH = new JLabel("Giỏ Hàng");
        lblGH.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblGH.setForeground(new Color(24, 24, 27));
        panelGH.add(lblGH, BorderLayout.NORTH);
        
        String[] colsGH = {"Mã SP", "Tên SP", "Giá", "SL", "Thành Tiền"};
        tableModelGioHang = new DefaultTableModel(colsGH, 0) { public boolean isCellEditable(int r, int c) { return false; } };
        tableGioHang = new JTable(tableModelGioHang);
        styleTable(tableGioHang);
        
        JScrollPane scrollGH = new JScrollPane(tableGioHang);
        scrollGH.setBorder(new LineBorder(new Color(228, 228, 231), 1));
        scrollGH.getViewport().setBackground(Color.WHITE);
        panelGH.add(scrollGH, BorderLayout.CENTER);
        
        JButton btnXoa = createSecondaryButton("Xóa khỏi giỏ");
        btnXoa.addActionListener(e -> xoaKhoiGioHang());
        JPanel btnPGH = new JPanel(new FlowLayout(FlowLayout.RIGHT)); 
        btnPGH.setBackground(Color.WHITE); 
        btnPGH.add(btnXoa);
        panelGH.add(btnPGH, BorderLayout.SOUTH);

        // Split Pane
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panelSP, panelGH);
        splitPane.setDividerLocation(650);
        splitPane.setDividerSize(5);
        splitPane.setBorder(null);
        splitPane.setBackground(Color.WHITE);
        contentPanel.add(splitPane, BorderLayout.CENTER);

        // Checkout Panel
        JPanel checkoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 25, 15));
        checkoutPanel.setBackground(new Color(250, 250, 250)); // Zinc-50
        checkoutPanel.setBorder(new MatteBorder(1, 0, 0, 0, new Color(228, 228, 231)));
        
        lblTongTien = new JLabel("Tổng Tiền: 0 VND");
        lblTongTien.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTongTien.setForeground(new Color(220, 38, 38)); // Red-600
        
        JButton btnTT = createPrimaryButton("Thanh Toán");
        btnTT.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnTT.setPreferredSize(new Dimension(160, 45));
        btnTT.addActionListener(e -> thanhToan());
        
        checkoutPanel.add(lblTongTien); 
        checkoutPanel.add(btnTT);
        
        add(checkoutPanel, BorderLayout.SOUTH);

        loadProductData();
    }

    private JButton createPrimaryButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setBackground(new Color(24, 24, 27)); // Zinc-900
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setBorder(new EmptyBorder(8, 20, 8, 20));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { b.setBackground(new Color(63, 63, 70)); }
            public void mouseExited(MouseEvent e) { b.setBackground(new Color(24, 24, 27)); }
        });
        return b;
    }

    private JButton createSecondaryButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setBackground(new Color(228, 228, 231)); // Zinc-200
        b.setForeground(new Color(24, 24, 27)); // Zinc-900
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setBorder(new EmptyBorder(8, 20, 8, 20));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { b.setBackground(new Color(212, 212, 216)); }
            public void mouseExited(MouseEvent e) { b.setBackground(new Color(228, 228, 231)); }
        });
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

    private void loadProductData() {
        List<SanPhamDto> list = sanPhamService.findAll();
        tableModelSanPham.setRowCount(0);
        for (SanPhamDto sp : list)
            tableModelSanPham.addRow(new Object[]{sp.getMaSanPham(), sp.getTenSanPham(), sp.getGia(), sp.getSoLuong()});
    }

    private void loadLoaiSP() {
        listLoaiSP = loaiSanPhamService.findAll();
        cbLoaiSP.addItem("Tất cả");
        for (LoaiSanPhamDto loai : listLoaiSP) {
            cbLoaiSP.addItem(loai.getTenLoai());
        }
    }

    private void applyFilters() {
        String kw = txtSearch.getText().trim().toLowerCase();
        int loaiIdx = cbLoaiSP.getSelectedIndex();
        int sortIdx = cbSort.getSelectedIndex();

        List<SanPhamDto> list = sanPhamService.findAll();
        
        // Filter by keyword
        if (!kw.isEmpty()) {
            list = list.stream()
                    .filter(sp -> sp.getTenSanPham().toLowerCase().contains(kw))
                    .collect(Collectors.toList());
        }

        // Filter by category
        if (loaiIdx > 0 && listLoaiSP != null) {
            String selectedLoaiId = listLoaiSP.get(loaiIdx - 1).getMaLoai();
            list = list.stream()
                    .filter(sp -> selectedLoaiId.equals(sp.getMaLoaiSanPham()))
                    .collect(Collectors.toList());
        }

        // Sort by price
        if (sortIdx == 1) { // Tăng dần
            list.sort(Comparator.comparing(SanPhamDto::getGia));
        } else if (sortIdx == 2) { // Giảm dần
            list.sort((a, b) -> Double.compare(b.getGia(), a.getGia()));
        }

        tableModelSanPham.setRowCount(0);
        for (SanPhamDto sp : list)
            tableModelSanPham.addRow(new Object[]{sp.getMaSanPham(), sp.getTenSanPham(), sp.getGia(), sp.getSoLuong()});
    }

    private void themVaoGioHang() {
        int row = tableSanPham.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm để thêm vào giỏ!", "Thông báo", JOptionPane.WARNING_MESSAGE); return; }
        String maSP = tableModelSanPham.getValueAt(row, 0).toString();
        String tenSP = tableModelSanPham.getValueAt(row, 1).toString();
        double gia = Double.parseDouble(tableModelSanPham.getValueAt(row, 2).toString());

        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(Color.WHITE);
        JLabel lbl = new JLabel("Nhập số lượng cho " + tenSP + ":");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbl.setForeground(new Color(24, 24, 27));
        JTextField txtSl = new JTextField("1");
        txtSl.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtSl.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(228, 228, 231), 1),
            new EmptyBorder(8, 12, 8, 12)
        ));
        panel.add(lbl, BorderLayout.NORTH);
        panel.add(txtSl, BorderLayout.CENTER);

        UIManager.put("OptionPane.background", Color.WHITE);
        UIManager.put("Panel.background", Color.WHITE);

        int result = JOptionPane.showConfirmDialog(this, panel, "Thêm vào giỏ", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            try {
                int sl = Integer.parseInt(txtSl.getText().trim());
                if (sl <= 0) { JOptionPane.showMessageDialog(this, "Số lượng phải lớn hơn 0!", "Lỗi", JOptionPane.ERROR_MESSAGE); return; }
                tableModelGioHang.addRow(new Object[]{maSP, tenSP, gia, sl, gia * sl});
                capNhatTongTien();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Số lượng không hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void xoaKhoiGioHang() {
        int row = tableGioHang.getSelectedRow();
        if (row >= 0) { tableModelGioHang.removeRow(row); capNhatTongTien(); }
        else JOptionPane.showMessageDialog(this, "Chọn sản phẩm trong giỏ để xóa!", "Thông báo", JOptionPane.WARNING_MESSAGE);
    }

    private void capNhatTongTien() {
        double total = 0;
        for (int i = 0; i < tableModelGioHang.getRowCount(); i++)
            total += Double.parseDouble(tableModelGioHang.getValueAt(i, 4).toString());
        lblTongTien.setText("Tổng Tiền: " + String.format("%,.0f", total) + " VND");
    }

    private void thanhToan() {
        if (tableModelGioHang.getRowCount() == 0) { JOptionPane.showMessageDialog(this, "Giỏ hàng đang trống!", "Thông báo", JOptionPane.WARNING_MESSAGE); return; }
        double total = 0;
        
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JTextArea txtHoaDon = new JTextArea(10, 30);
        txtHoaDon.setFont(new Font("Consolas", Font.PLAIN, 14));
        txtHoaDon.setEditable(false);
        txtHoaDon.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(228, 228, 231), 1),
            new EmptyBorder(10, 10, 10, 10)
        ));
        
        StringBuilder sb = new StringBuilder("HÓA ĐƠN THANH TOÁN\n--------------------------------\n");
        for (int i = 0; i < tableModelGioHang.getRowCount(); i++) {
            String ten = tableModelGioHang.getValueAt(i, 1).toString();
            double gia = Double.parseDouble(tableModelGioHang.getValueAt(i, 2).toString());
            int sl = Integer.parseInt(tableModelGioHang.getValueAt(i, 3).toString());
            double tt = gia * sl;
            sb.append(String.format("%s\n  x%d = %,.0f VND\n", ten, sl, tt));
            total += tt;
        }
        sb.append("--------------------------------\n");
        sb.append(String.format("TỔNG: %,.0f VND", total));
        txtHoaDon.setText(sb.toString());

        panel.add(new JScrollPane(txtHoaDon), BorderLayout.CENTER);

        JPanel pnlPhuongThuc = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlPhuongThuc.setBackground(Color.WHITE);
        JLabel lblPT = new JLabel("Phương thức:");
        lblPT.setFont(new Font("Segoe UI", Font.BOLD, 14));
        JComboBox<String> cbPT = new JComboBox<>(new String[]{"Tiền mặt", "Thẻ ngân hàng"});
        cbPT.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cbPT.setBackground(Color.WHITE);
        pnlPhuongThuc.add(lblPT);
        pnlPhuongThuc.add(cbPT);
        
        panel.add(pnlPhuongThuc, BorderLayout.SOUTH);

        UIManager.put("OptionPane.background", Color.WHITE);
        UIManager.put("Panel.background", Color.WHITE);

        int result = JOptionPane.showConfirmDialog(this, panel, "Xác nhận thanh toán", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (result == JOptionPane.OK_OPTION) {
            String chon = (String) cbPT.getSelectedItem();
            String maHD = "HD" + System.currentTimeMillis();
            String ngay = java.time.LocalDate.now().toString();
            
            HoaDon hoaDon = new HoaDon();
            hoaDon.setMaHoaDon(maHD);
            hoaDon.setNgayLap(ngay);
            hoaDon.setTongTien(total);
            hoaDon.setPhuongThuc(chon);
            
            if (loggedInNhanVien != null) {
                NhanVien nv = new NhanVien();
                nv.setMaNhanVien(loggedInNhanVien.getMaNhanVien());
                hoaDon.setNhanVien(nv);
            }
            
            List<ChiTietHoaDon> chiTietList = new ArrayList<>();
            for (int i = 0; i < tableModelGioHang.getRowCount(); i++) {
                String maSP = tableModelGioHang.getValueAt(i, 0).toString();
                double gia = Double.parseDouble(tableModelGioHang.getValueAt(i, 2).toString());
                int sl = Integer.parseInt(tableModelGioHang.getValueAt(i, 3).toString());
                double tt = gia * sl;
                
                ChiTietHoaDon cthd = new ChiTietHoaDon();
                cthd.setHoaDon(hoaDon);
                
                SanPham sp = new SanPham();
                sp.setMaSanPham(maSP);
                cthd.setSanPham(sp);
                
                cthd.setDonGia(gia);
                cthd.setSoLuong(sl);
                cthd.setThanhTien(tt);
                
                chiTietList.add(cthd);
            }
            hoaDon.setChiTietHoaDons(chiTietList);
            
            HoaDonDAO hoaDonDAO = new HoaDonDAO();
            dao.SanPhamDAO sanPhamDAO = new dao.SanPhamDAO();
            try {
                hoaDonDAO.save(hoaDon);
                
                for (ChiTietHoaDon ct : chiTietList) {
                    SanPham sp = sanPhamDAO.findById(ct.getSanPham().getMaSanPham());
                    if (sp != null) {
                        sp.setSoLuong(sp.getSoLuong() - ct.getSoLuong());
                        sanPhamDAO.update(sp);
                    }
                }
                
                JPanel successPanel = new JPanel(new BorderLayout(15, 10));
                successPanel.setBackground(Color.WHITE);
                
                JLabel lblIcon = new JLabel(UIManager.getIcon("OptionPane.informationIcon"));
                successPanel.add(lblIcon, BorderLayout.WEST);
                
                JPanel textPanel = new JPanel(new GridLayout(2, 1, 5, 5));
                textPanel.setBackground(Color.WHITE);
                JLabel lblTitle = new JLabel("Thanh toán thành công!");
                lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
                lblTitle.setForeground(new Color(22, 163, 74)); // Green-600
                
                JLabel lblSub = new JLabel("Tổng số tiền: " + String.format("%,.0f VND", total));
                lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 15));
                
                textPanel.add(lblTitle);
                textPanel.add(lblSub);
                successPanel.add(textPanel, BorderLayout.CENTER);

                UIManager.put("OptionPane.background", Color.WHITE);
                UIManager.put("Panel.background", Color.WHITE);
                JOptionPane.showMessageDialog(this, successPanel, "Thành công", JOptionPane.PLAIN_MESSAGE);
                
                tableModelGioHang.setRowCount(0);
                capNhatTongTien();
                applyFilters();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Lỗi khi lưu hóa đơn: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
