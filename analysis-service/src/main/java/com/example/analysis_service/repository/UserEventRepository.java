package com.example.analysis_service.repository;

import com.example.analysis_service.entity.UserEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface UserEventRepository extends JpaRepository<UserEvent, Long> {
    List<UserEvent> findByFechaRegistroBetween(LocalDate inicio, LocalDate fin);
}