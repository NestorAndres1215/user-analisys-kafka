package com.na.backend.dto.event;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaLogProducerService {

    private static final String TOPIC = "logs";

    private final KafkaTemplate<String, LogsEvent> kafkaTemplate;

    public KafkaLogProducerService(KafkaTemplate<String, LogsEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishLog(LogsEvent log) {
        kafkaTemplate.send(TOPIC, log);
        System.out.println("📤 Log enviado a Kafka -> " + log);
    }
}