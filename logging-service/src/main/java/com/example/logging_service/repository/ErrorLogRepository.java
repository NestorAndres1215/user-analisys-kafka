package com.example.logging_service.repository;

import com.example.logging_service.entity.ErrorLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ErrorLogRepository extends JpaRepository<ErrorLog,String> {
}
