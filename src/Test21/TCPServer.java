package Test21;
import java.io.*;
import java.net.*;

public class TCPServer {

    public static void main(String[] args) {
        int port = 8888; // 服务器端口

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("服务器启动，监听端口: " + port);

            while (true) {
                // 等待客户端连接
                Socket clientSocket = serverSocket.accept();
                System.out.println("客户端连接成功: " + clientSocket.getInetAddress());

                // 为每个客户端创建新线程处理
                new ClientHandler(clientSocket).start();
            }

        } catch (IOException e) {
            System.out.println("服务器异常: " + e.getMessage());
        }
    }

    // 客户端处理线程
    static class ClientHandler extends Thread {
        private Socket clientSocket;

        public ClientHandler(Socket socket) {
            this.clientSocket = socket;
        }

        @Override
        public void run() {
            try (
                    // 获取输入输出流
                    BufferedReader in = new BufferedReader(
                            new InputStreamReader(clientSocket.getInputStream()));
                    PrintWriter out = new PrintWriter(
                            clientSocket.getOutputStream(), true)
            ) {
                String clientMessage;

                // 读取客户端消息
                while ((clientMessage = in.readLine()) != null) {
                    System.out.println("收到客户端消息: " + clientMessage);

                    if ("exit".equalsIgnoreCase(clientMessage)) {
                        System.out.println("客户端请求断开连接");
                        break;
                    }

                    // 发送响应
                    String response = "服务器回复: " + clientMessage;
                    out.println(response);
                    System.out.println("发送响应: " + response);
                }

            } catch (IOException e) {
                System.out.println("客户端处理异常: " + e.getMessage());
            } finally {
                try {
                    clientSocket.close();
                    System.out.println("客户端连接已关闭");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
