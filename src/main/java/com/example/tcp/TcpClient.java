package com.example.tcp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * 简单的交互式 TCP 客户端。
 */
public final class TcpClient {
    private static final String DEFAULT_HOST = "127.0.0.1";
    private static final int DEFAULT_PORT = 8080;

    private TcpClient() {
    }

    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : DEFAULT_HOST;
        int port = parsePort(args);

        try (Socket socket = new Socket(host, port);
             BufferedReader serverReader = new BufferedReader(new InputStreamReader(
                     socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter serverWriter = new PrintWriter(new OutputStreamWriter(
                     socket.getOutputStream(), StandardCharsets.UTF_8), true);
             BufferedReader consoleReader = new BufferedReader(new InputStreamReader(
                     System.in, StandardCharsets.UTF_8))) {

            System.out.println("已连接到 " + host + ":" + port);
            System.out.println("请输入消息，输入 quit 退出。");

            String message;
            while ((message = consoleReader.readLine()) != null) {
                serverWriter.println(message);

                String response = serverReader.readLine();
                if (response == null) {
                    System.out.println("服务器已断开连接。");
                    break;
                }
                System.out.println(response);

                if ("quit".equalsIgnoreCase(message.trim())) {
                    break;
                }
            }
        } catch (IOException e) {
            System.err.println("客户端错误: " + e.getMessage());
        }
    }

    private static int parsePort(String[] args) {
        if (args.length < 2) {
            return DEFAULT_PORT;
        }

        try {
            int port = Integer.parseInt(args[1]);
            if (port < 1 || port > 65535) {
                throw new IllegalArgumentException("端口必须在 1 到 65535 之间");
            }
            return port;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("端口必须是整数: " + args[1], e);
        }
    }
}
