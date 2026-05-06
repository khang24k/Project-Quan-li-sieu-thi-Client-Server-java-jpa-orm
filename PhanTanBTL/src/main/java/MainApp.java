import ui.LoginFrame;
import javax.swing.*;

public class MainApp {
    public static void main(String[] args) {
        // Set Look and Feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Khởi chạy UI trên Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            System.out.println("Khởi động hệ thống Quản lý Siêu thị...");
            new LoginFrame();
        });
    }
}
