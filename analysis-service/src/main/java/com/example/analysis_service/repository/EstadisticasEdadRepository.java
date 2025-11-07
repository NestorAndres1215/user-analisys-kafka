package com.example.analysis_service.repository;

import com.example.analysis_service.entity.EstadisticasEdad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EstadisticasEdadRepository extends JpaRepository<EstadisticasEdad,String> {
    Optional<EstadisticasEdad> findByRangoEdad(String rangoEdad);
}
