package com.example.analysis_service.service;

import com.example.analysis_service.entity.UserEvent;
import com.example.analysis_service.repository.UserEventRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private final UserEventRepository userEventRepository;
    private final EstadisticaService estadisticaService;

    public KafkaConsumerService(UserEventRepository userEventRepository,
                                EstadisticaService estadisticaService) {
        this.userEventRepository = userEventRepository;
        this.estadisticaService = estadisticaService;
    }

    @KafkaListener(topics = "user-events-topic", groupId = "user-events-group", containerFactory = "userEventKafkaListenerContainerFactory")
    public void consume(UserEvent event) {
        System.out.println("📥 Evento recibido desde Kafka -> " + event);

        // Guardar evento en la BD
        userEventRepository.save(event);
        estadisticaService.recalcularEstadisticas();
    }
}