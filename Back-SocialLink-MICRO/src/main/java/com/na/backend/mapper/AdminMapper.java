package com.na.backend.mapper;


import org.springframework.stereotype.Component;

import com.na.backend.dto.response.AdminResponseDTO;

import java.sql.Date;

@Component
public class AdminMapper {

    public  AdminResponseDTO listarAdmin(Object[] row) {
        AdminResponseDTO dto = new AdminResponseDTO();

        dto.setCodigoAdmin((String) row[0]);
        dto.setNombreAdmin((String) row[1]);
        dto.setApellidoAdmin((String) row[2]);
        dto.setCorreoAdmin((String) row[3]);
        dto.setTelefonoAdmin((String) row[4]);
        dto.setEdadAdmin((Integer) row[5]);
        if (row[6] != null) {
            dto.setFechaNacimientoAdmin(((Date) row[6]).toLocalDate());
        }
        dto.setEstadoAdmin((String) row[7]);
        if (row[8] != null) {
            dto.setFechaRegistroAdmin(((Date) row[8]).toLocalDate());
        }

        dto.setCodigoUsuarioAdmin((String) row[9]);
        dto.setUsernameAdmin((String) row[10]);
        dto.setRolAdmin((String) row[11]);

        return dto;
    }
}
