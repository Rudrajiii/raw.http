package com.raw.httpserver;
import java.io.IOException;
import com.raw.httpserver.server.tcpServer;

public class Main {
    public static void main(String[] args) throws IOException{
        int PORT = 9000;
        tcpServer server = new tcpServer(PORT);
        server.start();
    }
}
