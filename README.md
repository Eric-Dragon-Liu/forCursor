# Java 简单 TCP 客户端/服务器

这是一个基于 Java Socket 的简单 TCP 示例：

- 服务器默认监听 `8080` 端口，并可同时处理多个客户端。
- 客户端从控制台读取消息，服务器收到后将消息回传。
- 输入 `quit` 后，服务器回复“再见”并关闭本次连接。
- 客户端与服务器统一使用 UTF-8 编码。

## 环境要求

- JDK 8 或更高版本
- Maven 3（也可以直接使用 `javac`）

## 编译

```bash
mvn package
```

## 运行

先启动服务器：

```bash
java -cp target/classes com.example.tcp.TcpServer
```

再打开另一个终端启动客户端：

```bash
java -cp target/classes com.example.tcp.TcpClient
```

服务器端口和客户端连接地址也可以通过参数指定：

```bash
java -cp target/classes com.example.tcp.TcpServer 9000
java -cp target/classes com.example.tcp.TcpClient 127.0.0.1 9000
```

交互示例：

```text
请输入消息，输入 quit 退出。
你好
服务器收到: 你好
quit
再见
```
