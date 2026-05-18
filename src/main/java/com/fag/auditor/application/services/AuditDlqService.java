package com.fag.auditor.application.services;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fag.auditor.application.ports.in.AuditDlqUseCase;
import com.fag.auditor.application.ports.out.AuditMessageRepository;
import com.fag.auditor.domain.AuditMessage;
import com.fag.auditor.domain.Severity;
import org.springframework.stereotype.Service;

@Service
public class AuditDlqService implements AuditDlqUseCase {

    private final AuditMessageRepository repository;
    private final ObjectMapper objectMapper;

    public AuditDlqService(AuditMessageRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void processDlqMessage(String payload, String queueName) {
        Severity severity = calculateSeverity(payload);
        
        AuditMessage message = new AuditMessage(queueName, payload, severity);
        
        repository.save(message);
    }

    private Severity calculateSeverity(String payload) {
        try {
            JsonNode rootNode = objectMapper.readTree(payload);
            JsonNode orderItemsNode = rootNode.get("orderItems");

            if (orderItemsNode != null && orderItemsNode.isArray()) {
                int totalAmount = 0;
                for (JsonNode itemNode : orderItemsNode) {
                    if (itemNode.has("amount")) {
                        totalAmount += itemNode.get("amount").asInt();
                    }
                }

                if (totalAmount > 100) {
                    return Severity.HIGH;
                } else if (totalAmount >= 50) {
                    return Severity.MEDIUM;
                } else {
                    return Severity.LOW;
                }
            }
        } catch (Exception e) {
            // Se falhar o parse ou não tiver a estrutura esperada,
            // podemos retornar um UNKNOWN ou assumir LOW.
            return Severity.UNKNOWN;
        }

        return Severity.UNKNOWN;
    }
}
