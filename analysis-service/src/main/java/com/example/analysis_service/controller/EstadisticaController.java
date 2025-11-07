package com.example.analysis_service.controller;

import com.example.analysis_service.entity.UserStatistics;
import com.example.analysis_service.repository.UserStatisticsRepository;
import com.example.analysis_service.service.EstadisticaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/estadisticas")
public class EstadisticaController {

    private final EstadisticaService estadisticaService;
    private final UserStatisticsRepository statisticsRepository;

    public EstadisticaController(EstadisticaService estadisticaService,
                                 UserStatisticsRepository statisticsRepository) {
        this.estadisticaService = estadisticaService;
        this.statisticsRepository = statisticsRepository;
    }

    /**
     * 📊 Recalcular estadísticas y guardarlas en la BD
     */


    /**
     * 📊 Obtener la última estadística calculada
     */
    @GetMapping("/ultima")
    public UserStatistics getUltima() {
        return statisticsRepository.findTopByOrderByUltimaActualizacionDesc()
                .orElseThrow(() -> new RuntimeException("❌ No hay estadísticas calculadas aún"));
    }
}