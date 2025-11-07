package com.example.analysis_service.repository;

import com.example.analysis_service.entity.EstadisticasSemana;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EstadisticasSemanaRepository extends JpaRepository<EstadisticasSemana, String> {

    // Buscar por número de semana y año (ej: 32, 2025)
    Optional<EstadisticasSemana> findByNumeroSemanaAndMesAnio(Integer numeroSemana, String mesAnio);

    // Obtener la última semana registrada (para calcular % cambio)
    Optional<EstadisticasSemana> findTopByOrderByNumeroSemanaDesc();

}