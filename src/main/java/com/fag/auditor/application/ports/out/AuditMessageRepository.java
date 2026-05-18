package com.fag.auditor.application.ports.out;

import com.fag.auditor.domain.AuditMessage;

public interface AuditMessageRepository {
    void save(AuditMessage auditMessage);
}
