package com.example.logging_service.repository;


import com.example.logging_service.entity.LogEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LogEventRepository extends JpaRepository<LogEventEntity,String> {
}
