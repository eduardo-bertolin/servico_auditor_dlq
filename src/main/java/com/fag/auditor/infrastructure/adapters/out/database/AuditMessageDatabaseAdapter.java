package com.fag.auditor.infrastructure.adapters.out.database;

import com.fag.auditor.application.ports.out.AuditMessageRepository;
import com.fag.auditor.domain.AuditMessage;
import org.springframework.stereotype.Component;

@Component
public class AuditMessageDatabaseAdapter implements AuditMessageRepository {

    private final SpringDataAuditMessageRepository springDataRepository;

    public AuditMessageDatabaseAdapter(SpringDataAuditMessageRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }

    @Override
    public void save(AuditMessage auditMessage) {
        AuditMessageEntity entity = new AuditMessageEntity();
        entity.setErrorId(auditMessage.getErrorId());
        entity.setQueueName(auditMessage.getQueueName());
        entity.setPayload(auditMessage.getPayload());
        entity.setTimestamp(auditMessage.getTimestamp());
        entity.setStatus(auditMessage.getStatus());
        entity.setSeverity(auditMessage.getSeverity() != null ? auditMessage.getSeverity().name() : "UNKNOWN");
        
        springDataRepository.save(entity);
    }
}
