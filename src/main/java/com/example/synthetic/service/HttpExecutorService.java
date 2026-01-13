package com.example.synthetic.service;

//package com.example.monitoring.service;

import com.example.synthetic.model.HttpRequestStep;
import com.example.synthetic.model.StepResult;
import okhttp3.*;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.Instant;

@Service
public class HttpExecutorService {

    private final OkHttpClient client = new OkHttpClient();

    public StepResult executeStep(HttpRequestStep step) {
        Request.Builder builder = new Request.Builder().url(step.getUrl());

        // Add method and body
        if ("POST".equalsIgnoreCase(step.getMethod()) || "PUT".equalsIgnoreCase(step.getMethod())) {
            RequestBody body = RequestBody.create(
                    step.getBody() != null ? step.getBody() : "",
                    MediaType.parse("application/json")
            );
            builder.method(step.getMethod(), body);
        } else {
            builder.method(step.getMethod(), null);
        }

        // Add headers
        if (step.getHeaders() != null) {
            step.getHeaders().forEach(builder::addHeader);
        }

        Request request = builder.build();

        StepResult result = new StepResult();
        result.setStep(step);
        result.setStatus("PENDING");
        result.setCreatedAt(Instant.now());

        try (Response response = client.newCall(request).execute()) {
            result.setLatencyMs(response.receivedResponseAtMillis() - response.sentRequestAtMillis());
            result.setHttpStatus(response.code());
            result.setResponseHeaders(response.headers().toString());
            result.setResponseBody(response.body() != null ? response.body().string() : null);
            result.setStatus(response.isSuccessful() ? "SUCCESS" : "FAIL");
        } catch (IOException e) {
            result.setStatus("FAIL");
            result.setErrorMessage(e.getMessage());
        }

        return result;
    }
}

