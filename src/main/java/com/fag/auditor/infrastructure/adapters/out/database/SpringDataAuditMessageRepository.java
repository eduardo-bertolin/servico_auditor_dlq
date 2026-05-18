package com.fag.auditor.infrastructure.adapters.out.database;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataAuditMessageRepository extends JpaRepository<AuditMessageEntity, String> {
}
