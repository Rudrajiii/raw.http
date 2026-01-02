package com.raw.httpserver.http;

import java.io.BufferedReader;
import java.io.IOException;

public class httpParser {

    public static httpRequest parseReq(BufferedReader in) throws IOException {
        String reqLine = in.readLine();
        if (reqLine == null)
            return null;

        String[] parts = reqLine.split(" ");
        String method = parts[0];
        String path = parts[1];
        String version = parts[2];

        // System.out.println(
        //         "\n" + "Method: " + method + "\n" +
        //         "Path: " + path + "\n" +
        //         "Version: " + version + "\n"
        //     );

        String line;
        // prints clint bytes -> text info
        while ((line = in.readLine()) != null && !line.isEmpty()) {}

        return new httpRequest(method, path, version);
    }
}
