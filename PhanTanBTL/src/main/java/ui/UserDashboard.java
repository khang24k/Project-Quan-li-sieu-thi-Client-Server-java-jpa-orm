package ui;

import dto.NhanVienDto;
import service.NhanVienService;
import service.impl.NhanVienServiceImpl;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class UserDashboard extends JFrame {
    private final NhanVienService nhanVienService = new NhanVienServiceImpl();
    private final NhanVienDto loggedInNhanVien;
    private CardLayout cardLayout;
    private JPanel mainContent;
    private QuanLyHoaDonPanel hoaDonPanel;
    private QuanLyDoanhThuPanel doanhThuPanel;

    public UserDashboard(NhanVienDto nhanVien) {
        this.loggedInNhanVien = nhanVien;

        setTitle("User Dashboard - " + nhanVien.getHoTen());
        setSize(1600, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // Sidebar phẳng tối giản
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(224, 242, 254)); // Sky-100
        sidebar.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(0, 0, 0, 1, new Color(186, 230, 253)), // Sky-200
                new EmptyBorder(30, 15, 30, 15)));
        sidebar.setPreferredSize(new Dimension(280, 0));

        // Logo/Brand trong Sidebar
        JLabel lblBrand = new JLabel("SIÊU THỊ MINI");
        lblBrand.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblBrand.setForeground(new Color(12, 74, 110)); // Sky-900
        lblBrand.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(lblBrand);
        sidebar.add(Box.createRigidArea(new Dimension(0, 60)));

        JButton btnBanHang = createSidebarButton("Bán hàng");
        JButton btnHoaDon = createSidebarButton("Hóa đơn");
        JButton btnDoanhThu = createSidebarButton("Doanh thu");
        JButton btnThongTin = createSidebarButton("Thông tin");

        btnBanHang.addActionListener(e -> openBanHang());
        btnHoaDon.addActionListener(e -> openQuanLyHoaDon());
        btnDoanhThu.addActionListener(e -> openDoanhThu());
        btnThongTin.addActionListener(e -> openThongTinCaNhan());

        sidebar.add(btnBanHang);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(btnHoaDon);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(btnDoanhThu);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(btnThongTin);
        sidebar.add(Box.createVerticalGlue());

        // Header phẳng
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(224, 242, 254)); // Sky-100
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(0, 0, 1, 0, new Color(186, 230, 253)), // Sky-200
                new EmptyBorder(20, 40, 20, 40)));

        JLabel lblTitle = new JLabel("Tổng quan");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(new Color(12, 74, 110)); // Sky-900

        JLabel lblWelcome = new JLabel("Xin chào, " + nhanVien.getHoTen());
        lblWelcome.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lblWelcome.setForeground(new Color(2, 132, 199)); // Sky-600

        headerPanel.add(lblTitle, BorderLayout.WEST);
        headerPanel.add(lblWelcome, BorderLayout.EAST);

        // Main content area
        cardLayout = new CardLayout();
        mainContent = new JPanel(cardLayout);
        mainContent.setBackground(Color.WHITE);

        JPanel emptyPanel = new JPanel();
        emptyPanel.setBackground(Color.WHITE);
        mainContent.add(emptyPanel, "EMPTY");

        QuanLyBanHangPanel banHangPanel = new QuanLyBanHangPanel(loggedInNhanVien);
        mainContent.add(banHangPanel, "BAN_HANG");

        hoaDonPanel = new QuanLyHoaDonPanel();
        mainContent.add(hoaDonPanel, "HOA_DON");

        doanhThuPanel = new QuanLyDoanhThuPanel();
        mainContent.add(doanhThuPanel, "DOANH_THU");

        add(headerPanel, BorderLayout.NORTH);
        add(sidebar, BorderLayout.WEST);
        add(mainContent, BorderLayout.CENTER);
        setVisible(true);
    }

    private JButton createSidebarButton(String text) {
        JButton button = new JButton("  " + text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 18));
        button.setForeground(new Color(12, 74, 110)); // Sky-900
        button.setBackground(new Color(224, 242, 254)); // Sky-100
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(250, 55));

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(new Color(186, 230, 253)); // Sky-200
                button.setForeground(new Color(8, 47, 73)); // Sky-950
            }

            public void mouseExited(MouseEvent evt) {
                button.setBackground(new Color(224, 242, 254)); // Sky-100
                button.setForeground(new Color(12, 74, 110)); // Sky-900
            }
        });
        return button;
    }

    private void openThongTinCaNhan() {
        JDialog dialog = new JDialog(this, "Thông tin cá nhân", true);
        dialog.setSize(420, 380);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridLayout(6, 2, 15, 15));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(25, 25, 25, 25));

        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
        Font valueFont = new Font("Segoe UI", Font.PLAIN, 14);
        Color labelColor = new Color(113, 113, 122);
        Color valueColor = new Color(24, 24, 27);

        String[] labels = { "Mã Nhân Viên:", "Họ Tên:", "Số Điện Thoại:", "Chức Danh:", "Vai Trò:" };
        String[] values = {
                loggedInNhanVien.getMaNhanVien(),
                loggedInNhanVien.getHoTen(),
                loggedInNhanVien.getSoDienThoai(),
                loggedInNhanVien.getChucDanh(),
                loggedInNhanVien.getRole()
        };

        for (int i = 0; i < labels.length; i++) {
            JLabel lblTitle = new JLabel(labels[i]);
            lblTitle.setFont(labelFont);
            lblTitle.setForeground(labelColor);
            panel.add(lblTitle);

            JLabel lblVal = new JLabel(values[i]);
            lblVal.setFont(valueFont);
            lblVal.setForeground(valueColor);
            panel.add(lblVal);
        }

        JButton btnDangXuat = new JButton("Đăng xuất");
        btnDangXuat.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnDangXuat.setBackground(new Color(220, 38, 38)); // Red-600
        btnDangXuat.setForeground(Color.RED);
        btnDangXuat.setFocusPainted(false);
        btnDangXuat.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDangXuat.addActionListener(e -> {
            dialog.dispose();
            logout();
        });

        panel.add(new JLabel()); // Căn lề trống
        panel.add(btnDangXuat);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn đăng xuất?", "Xác nhận",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            SwingUtilities.invokeLater(LoginFrame::new);
        }
    }

    private void openBanHang() {
        cardLayout.show(mainContent, "BAN_HANG");
    }

    private void openQuanLyHoaDon() {
        hoaDonPanel.loadData();
        cardLayout.show(mainContent, "HOA_DON");
    }

    private void openDoanhThu() {
        doanhThuPanel.thongKe();
        cardLayout.show(mainContent, "DOANH_THU");
    }
}
