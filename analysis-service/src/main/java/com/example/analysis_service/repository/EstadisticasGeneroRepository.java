package com.example.analysis_service.repository;


import com.example.analysis_service.entity.EstadisticasEdad;
import com.example.analysis_service.entity.EstadisticasGenero;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EstadisticasGeneroRepository extends JpaRepository<EstadisticasGenero,String> {
    Optional<EstadisticasGenero> findByGenero(String genero);
}
