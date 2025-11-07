package com.example.analysis_service.repository;

import com.example.analysis_service.entity.EstadisticasEstado;
import com.example.analysis_service.entity.EstadisticasGenero;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EstadisticasEstadoRepository extends JpaRepository<EstadisticasEstado,String> {

    Optional<EstadisticasEstado> findByEstado(String estado);

}
