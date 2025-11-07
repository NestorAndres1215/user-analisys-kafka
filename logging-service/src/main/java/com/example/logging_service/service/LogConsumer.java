package com.example.logging_service.service;



import com.example.logging_service.dto.LogsEvent;
import com.example.logging_service.entity.ErrorLog;

import com.example.logging_service.entity.LogEventEntity;
import com.example.logging_service.repository.ErrorLogRepository;
import com.example.logging_service.repository.LogEventRepository;
import org.apache.juli.logging.Log;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class LogConsumer {

    private final LogEventRepository logEventRepository;
    private final ErrorLogRepository errorLogRepository;

    public LogConsumer(LogEventRepository logEventRepository, ErrorLogRepository errorLogRepository) {
        this.logEventRepository = logEventRepository;
        this.errorLogRepository = errorLogRepository;
    }

    @KafkaListener(topics = "logs", groupId = "logging-service-group", containerFactory = "logEventKafkaListenerFactory")
    public void consume(LogsEvent log) {

        System.out.print(log);
       if ("ERROR".equalsIgnoreCase(log.getNivel())) {
           erroLogs(log);
        } else {

            /*LogEventEntity normal = new LogEventEntity();
            mapLogEventToEntity(log, normal);
            logEventRepository.save(normal);*/
        } /**/
        System.out.println("📥 Log recibido y guardado -> " + log);
    }
    private void erroLogs(LogsEvent log) {
        ErrorLog error = new ErrorLog();
        error.setCodigo(UUID.randomUUID().toString());
        error.setCodigoUsuario(log.getCodigoUsuario());
        error.setUsuario(log.getUsuario());
        error.setRol(log.getRol());
        error.setServicio(log.getServicio());
        error.setAccion(log.getAccion());
        error.setNivel(log.getNivel());
        error.setMensaje(log.getMensaje());
        error.setFecha(log.getFecha());
        errorLogRepository.save(error);
    }


    private void mapLogEventToEntity(LogsEvent log, Object entity) {
        if (entity instanceof LogEventEntity normal) {
            normal.setCodigoUsuario(log.getCodigoUsuario());
            normal.setUsuario(log.getUsuario());
            normal.setRol(log.getRol());
            normal.setServicio(log.getServicio());
            normal.setAccion(log.getAccion());
            normal.setNivel(log.getNivel());
            normal.setMensaje(log.getMensaje());
            normal.setFecha(log.getFecha());
        } else if (entity instanceof ErrorLog error) {
            error.setCodigoUsuario(log.getCodigoUsuario());
            error.setUsuario(log.getUsuario());
            error.setRol(log.getRol());
            error.setServicio(log.getServicio());
            error.setAccion(log.getAccion());
            error.setNivel(log.getNivel());
            error.setMensaje(log.getMensaje());
            error.setFecha(log.getFecha());
        }
    }
}
