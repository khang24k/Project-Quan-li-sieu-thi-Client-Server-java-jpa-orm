package ui;


import com.toedter.calendar.JDateChooser;
import com.toedter.calendar.JTextFieldDateEditor;

import javax.swing.*;
import javax.swing.border.EmptyBorder;import dto.HoaDonNhapDto;
import service.HoaDonNhapService;
import service.impl.HoaDonNhapServiceImpl;import javax.swing.border.MatteBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

public class ThongKeNhapPanel extends JPanel {
    private JDateChooser dcTuNgay;
    private JDateChooser dcDenNgay;
    private JLabel lblTongChiPhi;
    private JLabel lblSoDonNhap;    private final HoaDonNhapService hoaDonNhapService = new HoaDonNhapServiceImpl();    private BarChartPanel barChartPanel;



    public ThongKeNhapPanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(Color.WHITE);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        // Header
        JLabel lblHeader = new JLabel("Thống Kê Nhập Sản Phẩm");
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblHeader.setForeground(new Color(24, 24, 27)); // Zinc-900
        add(lblHeader, BorderLayout.NORTH);

        // Content panel divided into Left and Right
        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 40, 20));
        contentPanel.setBackground(Color.WHITE);

        // LEFT: Filter Panel
        JPanel leftPanel = new JPanel(new BorderLayout(0, 20));
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(0, 0, 0, 1, new Color(228, 228, 231)), // right border
                new EmptyBorder(20, 20, 20, 20)
        ));

        JPanel filterBox = new JPanel();
        filterBox.setLayout(new BoxLayout(filterBox, BoxLayout.Y_AXIS));
        filterBox.setBackground(Color.WHITE);
        filterBox.setPreferredSize(new Dimension(300, 350));

        JLabel lblTitleFilter = new JLabel("Chọn thời gian");
        lblTitleFilter.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitleFilter.setForeground(new Color(24, 24, 27));
        lblTitleFilter.setAlignmentX(Component.LEFT_ALIGNMENT);
        filterBox.add(lblTitleFilter);
        filterBox.add(Box.createVerticalStrut(30));

        JLabel lblTuNgay = new JLabel("Từ ngày:");
        lblTuNgay.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblTuNgay.setAlignmentX(Component.LEFT_ALIGNMENT);
        dcTuNgay = createDateChooser();
        dcTuNgay.setDate(new Date());
        dcTuNgay.setAlignmentX(Component.LEFT_ALIGNMENT);
        dcTuNgay.setMaximumSize(new Dimension(300, 40));
        filterBox.add(lblTuNgay);
        filterBox.add(Box.createVerticalStrut(8));
        filterBox.add(dcTuNgay);
        filterBox.add(Box.createVerticalStrut(20));

        JLabel lblDenNgay = new JLabel("Đến ngày:");
        lblDenNgay.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblDenNgay.setAlignmentX(Component.LEFT_ALIGNMENT);
        dcDenNgay = createDateChooser();
        dcDenNgay.setDate(new Date());
        dcDenNgay.setAlignmentX(Component.LEFT_ALIGNMENT);
        dcDenNgay.setMaximumSize(new Dimension(300, 40));
        filterBox.add(lblDenNgay);
        filterBox.add(Box.createVerticalStrut(8));
        filterBox.add(dcDenNgay);
        filterBox.add(Box.createVerticalStrut(30));

        JButton btnThongKe = createPrimaryButton("Thống kê");
        btnThongKe.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnThongKe.setMaximumSize(new Dimension(300, 45));
        btnThongKe.addActionListener(e -> thongKe());
        filterBox.add(btnThongKe);

        leftPanel.add(filterBox, BorderLayout.NORTH);

        barChartPanel = new BarChartPanel("Biểu đồ Nhập Hàng", new Color(220, 38, 38));
        barChartPanel.setPreferredSize(new Dimension(300, 250));
        leftPanel.add(barChartPanel, BorderLayout.CENTER);

        contentPanel.add(leftPanel);

        // RIGHT: Statistics Panel
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel statsBox = new JPanel(new GridLayout(2, 1, 20, 20));
        statsBox.setBackground(Color.WHITE);
        statsBox.setPreferredSize(new Dimension(400, 250));

        lblTongChiPhi = createStatCard("Tổng Chi Phí", "0 VND", new Color(220, 38, 38)); // Red
        lblSoDonNhap = createStatCard("Số Đơn Nhập", "0", new Color(24, 24, 27)); // Zinc

        statsBox.add(lblTongChiPhi);
        statsBox.add(lblSoDonNhap);

        rightPanel.add(statsBox);
        contentPanel.add(rightPanel);

        add(contentPanel, BorderLayout.CENTER);

        // Initial compute
        thongKe();
    }

    private JDateChooser createDateChooser() {
        JDateChooser dc = new JDateChooser();
        dc.setDateFormatString("yyyy-MM-dd");
        dc.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        dc.setBackground(Color.WHITE);
        
        JTextFieldDateEditor editor = (JTextFieldDateEditor) dc.getDateEditor();
        editor.setEditable(false);
        editor.setBackground(Color.WHITE);
        
        return dc;
    }

    private JButton createPrimaryButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.BOLD, 15));
        b.setBackground(new Color(24, 24, 27));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { b.setBackground(new Color(63, 63, 70)); }
            public void mouseExited(MouseEvent e) { b.setBackground(new Color(24, 24, 27)); }
        });
        return b;
    }

    private JLabel createStatCard(String title, String value, Color valueColor) {
        JLabel lbl = new JLabel();
        lbl.setOpaque(true);
        lbl.setBackground(new Color(250, 250, 250)); // Zinc-50
        lbl.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(228, 228, 231), 1),
                new EmptyBorder(15, 20, 15, 20)
        ));
        updateStatCard(lbl, title, value, valueColor);
        return lbl;
    }

    private void updateStatCard(JLabel lbl, String title, String value, Color valueColor) {
        String hexColor = String.format("#%02x%02x%02x", valueColor.getRed(), valueColor.getGreen(), valueColor.getBlue());
        String html = String.format("<html><div style='font-family:\"Segoe UI\";'>" +
                "<div style='color:#71717a; font-size:15px; font-weight:bold; margin-bottom:5px;'>%s</div>" +
                "<div style='color:%s; font-size:26px; font-weight:bold;'>%s</div>" +
                "</div></html>", title, hexColor, value);
        lbl.setText(html);
    }

    public void thongKe() {
        try {
            if (dcTuNgay.getDate() == null || dcDenNgay.getDate() == null) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            LocalDate tuNgay = dcTuNgay.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate denNgay = dcDenNgay.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

            if (tuNgay.isAfter(denNgay)) {
                JOptionPane.showMessageDialog(this, "Ngày bắt đầu không được lớn hơn ngày kết thúc!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            java.util.List<HoaDonNhapDto> allHoaDon = hoaDonNhapService.findAll();
            
            double tongChiPhi = 0;
            int count = 0;
            
            double[] monthlyCost = new double[12];
            int year = denNgay.getYear();

            for (HoaDonNhapDto hd : allHoaDon) {
                try {
                    LocalDate ngayLap = LocalDate.parse(hd.getNgayLap());
                    if (!ngayLap.isBefore(tuNgay) && !ngayLap.isAfter(denNgay)) {
                        tongChiPhi += hd.getTongTien();
                        count++;
                    }
                    if (ngayLap.getYear() == year) {
                        monthlyCost[ngayLap.getMonthValue() - 1] += hd.getTongTien();
                    }
                } catch (Exception ex) {
                    // Ignore parsing error for single invoice date
                }
            }

            barChartPanel.setTitle("Biểu đồ Nhập Hàng năm " + year);
            barChartPanel.setValues(monthlyCost);

            updateStatCard(lblTongChiPhi, "Tổng Chi Phí", String.format("%,.0f VND", tongChiPhi), new Color(220, 38, 38));
            updateStatCard(lblSoDonNhap, "Số Đơn Nhập", String.valueOf(count), new Color(24, 24, 27));

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Có lỗi xảy ra: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}
