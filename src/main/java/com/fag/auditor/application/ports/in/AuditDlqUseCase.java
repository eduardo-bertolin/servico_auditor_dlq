package com.fag.auditor.application.ports.in;

public interface AuditDlqUseCase {
    void processDlqMessage(String payload, String queueName);
}
