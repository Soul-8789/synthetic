package com.example.synthetic.dto;

import java.util.UUID;

public class HttpRequestStepDTO {
    private UUID id;
    private String name;
    private String method;
    private String url;

    public HttpRequestStepDTO(UUID id, String name, String method, String url) {
        this.id = id;
        this.name = name;
        this.method = method;
        this.url = url;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getMethod() { return method; }
    public String getUrl() { return url; }
}
