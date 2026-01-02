package com.raw.httpserver.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Socket;

import com.raw.httpserver.http.httpParser;
import com.raw.httpserver.http.httpRequest;
import com.raw.httpserver.http.httpResponse;

public class clientHandler {
    private final Socket clientsocket;

    public clientHandler(Socket clientsocket) {
        this.clientsocket = clientsocket;
    }

    public static void printRawBytes(InputStream rawin) throws IOException {
            byte[] buffer = new byte[1024];
            int bytesRead = rawin.read(buffer);
            
            System.out.println("fetching raw bytes...");
            for(int b = 0 ; b < bytesRead ; b++){
                System.out.printf("%02X " , buffer[b]);
            }
    }

    public void handle() throws IOException {
        InputStream inp = clientsocket.getInputStream();

        BufferedReader in = new BufferedReader(
                new InputStreamReader(inp));

        OutputStream out = clientsocket.getOutputStream();

        // read and parse a http req
        httpRequest request = httpParser.parseReq(in);
        if(request == null){
            clientsocket.close();
            return;
        }

        System.out.println(request.getMethod() + " " + request.getPath());

        // write back some response 
        httpResponse response = new httpResponse(
            200,
            "Hello from java HTTP server :/"
        );
        response.write(out);

        clientsocket.close();
    }
}
