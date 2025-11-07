package com.na.backend.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.na.backend.security.entity.Login;
import java.util.Optional;

@Repository
public interface LoginRepository extends JpaRepository<Login, String> {

    Optional<Login> findByUsername(String username);

    Optional<Login> findByCorreo(String correo);

    Optional<Login> findByTelefono(String telefono);

}
