package Test21;
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TCPClient {

    public static void main(String[] args) {
        String serverAddress = "localhost"; // 服务器地址
        int port = 8888; // 服务器端口

        try (
                // 连接服务器
                Socket socket = new Socket(serverAddress, port);
                // 获取输入输出流
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(
                        socket.getOutputStream(), true);
                Scanner scanner = new Scanner(System.in)
        ) {
            System.out.println("已连接到服务器: " + serverAddress + ":" + port);
            System.out.println("输入 'exit' 退出");

            String userInput;

            while (true) {
                // 读取用户输入
                System.out.print("请输入消息: ");
                userInput = scanner.nextLine();

                if (userInput == null || userInput.isEmpty()) {
                    continue;
                }

                // 发送消息到服务器
                out.println(userInput);

                if ("exit".equalsIgnoreCase(userInput)) {
                    System.out.println("正在断开连接...");
                    break;
                }

                // 接收服务器响应
                String serverResponse = in.readLine();
                if (serverResponse != null) {
                    System.out.println(serverResponse);
                }
            }

        } catch (UnknownHostException e) {
            System.out.println("找不到服务器: " + serverAddress);
        } catch (IOException e) {
            System.out.println("连接异常: " + e.getMessage());
        }
    }
}