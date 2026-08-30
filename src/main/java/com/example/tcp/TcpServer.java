package com.example.tcp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 简单的多客户端 TCP 回显服务器。
 */
public final class TcpServer {
    private static final int DEFAULT_PORT = 8080;

    private TcpServer() {
    }

    public static void main(String[] args) {
        int port = parsePort(args);
        ExecutorService clientPool = Executors.newCachedThreadPool();

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("TCP 服务器已启动，监听端口 " + port);

            while (true) {
                Socket client = serverSocket.accept();
                clientPool.execute(() -> handleClient(client));
            }
        } catch (IOException e) {
            System.err.println("服务器错误: " + e.getMessage());
        } finally {
            clientPool.shutdown();
        }
    }

    private static void handleClient(Socket client) {
        String address = client.getRemoteSocketAddress().toString();
        System.out.println("客户端已连接: " + address);

        try (Socket socket = client;
             BufferedReader reader = new BufferedReader(new InputStreamReader(
                     socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter writer = new PrintWriter(new OutputStreamWriter(
                     socket.getOutputStream(), StandardCharsets.UTF_8), true)) {

            String message;
            while ((message = reader.readLine()) != null) {
                System.out.println(address + " -> " + message);

                if ("quit".equalsIgnoreCase(message.trim())) {
                    writer.println("再见");
                    break;
                }

                writer.println("服务器收到: " + message);
            }
        } catch (IOException e) {
            System.err.println("与客户端通信失败 " + address + ": " + e.getMessage());
        } finally {
            System.out.println("客户端已断开: " + address);
        }
    }

    private static int parsePort(String[] args) {
        if (args.length == 0) {
            return DEFAULT_PORT;
        }

        try {
            int port = Integer.parseInt(args[0]);
            if (port < 1 || port > 65535) {
                throw new IllegalArgumentException("端口必须在 1 到 65535 之间");
            }
            return port;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("端口必须是整数: " + args[0], e);
        }
    }
}
