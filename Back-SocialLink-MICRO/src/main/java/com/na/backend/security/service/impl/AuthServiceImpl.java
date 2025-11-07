package com.na.backend.security.service.impl;

import com.na.backend.message.BaseMessage;
import com.na.backend.security.dto.LoginRequestDTO;
import com.na.backend.security.dto.TokenResponseDTO;
import com.na.backend.security.entity.Login;
import com.na.backend.security.service.AuthService;
import com.na.backend.security.util.JwtUtils;
import com.na.backend.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Principal;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private JwtUtils jwtUtils;
    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Override
    public TokenResponseDTO login(LoginRequestDTO loginRequestDTO) {
        String identificador= loginRequestDTO.getLogin();
        validarIdentificador(identificador);
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequestDTO.getLogin(), loginRequestDTO.getPassword()));
            UserDetails userDetails = this.userDetailsService.loadUserByUsername(loginRequestDTO.getLogin());
            String token = this.jwtUtils.generateToken(userDetails);

            return new TokenResponseDTO(token);
        }catch (BadCredentialsException ex) {
            // Usuario o contraseña incorrectos
            throw new RuntimeException("Usuario o contraseña incorrectos", ex);
        } catch (Exception ex) {
            // Otros errores de autenticación
            throw new RuntimeException("Error al iniciar sesión", ex);
        }

    }


    @Override
    public Login actualUsuario(Principal principal) {
        if (principal == null || principal.getName() == null) {
            throw new RuntimeException("Usuario no autorizado");
        }
        Login usuario = (Login) this.userDetailsService.loadUserByUsername(principal.getName());
        return usuario;
    }

    public void validarIdentificador(String identificador) {
        boolean existe;
        if (esCorreo(identificador)) {
            existe = usuarioService.usuarioExistePorCorreo(identificador);
        } else if (esTelefono(identificador)) {
            existe = usuarioService.usuarioExistePorTelefono(identificador);
        } else {
            existe = usuarioService.usuarioExistePorUsername(identificador);
        }
        if (!existe) {
            throw new IllegalArgumentException("Usuario no encontrado");
        }
    }

    private boolean esCorreo(String valor) {
        return valor != null && valor.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    private boolean esTelefono(String valor) {
        return valor != null && valor.matches("\\d+");
    }

}
