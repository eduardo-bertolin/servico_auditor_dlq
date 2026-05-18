package com.fag.auditor.domain;

import java.time.OffsetDateTime;
import java.util.UUID;

public class AuditMessage {
    
    private String errorId;
    private String queueName;
    private String payload;
    private OffsetDateTime timestamp;
    private String status;
    private Severity severity;

    public AuditMessage(String queueName, String payload, Severity severity) {
        this.errorId = UUID.randomUUID().toString();
        this.queueName = queueName;
        this.payload = payload;
        this.timestamp = OffsetDateTime.now();
        this.status = "PENDING_ANALYSIS";
        this.severity = severity;
    }

    // Getters and Setters

    public String getErrorId() {
        return errorId;
    }

    public void setErrorId(String errorId) {
        this.errorId = errorId;
    }

    public String getQueueName() {
        return queueName;
    }

    public void setQueueName(String queueName) {
        this.queueName = queueName;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public OffsetDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(OffsetDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Severity getSeverity() {
        return severity;
    }

    public void setSeverity(Severity severity) {
        this.severity = severity;
    }
}
