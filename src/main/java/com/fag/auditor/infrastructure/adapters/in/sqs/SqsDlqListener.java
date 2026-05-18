package com.fag.auditor.infrastructure.adapters.in.sqs;

import com.fag.auditor.application.ports.in.AuditDlqUseCase;
import io.awspring.cloud.sqs.annotation.SqsListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class SqsDlqListener {

    private static final Logger log = LoggerFactory.getLogger(SqsDlqListener.class);
    private final AuditDlqUseCase useCase;

    public SqsDlqListener(AuditDlqUseCase useCase) {
        this.useCase = useCase;
    }

    @SqsListener("${queue.dlq.name}")
    public void receiveDlqMessage(String payload, @Header(value = "LogicalResourceId", required = false) String logicalQueueName) {
        log.info("Mensagem recebida da DLQ: {}", payload);
        
        String queueName = logicalQueueName != null ? logicalQueueName : "UnknownQueue_DLQ";
        
        useCase.processDlqMessage(payload, queueName);
        
        log.info("Mensagem da DLQ processada e auditada com sucesso.");
    }
}
