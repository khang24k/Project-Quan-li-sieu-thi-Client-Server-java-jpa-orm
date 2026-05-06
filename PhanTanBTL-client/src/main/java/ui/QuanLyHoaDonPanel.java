package ui;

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

import dto.HoaDonDto;
import dto.ChiTietHoaDonDto;
import service.HoaDonService;
import service.impl.HoaDonServiceImpl;



public class QuanLyHoaDonPanel extends JPanel {
    private JTable tableHoaDon;
    private DefaultTableModel tableModel;
    private final HoaDonService hoaDonService = new HoaDonServiceImpl();
    private java.util.List<HoaDonDto> listHoaDon;
    public QuanLyHoaDonPanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(Color.WHITE);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        // Tiêu đề
        JLabel lblHeader = new JLabel("Hóa Đơn");
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblHeader.setForeground(new Color(24, 24, 27)); // Zinc-900
        add(lblHeader, BorderLayout.NORTH);

        // Content
        JPanel contentPanel = new JPanel(new BorderLayout(0, 15));
        contentPanel.setBackground(Color.WHITE);
        add(contentPanel, BorderLayout.CENTER);

        tableModel = new DefaultTableModel(new String[]{"Mã Hóa Đơn", "Ngày lập", "Tổng tiền", "Phương thức"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tableHoaDon = new JTable(tableModel);
        styleTable(tableHoaDon);

        JScrollPane scrollPane = new JScrollPane(tableHoaDon);
        scrollPane.setBorder(new LineBorder(new Color(228, 228, 231), 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        // Nút bấm
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.setBackground(Color.WHITE);
        
        JButton btnXem = createPrimaryButton("Xem Chi Tiết");
        btnXem.addActionListener(e -> xemChiTiet());
        btnPanel.add(btnXem);
        
        contentPanel.add(btnPanel, BorderLayout.SOUTH);

        loadData();
    }

    public void loadData() {
        tableModel.setRowCount(0);
        listHoaDon = hoaDonService.findAll();
        for (HoaDonDto hd : listHoaDon) {
            tableModel.addRow(new Object[]{hd.getMaHoaDon(), hd.getNgayLap(), String.format("%,.0f", hd.getTongTien()) + " VND", hd.getPhuongThuc()});
        }
    }

    private void xemChiTiet() {
        int row = tableHoaDon.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Vui lòng chọn hóa đơn để xem!", "Thông báo", JOptionPane.WARNING_MESSAGE); return; }
        
        HoaDonDto hd = listHoaDon.get(row);
        
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(Color.WHITE);
        
        // Header info
        JPanel pnlInfo = new JPanel(new GridLayout(4, 1, 5, 5));
        pnlInfo.setBackground(Color.WHITE);
        
        JLabel lblMa = new JLabel("Mã Hóa Đơn: " + hd.getMaHoaDon());
        lblMa.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        
        JLabel lblNgay = new JLabel("Ngày Lập: " + hd.getNgayLap());
        lblNgay.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        
        JLabel lblPT = new JLabel("Phương thức: " + hd.getPhuongThuc());
        lblPT.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        
        JLabel lblTong = new JLabel("Tổng Tiền: " + String.format("%,.0f VND", hd.getTongTien()));
        lblTong.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblTong.setForeground(new Color(220, 38, 38)); // Red-600
        
        pnlInfo.add(lblMa);
        pnlInfo.add(lblNgay);
        pnlInfo.add(lblPT);
        pnlInfo.add(lblTong);
        
        panel.add(pnlInfo, BorderLayout.NORTH);
        
        // Items list
        String[] cols = {"Mã SP", "Tên SP", "SL", "Đơn giá", "Thành tiền"};
        DefaultTableModel tm = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        for (ChiTietHoaDonDto ct : hd.getChiTietHoaDons()) {
            tm.addRow(new Object[]{
                ct.getSanPham().getMaSanPham(),
                ct.getSanPham().getTenSanPham(),
                ct.getSoLuong(),
                String.format("%,.0f", ct.getDonGia()),
                String.format("%,.0f", ct.getThanhTien())
            });
        }
        
        JTable table = new JTable(tm);
        styleTable(table);
        table.setRowHeight(35);
        JScrollPane sp = new JScrollPane(table);
        sp.setPreferredSize(new Dimension(550, 250));
        sp.setBorder(new LineBorder(new Color(228, 228, 231), 1));
        sp.getViewport().setBackground(Color.WHITE);
        
        panel.add(sp, BorderLayout.CENTER);
        
        UIManager.put("OptionPane.background", Color.WHITE);
        UIManager.put("Panel.background", Color.WHITE);
        
        JOptionPane.showMessageDialog(this, panel, "Chi Tiết Hóa Đơn", JOptionPane.PLAIN_MESSAGE);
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
}
