package com.example.analysis_service.repository;

import com.example.analysis_service.entity.EstadisticasPais;
import com.example.analysis_service.entity.EstadisticasVerificacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EstadisticasVerificacionRepository  extends JpaRepository<EstadisticasVerificacion,String> {
    Optional<EstadisticasVerificacion> findByVerificacion(String verificacion);
}
