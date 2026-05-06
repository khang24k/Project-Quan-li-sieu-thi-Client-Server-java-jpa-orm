package network;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class SocketManager {
    private static SocketManager instance;
    private ObjectOutputStream out;
    private ObjectInputStream in;

    private SocketManager() {
        try {
            Socket socket = new Socket("localhost", 9090);
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());
        } catch (Exception e) {
            System.err.println("Không thể kết nối đến Server: " + e.getMessage());
        }
    }

    public static SocketManager getInstance() {
        if (instance == null) {
            instance = new SocketManager();
        }
        return instance;
    }

    public Response sendRequest(Request request) throws Exception {
        out.writeObject(request);
        out.flush();
        return (Response) in.readObject();
    }
}
