package com.raw.httpserver.http;

import java.io.IOException;
import java.io.OutputStream;

public class httpResponse {
    private final int status;
    private final String body;

    public httpResponse(int status , String body){
        this.status = status;
        this.body = body;
    }

    public void write(OutputStream out) throws IOException {
        String response =
            "HTTP/1.1 " + status + " OK\r\n" +
            "Content-Type: text/plain\r\n" +
            "Content-Length: " + body.length() + "\r\n" +
            "\r\n" +
            body;

        out.write(response.getBytes());
        out.flush();
    }
}
