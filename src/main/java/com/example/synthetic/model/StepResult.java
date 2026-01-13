package com.example.synthetic.model;



import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

/**
 * Represents the outcome of a single HTTP request step
 * during a monitor execution.
 */
@Entity
@Table(name = "step_results")
public class StepResult {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "execution_id", nullable = false)
    private Execution execution; // The execution this result belongs to

    @ManyToOne
    @JoinColumn(name = "step_id", nullable = false)
    private HttpRequestStep step; // The step definition

    @Column(nullable = false)
    private String status;
    // SUCCESS, FAIL, SKIPPED, RETRY_EXHAUSTED

    @Column
    private Integer attemptCount; // Number of retries attempted

    @Column
    private Long latencyMs; // Response time

    @Column
    private Integer httpStatus; // HTTP response code

    @Lob
    private String responseHeaders; // Snapshot of headers (JSON string)

    @Lob
    private String responseBody; // Truncated body snapshot

    @Lob
    private String assertionResults; // JSON string of assertion outcomes

    @Column
    private String errorMessage; // If failed

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    // --- Constructors ---
    public StepResult() {}

    public StepResult(Execution execution, HttpRequestStep step, String status) {
        this.execution = execution;
        this.step = step;
        this.status = status;
    }

    // --- Getters and Setters ---
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Execution getExecution() {
        return execution;
    }

    public void setExecution(Execution execution) {
        this.execution = execution;
    }

    public HttpRequestStep getStep() {
        return step;
    }

    public void setStep(HttpRequestStep step) {
        this.step = step;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getAttemptCount() {
        return attemptCount;
    }

    public void setAttemptCount(Integer attemptCount) {
        this.attemptCount = attemptCount;
    }

    public Long getLatencyMs() {
        return latencyMs;
    }

    public void setLatencyMs(Long latencyMs) {
        this.latencyMs = latencyMs;
    }

    public Integer getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(Integer httpStatus) {
        this.httpStatus = httpStatus;
    }

    public String getResponseHeaders() {
        return responseHeaders;
    }

    public void setResponseHeaders(String responseHeaders) {
        this.responseHeaders = responseHeaders;
    }

    public String getResponseBody() {
        return responseBody;
    }

    public void setResponseBody(String responseBody) {
        this.responseBody = responseBody;
    }

    public String getAssertionResults() {
        return assertionResults;
    }

    public void setAssertionResults(String assertionResults) {
        this.assertionResults = assertionResults;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
