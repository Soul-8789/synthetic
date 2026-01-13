package com.example.synthetic.model;

import jakarta.persistence.*;
import java.util.Map;
import java.util.UUID;

/**
 * Represents one HTTP request step in a synthetic monitor.
 * This is the core building block for single-step and multi-step monitors.
 */
@Entity
@Table(name = "http_request_steps")
public class HttpRequestStep {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String name; // Friendly name for the step

    @Column(nullable = false)
    private String method; // GET, POST, PUT, DELETE, etc.

    @Column(nullable = false)
    private String url; // Target endpoint

    @ElementCollection
    @CollectionTable(name = "http_step_headers", joinColumns = @JoinColumn(name = "step_id"))
    @MapKeyColumn(name = "header_name")
    @Column(name = "header_value")
    private Map<String, String> headers;

    @ElementCollection
    @CollectionTable(name = "http_step_params", joinColumns = @JoinColumn(name = "step_id"))
    @MapKeyColumn(name = "param_name")
    @Column(name = "param_value")
    private Map<String, String> params;

    @Lob
    private String body; // Request body (JSON, XML, etc.)

    @Column(nullable = false)
    private String authType; // NONE, BASIC, BEARER, API_KEY

    @Column
    private String authSecretRef; // Reference to secret storage

    @Column
    private Integer timeoutMs; // Per-step timeout

    @Column
    private Integer maxRetries; // Retry attempts

    @Column
    private Boolean continueOnFail; // Whether to continue workflow if this step fails

    // 🔗 Back-reference to Monitor (fixes the mapping error)
    @ManyToOne
    @JoinColumn(name = "monitor_id", nullable = false)
    private Monitor monitor;

    // --- Constructors ---
    public HttpRequestStep() {}

    public HttpRequestStep(String name, String method, String url) {
        this.name = name;
        this.method = method;
        this.url = url;
    }

    // --- Getters and Setters ---
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public void setHeaders(Map<String, String> headers) {
        this.headers = headers;
    }

    public Map<String, String> getParams() {
        return params;
    }

    public void setParams(Map<String, String> params) {
        this.params = params;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getAuthType() {
        return authType;
    }

    public void setAuthType(String authType) {
        this.authType = authType;
    }

    public String getAuthSecretRef() {
        return authSecretRef;
    }

    public void setAuthSecretRef(String authSecretRef) {
        this.authSecretRef = authSecretRef;
    }

    public Integer getTimeoutMs() {
        return timeoutMs;
    }

    public void setTimeoutMs(Integer timeoutMs) {
        this.timeoutMs = timeoutMs;
    }

    public Integer getMaxRetries() {
        return maxRetries;
    }

    public void setMaxRetries(Integer maxRetries) {
        this.maxRetries = maxRetries;
    }

    public Boolean getContinueOnFail() {
        return continueOnFail;
    }

    public void setContinueOnFail(Boolean continueOnFail) {
        this.continueOnFail = continueOnFail;
    }

    public Monitor getMonitor() {
        return monitor;
    }

    public void setMonitor(Monitor monitor) {
        this.monitor = monitor;
    }
}
