package com.na.backend.controller;

import java.security.Principal;

import com.na.backend.security.dto.LoginRequestDTO;
import com.na.backend.security.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.na.backend.delegator.UsuarioDelegator;
import com.na.backend.message.BaseMessage;
import com.na.backend.service.RevisionSuspensionService;

@Controller
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
@RequestMapping("/auth")
public class AuthenticationController {


    @Autowired
    private RevisionSuspensionService revisionSuspensionService;

    @Autowired
    private UsuarioDelegator delegator;

    @Autowired
    private AuthService authService;

    @PostMapping("/generate-token")
    public ResponseEntity<?> generarToken(@RequestBody LoginRequestDTO jwtRequest) throws Exception {
        try {
            return ResponseEntity.ok(authService.login(jwtRequest));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(BaseMessage.ERROR_SOLICITUD.getMensaje());
        }
    }

    @GetMapping("/actual-usuario")
    public ResponseEntity<?> obtenerUsuarioActual(Principal principal) {
        try {
            return ResponseEntity.ok(authService.actualUsuario(principal));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(BaseMessage.ERROR_USUARIO_ACTUAL.getMensaje());
        }
    }

    @DeleteMapping("/usuario/bloquear/{codigo}")
    public ResponseEntity<?> bloquear(@PathVariable String codigo) {
        try {
            System.out.print(codigo);
            return ResponseEntity.ok(delegator.validacionBloqueo(codigo));

        } catch (Exception e) {
            System.out.print(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage());
        }
    }

    @DeleteMapping("/usuario/suspender/{codigo}")
    public ResponseEntity<?> suspender(@PathVariable String codigo, @RequestParam String rol) {
        try {
            return ResponseEntity.ok(delegator.validacionSuspender(codigo, rol));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage());
        }
    }

    @PostMapping("/usuario/revision-user/{correo}")
    public ResponseEntity<?> usuarioRevision(@PathVariable String correo) {
        try {
            return ResponseEntity.ok(revisionSuspensionService.validacionSuspenderCorreo(correo));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage());
        }
    }

}
