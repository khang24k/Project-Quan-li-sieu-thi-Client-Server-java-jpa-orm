package ui;

import dto.NhanVienDto;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class AdminDashboard extends JFrame {
    private final NhanVienDto loggedInNhanVien;
    private CardLayout cardLayout;
    private JPanel mainContent;

    private QuanLySanPhamPanel sanPhamPanel;
    private QuanLyHoaDonPanel hoaDonPanel;
    private QuanLyNhanVienPanel nhanVienPanel;
    private ThongKePanel thongKePanel;

    public AdminDashboard(NhanVienDto nhanVien) {
        this.loggedInNhanVien = nhanVien;

        setTitle("Admin Dashboard - " + nhanVien.getHoTen());
        setSize(1600, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // Sidebar phẳng tối giản
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(12, 74, 110)); // Sky-900 (Xanh da trời đậm)
        sidebar.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(0, 0, 0, 1, new Color(8, 47, 73)), // Sky-950
                new EmptyBorder(30, 15, 30, 15)));
        sidebar.setPreferredSize(new Dimension(280, 0));

        // Logo/Brand trong Sidebar
        JLabel lblBrand = new JLabel("SIÊU THỊ MINI");
        lblBrand.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblBrand.setForeground(Color.WHITE);
        lblBrand.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(lblBrand);
        sidebar.add(Box.createRigidArea(new Dimension(0, 60)));

        JButton btnSanPham = createSidebarButton("Quản lý sản phẩm");
        JButton btnHoaDon = createSidebarButton("Quản lý hóa đơn");
        JButton btnNhanVien = createSidebarButton("Quản lý nhân viên");
        JButton btnThongKe = createSidebarButton("Thống kê");
        JButton btnThongTin = createSidebarButton("Thông tin");

        btnSanPham.addActionListener(e -> openSanPham());
        btnHoaDon.addActionListener(e -> openHoaDon());
        btnNhanVien.addActionListener(e -> openNhanVien());
        btnThongKe.addActionListener(e -> openThongKe());
        btnThongTin.addActionListener(e -> openThongTinCaNhan());

        sidebar.add(btnSanPham);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(btnHoaDon);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(btnNhanVien);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(btnThongKe);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(btnThongTin);
        sidebar.add(Box.createVerticalGlue());

        // Header phẳng
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(12, 74, 110)); // Sky-900
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(0, 0, 1, 0, new Color(8, 47, 73)), // Sky-950
                new EmptyBorder(20, 40, 20, 40)));

        JLabel lblTitle = new JLabel("Tổng quan Quản trị");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(Color.WHITE);

        JLabel lblWelcome = new JLabel("Quản lý: " + nhanVien.getHoTen());
        lblWelcome.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lblWelcome.setForeground(new Color(224, 242, 254)); // Sky-100

        headerPanel.add(lblTitle, BorderLayout.WEST);
        headerPanel.add(lblWelcome, BorderLayout.EAST);

        // Main content area
        cardLayout = new CardLayout();
        mainContent = new JPanel(cardLayout);
        mainContent.setBackground(Color.WHITE);

        JPanel emptyPanel = new JPanel();
        emptyPanel.setBackground(Color.WHITE);
        mainContent.add(emptyPanel, "EMPTY");

        sanPhamPanel = new QuanLySanPhamPanel();
        mainContent.add(sanPhamPanel, "SAN_PHAM");

        hoaDonPanel = new QuanLyHoaDonPanel();
        mainContent.add(hoaDonPanel, "HOA_DON");

        nhanVienPanel = new QuanLyNhanVienPanel();
        mainContent.add(nhanVienPanel, "NHAN_VIEN");

        thongKePanel = new ThongKePanel();
        mainContent.add(thongKePanel, "THONG_KE");

        add(headerPanel, BorderLayout.NORTH);
        add(sidebar, BorderLayout.WEST);
        add(mainContent, BorderLayout.CENTER);

        // Hiển thị ban đầu
        cardLayout.show(mainContent, "EMPTY");
        setVisible(true);
    }

    private JButton createSidebarButton(String text) {
        JButton button = new JButton("  " + text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 18));
        button.setForeground(new Color(224, 242, 254)); // Sky-100 text
        button.setBackground(new Color(12, 74, 110)); // Sky-900 bg
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(250, 55));

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(new Color(7, 89, 133)); // Sky-800 hover bg
                button.setForeground(Color.WHITE);
            }

            public void mouseExited(MouseEvent evt) {
                button.setBackground(new Color(12, 74, 110)); // Sky-900 bg
                button.setForeground(new Color(224, 242, 254)); // Sky-100 text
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
        btnDangXuat.setBackground(Color.WHITE); 
        btnDangXuat.setForeground(new Color(220, 38, 38)); // Red-600
        btnDangXuat.setFocusPainted(false);
        btnDangXuat.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDangXuat.addActionListener(e -> {
            dialog.dispose();
            logout();
        });
        panel.add(new JLabel()); // Spacer
        panel.add(btnDangXuat);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void logout() {
        this.dispose();
        new LoginFrame().setVisible(true);
    }

    private void openSanPham() {
        cardLayout.show(mainContent, "SAN_PHAM");
    }

    private void openHoaDon() {
        hoaDonPanel.loadData();
        cardLayout.show(mainContent, "HOA_DON");
    }

    private void openNhanVien() {
        cardLayout.show(mainContent, "NHAN_VIEN");
    }

    private void openThongKe() {
        thongKePanel.thongKe();
        cardLayout.show(mainContent, "THONG_KE");
    }
}
