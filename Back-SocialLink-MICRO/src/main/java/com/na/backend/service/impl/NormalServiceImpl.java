package com.na.backend.service.impl;

import com.na.backend.dto.event.KafkaLogProducerService;
import com.na.backend.dto.event.KafkaProducerService;
import com.na.backend.dto.event.LogsEvent;
import com.na.backend.dto.event.UserEvent;
import com.na.backend.dto.request.NormalRequestDTO;
import com.na.backend.security.entity.Login;
import com.na.backend.model.Normal;
import com.na.backend.model.Usuario;
import com.na.backend.security.repository.LoginRepository;
import com.na.backend.repository.NormalRepository;
import com.na.backend.repository.UsuarioRepository;
import com.na.backend.service.NormalService;
import com.na.backend.service.UsuarioService;
import com.na.backend.util.SecuenciaUtil;
import com.na.backend.util.ValidacionUtil;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class NormalServiceImpl implements NormalService {

    @Autowired
    private KafkaProducerService kafkaProducerService;
    @Autowired
    private NormalRepository normalRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private LoginRepository loginRepository;
    @Autowired
    private KafkaLogProducerService logProducer;

    @Override
    public List<Normal> obtenerNormalesPorUsuarioActivo(String username) {
        return normalRepository.buscarPorUsuarioYEstadoActivo(username);
    }

    @Override
    public List<Normal> obtenerNormalesPorEstado(String estado) {
        return normalRepository.listarNormalesPorEstado(estado);
    }

    @Override
    public String obtenerUltimoCodigoUsuario() {
        return usuarioRepository.obtenerUltimoCodigo();
    }

    @Override
    public String ObtenerUltimoCodigoNormal() {
        return normalRepository.obtenerUltimoCodigoNormal();
    }

    @Override
    public boolean ExistePorEmail(String email) {
        return usuarioRepository.existsByCorreo(email);
    }

    @Override
    public boolean ExistePorTelefono(String telefono) {
        return usuarioRepository.existsByTelefono(telefono);
    }

    @Override
    public Normal SuspenderUsuario(String usuarioCodigo) {

        Optional<Normal> normalOptional = normalRepository.findById(usuarioCodigo);

        if (normalOptional.isPresent()) {
            Normal normal = normalOptional.get();

            Optional<Usuario> usuario = usuarioRepository.findById(normal.getUsuario().getCodigo());
            if (usuario.isPresent()) {
                Usuario usuarioEntity = usuario.get();
                usuarioEntity.setEstado("SUSPENDIDO");
                usuarioRepository.save(usuarioEntity);
            }

            Optional<Login> login = loginRepository.findById(normal.getUsuario().getCodigo());
            if (login.isPresent()) {
                Login loginEntity = login.get();
                loginEntity.setEstado("SUSPENDIDO");
                loginRepository.save(loginEntity);
            }

            normal.setEstado("SUSPENDIDO");
            return normalRepository.save(normal);
        } else {
            throw new IllegalArgumentException("El código de usuario no existe: " + usuarioCodigo);
        }
    }

    @Override
    public Normal DesactivarUsuario(String usuarioCodigo) {
        return null;
    }

    @Override
    public void ActivarUsuario(String usuarioCodigo) {

        Optional<Login> login = loginRepository.findById(usuarioCodigo);
        if (login.isPresent()) {
            Login loginEntity = login.get();

            Optional<Normal> normal = normalRepository.findByCorreo(login.get().getCorreo());

            if (normal.isPresent()) {
                Normal normalEntity = normal.get();
                normalEntity.setEstado("ACTIVO");
                normalRepository.save(normalEntity);
            }
            Optional<Usuario> usuario = usuarioRepository.findById(usuarioCodigo);
            if (usuario.isPresent()) {

                Usuario usuarioEntity = usuario.get();
                usuarioEntity.setEstado("ACTIVO");
                usuarioRepository.save(usuarioEntity);
            }
            loginEntity.setEstado("ACTIVO");
            loginRepository.save(loginEntity);
        } else {
            throw new IllegalArgumentException("No se pudo activar");
        }
    }

    @Override
    public Login BloquearUsuario(String usuarioCodigo) {
    /*    System.out.print(usuarioCodigo);
        Optional<Login> login = loginRepository.findByUsername(usuarioCodigo);

        if (login.isPresent()) {
            System.out.print(login);
            login.get().setEstado("BLOQUEADO");
            Optional<Normal> normal = normalRepository.findByCorreo(login.get().getCorreo());
            System.out.print(normal);
            if (normal.isPresent()) {
                Normal normal1 = normal.get();
                normal1.setEstado("BLOQUEADO");
                normalRepository.save(normal1);
            }
            Optional<Usuario> usuario = usuarioRepository.findById(login.get().getCodigo());
            if (usuario.isPresent()) {

                Usuario usuarioEntity = usuario.get();
                usuarioEntity.setEstado("BLOQUEADO");
                usuarioRepository.save(usuarioEntity);
            }
            return Optional.ofNullable(loginRepository.save(login));
        }

        else {
            throw new IllegalArgumentException("Nose pudo bloquear");
        }
*/
        return null;
    }

    @Override
    public Optional<Normal> findById(String codigo) {
        return normalRepository.findById(codigo);
    }

    private boolean validarNormal(NormalRequestDTO normalDTO) {

        if (usuarioService.usuarioExistePorUsername(normalDTO.getUsernameNormal())) {
            throw new IllegalArgumentException("USUARIO YA EXISTE");
        }
        if (ExistePorEmail(normalDTO.getCorreoNormal())) {
            throw new IllegalArgumentException("CORREO YA EXISTE");
        }

        if (ExistePorTelefono(normalDTO.getTelefonoNormal())) {
            throw new IllegalArgumentException("TELEFONO YA EXISTE");
        }
        if (!ValidacionUtil.esTelefonoValido(normalDTO.getTelefonoNormal())) {
            throw new IllegalArgumentException("EL TELEFONO DEBE TENER 9 DIGITOS");
        }

        if (!ValidacionUtil.esCorreoValido(normalDTO.getCorreoNormal())) {
            throw new IllegalArgumentException("EL CORREO NO TIENEN FORMATO VALIDO");
        }

        if (normalDTO.getEdadNormal() < 18) {
            throw new IllegalArgumentException("EDAD NO PERMITIDA");
        }
        return ResponseEntity.ok("Validación exitosa").hasBody();
    }

    @Override
    public Normal Registro(NormalRequestDTO normalDTO) throws Exception {
        try {
            validarNormal(normalDTO);
            String codigoUsuario = obtenerUltimoCodigoUsuario();
            String ultimoCodigo = SecuenciaUtil.generarSiguienteCodigo(codigoUsuario);
            String codigoNormal = ObtenerUltimoCodigoNormal();
            String ultimoCodigoNormal = SecuenciaUtil.generarSiguienteCodigo(codigoNormal);

            usuarioService.regUsuario(ultimoCodigo, normalDTO.getUsernameNormal(), normalDTO.getPasswordNormal(),
                    normalDTO.getCorreoNormal(), normalDTO.getTelefonoNormal(), "0003");
            usuarioService.regLogin(ultimoCodigo, normalDTO.getUsernameNormal(), normalDTO.getPasswordNormal(),
                    normalDTO.getCorreoNormal(), normalDTO.getTelefonoNormal(), "NORMAL");

            Normal normal = new Normal();
            normal.setCodigo(ultimoCodigoNormal);
            normal.setNombre(normalDTO.getNombreNormal());
            normal.setApellido(normalDTO.getApellidoNormal());
            normal.setCorreo(normalDTO.getCorreoNormal());
            normal.setTelefono(normalDTO.getTelefonoNormal());
            normal.setEdad(normalDTO.getEdadNormal());
            normal.setFechaNacimiento(normalDTO.getFechaNacimientoNormal());
            normal.setEstado("ACTIVO");
            normal.setFechaRegistro(LocalDate.now());
            normal.setGenero(normalDTO.getGeneroNormal());
            normal.setNacionalidad(normalDTO.getNacionalidadNormal());
            normal.setUsuario(ultimoCodigo);

            // Guardamos en la BD
            Normal savedNormal = normalRepository.save(normal);


            // Construcción manual del evento
            UserEvent event = new UserEvent();
            event.setEventType("USER_REGISTERED");
            event.setUserId(savedNormal.getCodigo());
            event.setUsername(normalDTO.getUsernameNormal());
            event.setGenero(savedNormal.getGenero());
            event.setPais(savedNormal.getNacionalidad());
            event.setEdad(savedNormal.getEdad());
            event.setRol("NORMAL");
            event.setEstado(savedNormal.getEstado());
            event.setVerificado(false);
            event.setFechaNacimiento(savedNormal.getFechaNacimiento());
            event.setFechaRegistro(LocalDate.now());

            // Enviar a Kafka
            kafkaProducerService.publishEvent(event);

            return savedNormal;
        } catch (Exception e) {

            LogsEvent log = new LogsEvent();
            log.setServicio("user-service");
            log.setAccion("registro_usuario");
            log.setNivel("ERROR");
            log.setCodigoUsuario("");
            log.setRol("NORMAL");
            log.setMensaje("Error al registrar usuario: " + e.getMessage());
            log.setFecha(LocalDate.now());
            log.setHora(LocalTime.now());
            logProducer.publishLog(log);
            throw new RuntimeException(e.getMessage());
        }

    }

    @Override
    public Normal Actualizar(NormalRequestDTO normalDTO) {

        Optional<Normal> optionalNormal = normalRepository.findById(normalDTO.getCodigoNormal());
        if (!optionalNormal.isPresent()) {
            throw new IllegalArgumentException(
                    "El administrador con el código " + normalDTO.getCodigoNormal() + " no existe.");
        }

        usuarioService.actLogin(normalDTO.getCodigoUsuario(), normalDTO.getUsernameNormal(),
                normalDTO.getPasswordNormal(), normalDTO.getCorreoNormal(), normalDTO.getTelefonoNormal(), "NORMAL");

        usuarioService.actUsuario(normalDTO.getCodigoUsuario(), normalDTO.getUsernameNormal(),
                normalDTO.getPasswordNormal(), normalDTO.getCorreoNormal(), normalDTO.getTelefonoNormal(), "0003");

        Normal normal = optionalNormal.get();
        normal.setNombre(normalDTO.getNombreNormal());
        normal.setApellido(normalDTO.getApellidoNormal());
        normal.setCorreo(normalDTO.getCorreoNormal());
        normal.setTelefono(normalDTO.getTelefonoNormal());
        normal.setEdad(normalDTO.getEdadNormal());
        normal.setFechaNacimiento(normalDTO.getFechaNacimientoNormal());
        normal.setEstado("ACTIVO");
        normal.setGenero(normalDTO.getGeneroNormal());
        normal.setNacionalidad(normalDTO.getNacionalidadNormal());

        return normalRepository.save(normal);
    }
}
