package com.raw.httpserver.server;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class tcpServer {
    private final int port;

    public tcpServer(int port){
        this.port = port;
    }

    public void start() throws IOException {
        try (ServerSocket serversocket = new ServerSocket(port)) {
            System.out.println("Server Listening On Port : "+ port);
            System.out.println("[server-socket] : "+ serversocket);

            while(true){
                Socket clientsocket = serversocket.accept();
                System.out.println("New Client Connected: "+ clientsocket);

                new clientHandler(clientsocket).handle();
            }
        }
    }
}
