package com.na.backend.security.service;

import com.na.backend.security.dto.LoginRequestDTO;
import com.na.backend.security.dto.TokenResponseDTO;
import com.na.backend.security.entity.Login;

import java.security.Principal;

public interface AuthService {

    TokenResponseDTO login (LoginRequestDTO loginRequestDTO);
    Login  actualUsuario(Principal principal);
}
