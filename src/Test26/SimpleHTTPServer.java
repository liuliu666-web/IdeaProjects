package Test26;

import java.io.*;
import java.net.*;
import java.util.*;

public class SimpleHTTPServer {
    private static final int PORT = 8080;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("HTTP 服务器启动，监听端口: " + PORT);
            System.out.println("访问地址: http://localhost:" + PORT);
            System.out.println("支持路径:");
            System.out.println("  /          - 主页");
            System.out.println("  /hello     - 欢迎页面");
            System.out.println("  /time      - 当前时间");
            System.out.println("  /echo?text=xxx - 回显文本");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                new Thread(() -> handleClient(clientSocket)).start();
            }
        } catch (IOException e) {
            System.out.println("服务器异常: " + e.getMessage());
        }
    }

    private static void handleClient(Socket clientSocket) {
        try (
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(clientSocket.getInputStream()));
                PrintWriter out = new PrintWriter(
                        clientSocket.getOutputStream(), true)
        ) {
            // 读取请求
            String requestLine = in.readLine();
            if (requestLine == null) {
                return;
            }

            System.out.println("收到请求: " + requestLine);

            // 解析请求
            String[] requestParts = requestLine.split(" ");
            if (requestParts.length < 2) {
                sendError(out, 400, "Bad Request");
                return;
            }

            String method = requestParts[0];
            String path = requestParts[1];

            // 只处理 GET 请求
            if (!method.equals("GET")) {
                sendError(out, 405, "Method Not Allowed");
                return;
            }

            // 处理请求
            handleGetRequest(path, out, in);

        } catch (IOException e) {
            System.out.println("客户端处理异常: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private static void handleGetRequest(String path, PrintWriter out, BufferedReader in) {
        try {
            // 解析路径和查询参数
            String[] pathParts = path.split("\\?");
            String requestPath = pathParts[0];
            Map<String, String> queryParams = new HashMap<>();

            if (pathParts.length > 1) {
                String[] params = pathParts[1].split("&");
                for (String param : params) {
                    String[] keyValue = param.split("=");
                    if (keyValue.length == 2) {
                        queryParams.put(keyValue[0], URLDecoder.decode(keyValue[1], "UTF-8"));
                    }
                }
            }

            // 根据路径路由到不同的处理器
            switch (requestPath) {
                case "/":
                    sendHomePage(out);
                    break;
                case "/hello":
                    sendHelloPage(out);
                    break;
                case "/time":
                    sendTimePage(out);
                    break;
                case "/echo":
                    sendEchoPage(out, queryParams.get("text"));
                    break;
                case "/headers":
                    sendHeadersPage(out, in);
                    break;
                default:
                    sendError(out, 404, "Not Found");
            }

        } catch (Exception e) {
            sendError(out, 500, "Internal Server Error");
        }
    }

    private static void sendHomePage(PrintWriter out) {
        String html = "<html>" +
                "<head><title>Simple HTTP Server</title></head>" +
                "<body>" +
                "<h1>欢迎使用简单HTTP服务器</h1>" +
                "<p>这是一个使用Java实现的简单HTTP服务器</p>" +
                "<ul>" +
                "<li><a href='/hello'>Hello页面</a></li>" +
                "<li><a href='/time'>当前时间</a></li>" +
                "<li><a href='/echo?text=你好'>回显测试</a></li>" +
                "<li><a href='/headers'>查看请求头</a></li>" +
                "</ul>" +
                "</body></html>";

        sendResponse(out, 200, "OK", "text/html; charset=utf-8", html);
    }

    private static void sendHelloPage(PrintWriter out) {
        String html = "<html>" +
                "<head><title>Hello Page</title></head>" +
                "<body>" +
                "<h1>Hello, World!</h1>" +
                "<p>这是一个简单的HTTP服务器响应</p>" +
                "<a href='/'>返回首页</a>" +
                "</body></html>";

        sendResponse(out, 200, "OK", "text/html; charset=utf-8", html);
    }

    private static void sendTimePage(PrintWriter out) {
        String currentTime = new Date().toString();
        String html = "<html>" +
                "<head><title>Current Time</title></head>" +
                "<body>" +
                "<h1>当前时间</h1>" +
                "<p>" + currentTime + "</p>" +
                "<a href='/'>返回首页</a>" +
                "</body></html>";

        sendResponse(out, 200, "OK", "text/html; charset=utf-8", html);
    }

    private static void sendEchoPage(PrintWriter out, String text) {
        if (text == null || text.isEmpty()) {
            text = "请输入文本";
        }

        String html = "<html>" +
                "<head><title>Echo Page</title></head>" +
                "<body>" +
                "<h1>回显页面</h1>" +
                "<p>你输入的文本是: <strong>" + escapeHtml(text) + "</strong></p>" +
                "<form action='/echo' method='get'>" +
                "<input type='text' name='text' value='" + escapeHtml(text) + "'>" +
                "<input type='submit' value='提交'>" +
                "</form>" +
                "<a href='/'>返回首页</a>" +
                "</body></html>";

        sendResponse(out, 200, "OK", "text/html; charset=utf-8", html);
    }

    private static void sendHeadersPage(PrintWriter out, BufferedReader in) throws IOException {
        StringBuilder headersHtml = new StringBuilder();
        String line;

        // 读取并显示所有请求头
        while ((line = in.readLine()) != null && !line.isEmpty()) {
            headersHtml.append("<tr><td>").append(escapeHtml(line)).append("</td></tr>\n");
        }

        String html = "<html>" +
                "<head><title>Request Headers</title></head>" +
                "<body>" +
                "<h1>请求头信息</h1>" +
                "<table border='1'>" +
                "<tr><th>Header</th></tr>" +
                headersHtml.toString() +
                "</table>" +
                "<a href='/'>返回首页</a>" +
                "</body></html>";

        sendResponse(out, 200, "OK", "text/html; charset=utf-8", html);
    }

    private static void sendResponse(PrintWriter out, int statusCode, String statusText,
                                     String contentType, String content) {
        // 发送HTTP响应头
        out.println("HTTP/1.1 " + statusCode + " " + statusText);
        out.println("Content-Type: " + contentType);
        out.println("Content-Length: " + content.getBytes().length);
        out.println("Connection: close");
        out.println(); // 空行分隔头部和正文
        out.println(content);
    }

    private static void sendError(PrintWriter out, int statusCode, String statusText) {
        String html = "<html>" +
                "<head><title>Error " + statusCode + "</title></head>" +
                "<body>" +
                "<h1>" + statusCode + " - " + statusText + "</h1>" +
                "<a href='/'>返回首页</a>" +
                "</body></html>";

        sendResponse(out, statusCode, statusText, "text/html; charset=utf-8", html);
    }

    private static String escapeHtml(String text) {
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}