package ui;

import javax.swing.*;
import java.awt.*;

public class ThongKePanel extends JPanel {
    private JTabbedPane tabbedPane;
    private QuanLyDoanhThuPanel doanhThuPanel;
    private ThongKeNhapPanel nhapPanel;

    public ThongKePanel() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 16));
        tabbedPane.setBackground(Color.WHITE);
        tabbedPane.setForeground(new Color(24, 24, 27));

        doanhThuPanel = new QuanLyDoanhThuPanel();
        nhapPanel = new ThongKeNhapPanel();

        tabbedPane.addTab("Thống Kê Doanh Thu", doanhThuPanel);
        tabbedPane.addTab("Thống Kê Nhập Hàng", nhapPanel);

        add(tabbedPane, BorderLayout.CENTER);
    }

    public void thongKe() {
        doanhThuPanel.thongKe();
        nhapPanel.thongKe();
    }
}
