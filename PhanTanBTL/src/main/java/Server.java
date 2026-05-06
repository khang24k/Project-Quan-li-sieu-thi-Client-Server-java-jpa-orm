import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        System.out.println("Đang khởi động Server...");
        try (ServerSocket serverSocket = new ServerSocket(9090)) {
            System.out.println("Server đã chạy trên cổng 9090, chờ Client kết nối...");
            
            // Ép Hibernate khởi tạo sớm (Tùy chọn)
            db.JPAUtil.getEntityManager();
            
            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Có Client kết nối: " + socket.getInetAddress().getHostAddress());
                
                // Cấp cho mỗi Client một luồng (Thread) riêng biệt để xử lý
                new Thread(new ClientHandler(socket)).start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
