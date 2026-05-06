package ui;

import dto.NhanVienDto;
import service.NhanVienService;
import service.impl.NhanVienServiceImpl;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class LoginFrame extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private final NhanVienService nhanVienService = new NhanVienServiceImpl();

    public LoginFrame() {
        setTitle("Đăng nhập");
        setSize(400, 460);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Nền trắng tinh tế, tối giản
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(40, 40, 40, 40));
        setContentPane(mainPanel);

        // Header
        JLabel lblTitle = new JLabel("ĐĂNG NHẬP");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(new Color(24, 24, 27)); // Zinc-900 (Màu xám đậm gần đen)
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSubTitle = new JLabel("Hệ thống Quản lý Siêu thị");
        lblSubTitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubTitle.setForeground(new Color(113, 113, 122)); // Zinc-500
        lblSubTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Form panel
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.setMaximumSize(new Dimension(320, 160));

        JLabel lblUsername = new JLabel("Mã nhân viên");
        lblUsername.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblUsername.setForeground(new Color(82, 82, 91)); // Zinc-600
        lblUsername.setAlignmentX(Component.LEFT_ALIGNMENT);

        txtUsername = createTextField();
        txtUsername.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblPassword = new JLabel("Mật khẩu");
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblPassword.setForeground(new Color(82, 82, 91)); // Zinc-600
        lblPassword.setAlignmentX(Component.LEFT_ALIGNMENT);

        txtPassword = createPasswordField();
        txtPassword.setAlignmentX(Component.LEFT_ALIGNMENT);

        formPanel.add(lblUsername);
        formPanel.add(Box.createRigidArea(new Dimension(0, 6)));
        formPanel.add(txtUsername);
        formPanel.add(Box.createRigidArea(new Dimension(0, 18)));
        formPanel.add(lblPassword);
        formPanel.add(Box.createRigidArea(new Dimension(0, 6)));
        formPanel.add(txtPassword);

        // Button đăng nhập phong cách phẳng
        btnLogin = new JButton("Đăng nhập");
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setBackground(new Color(24, 24, 27)); // Zinc-900 (Đen tuyền hiện đại)
        btnLogin.setFocusPainted(false);
        btnLogin.setBorderPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogin.setMaximumSize(new Dimension(320, 45));

        btnLogin.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                btnLogin.setBackground(new Color(63, 63, 70)); // Zinc-700 (Xám nhạt hơn khi hover)
            }
            public void mouseExited(MouseEvent evt) {
                btnLogin.setBackground(new Color(24, 24, 27)); 
            }
        });

        btnLogin.addActionListener(e -> login());

        // Lắp ráp các thành phần
        mainPanel.add(Box.createVerticalGlue());
        mainPanel.add(lblTitle);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        mainPanel.add(lblSubTitle);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 40)));
        mainPanel.add(formPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        mainPanel.add(btnLogin);
        mainPanel.add(Box.createVerticalGlue());

        setVisible(true);
    }

    private JTextField createTextField() {
        JTextField txt = new JTextField();
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txt.setBackground(new Color(250, 250, 250)); // Nền xám rất nhạt
        txt.setForeground(new Color(24, 24, 27));
        txt.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(228, 228, 231), 1), // Viền xám mảnh
                new EmptyBorder(10, 12, 10, 12) // Padding cho chữ không sát lề
        ));
        txt.setMaximumSize(new Dimension(320, 42));
        return txt;
    }

    private JPasswordField createPasswordField() {
        JPasswordField txt = new JPasswordField();
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txt.setBackground(new Color(250, 250, 250)); 
        txt.setForeground(new Color(24, 24, 27));
        txt.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(228, 228, 231), 1), 
                new EmptyBorder(10, 12, 10, 12)
        ));
        txt.setMaximumSize(new Dimension(320, 42));
        return txt;
    }

    private void login() {
        try {
            String username = txtUsername.getText().trim();
            String password = new String(txtPassword.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ mã nhân viên và mật khẩu.", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            NhanVienDto nhanVien = nhanVienService.findByUsernameAndPassword(username, password);
            if (nhanVien != null) {
                if ("ADMIN".equalsIgnoreCase(nhanVien.getRole())) {
                    new AdminDashboard(nhanVien);
                } else {
                    new UserDashboard(nhanVien);
                }
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Sai mã nhân viên hoặc mật khẩu!", "Lỗi đăng nhập", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi kết nối hệ thống!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}
