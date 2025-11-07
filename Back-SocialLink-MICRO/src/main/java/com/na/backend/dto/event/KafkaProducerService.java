package com.na.backend.dto.event;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private static final String TOPIC = "user-events-topic";

    private final KafkaTemplate<String, UserEvent> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, UserEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishEvent(UserEvent event) {
        kafkaTemplate.send(TOPIC, event.getUserId(), event);
        System.out.println("📤 Evento enviado a Kafka -> " + event);
    }
}
