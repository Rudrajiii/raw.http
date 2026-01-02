package com.raw.httpserver.http;

public class httpRequest {
    private final String method;
    private final String path;
    private final String version;

    public httpRequest(String method, String path, String version) {
        this.method = method;
        this.path = path;
        this.version = version;
    }

    public String getMethod() { return method; }
    public String getPath() { return path; }
    public String getVersion() { return version; }
}
