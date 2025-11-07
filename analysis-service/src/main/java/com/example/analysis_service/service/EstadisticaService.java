package com.example.analysis_service.service;

import com.example.analysis_service.entity.*;
import com.example.analysis_service.repository.*;
import com.example.analysis_service.util.SecuenciaUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.*;
import java.time.temporal.TemporalAdjusters;
import java.time.temporal.WeekFields;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class EstadisticaService {

    @Autowired
    private UserEventRepository userEventRepository;

    @Autowired
    private EstadisticasEstadoRepository estadisticasEstadoRepository;
    @Autowired
    private UserStatisticsRepository userStatisticsRepository;

    @Autowired
    private EstadisticasPaisRepository estadisticasPaisRepository;

    @Autowired
    private EstadisticasEdadRepository estadisticasEdadRepository;

    @Autowired
    private EstadisticasGeneroRepository estadisticasGeneroRepository;

    @Autowired
    private EstadisticasVerificacionRepository estadisticasVerificacionRepository;

    @Autowired
    private  EstadisticasSemanaRepository estadisticasSemanaRepository;
    public void recalcularEstadisticas() {
        List<UserEvent> eventos = userEventRepository.findAll();
        if (eventos.isEmpty()) return;

        UserStatistics stats = new UserStatistics();
        stats.setTotalUsuarios(eventos.size());

            calcularGenero(eventos);
            calcularPaises(eventos);
            calcularEdades(eventos);
            calcularEstados(eventos);
            calcularVerificados(eventos);

        stats.setUltimaActualizacion(LocalDateTime.now());

        userStatisticsRepository.save(stats);
    }

    private void calcularGenero(List<UserEvent> eventos) {
        long total = eventos.size();

        Map<String, Long> conteoPorGenero = eventos.stream()
                .collect(Collectors.groupingBy(e -> {
                    String genero = e.getGenero();
                    if (genero == null) return "OTROS";
                    if (genero.equalsIgnoreCase("M") || genero.equalsIgnoreCase("masculino")) return "M";
                    if (genero.equalsIgnoreCase("F") || genero.equalsIgnoreCase("femenino")) return "F";
                    return "OTROS";
                }, Collectors.counting()));

        for (Map.Entry<String, Long> entry : conteoPorGenero.entrySet()) {
            String genero = entry.getKey();
            long totalGenero = entry.getValue();

            Optional<EstadisticasGenero> estadisticaOpt = estadisticasGeneroRepository.findByGenero(genero);
            EstadisticasGenero estadistica = estadisticaOpt.orElseGet(() -> {
                EstadisticasGenero nueva = new EstadisticasGenero();
                nueva.setGenero(genero);
                return nueva;
            });

            // Calcular porcentaje
            double porcentaje = total == 0 ? 0.0 : (totalGenero * 100.0) / total;

            estadistica.setPorcentaje(Math.round(porcentaje * 100.0) / 100.0);
            estadistica.setTotalUsuarios((int) totalGenero);
            estadistica.setFechaActualizacion(LocalDate.now());
            estadistica.setHoraActualizacion(LocalTime.now());

            estadisticasGeneroRepository.save(estadistica);
        }

    }


    //CALCULAR EL PAIS
        private void calcularPaises(List<UserEvent> eventos) {
            long total = eventos.size();

            // Agrupar eventos por país y contar
            Map<String, Long> conteoPorPais = eventos.stream()
                    .collect(Collectors.groupingBy(
                            e -> e.getPais() != null ? e.getPais() : "Desconocido",
                            Collectors.counting()
                    ));

            // Recorrer cada país y actualizar/crear la estadística
            for (Map.Entry<String, Long> entry : conteoPorPais.entrySet()) {
                String pais = entry.getKey();
                long totalPais = entry.getValue();
                String codigoUsuario = estadisticasPaisRepository.obtenerUltimoCodigo();

                String ultimoCodigo = SecuenciaUtil.generarSiguienteCodigo(codigoUsuario);
                // Buscar si existe la estadística
                EstadisticasPais estadistica = estadisticasPaisRepository.findByPais(pais)
                        .orElseGet(() -> {
                            EstadisticasPais nueva = new EstadisticasPais();
                            nueva.setCodigo(ultimoCodigo);
                            nueva.setPais(pais);
                            return nueva;
                        });
                double porcentaje = total == 0 ? 0.0
                        : new BigDecimal((totalPais * 100.0) / total)
                        .setScale(2, RoundingMode.HALF_UP)
                        .doubleValue();

                // Calcular porcentaje
                estadistica.setPorcentaje(porcentaje);
                estadistica.setTotalUsuarios((int) totalPais);
                estadistica.setFechaActualizacion(LocalDate.now());
                estadistica.setHoraActualizacion(LocalTime.now());

                // Guardar en la base de datos
                estadisticasPaisRepository.save(estadistica);
            }
        }

    private void calcularEdades(List<UserEvent> eventos) {


        long total = eventos.size();

        Map<String, Long> conteoPorRango = eventos.stream()
                .collect(Collectors.groupingBy(e -> {
                    Integer edad = e.getEdad();

                    String rango;
                    if (edad == null) rango = "Desconocido";
                    else if (edad >= 18 && edad <= 25) rango = "18-25";
                    else if (edad >= 26 && edad <= 35) rango = "26-35";
                    else if (edad >= 36 && edad <= 45) rango = "36-45";
                    else if (edad >= 46 && edad <= 60) rango = "46-60";
                    else rango = "60+";

                    return rango;
                }, Collectors.counting()));


        for (Map.Entry<String, Long> entry : conteoPorRango.entrySet()) {
            String rango = entry.getKey();
            long totalRango = entry.getValue();

            EstadisticasEdad estadistica = estadisticasEdadRepository.findByRangoEdad(rango)
                    .orElseGet(() -> {
                        EstadisticasEdad nueva = new EstadisticasEdad();
                        nueva.setRangoEdad(rango);
                        return nueva;
                    });

            // Calcular porcentaje
            double porcentaje = total == 0 ? 0.0 : (totalRango * 100.0) / total;

            // Actualizar campos
            estadistica.setPorcentaje(Math.round(porcentaje * 100.0) / 100.0);
            estadistica.setTotalUsuarios((int) totalRango);
            estadistica.setFechaActualizacion(LocalDate.now());
            estadistica.setHoraActualizacion(LocalTime.now());

            // Guardar (insert o update)
            estadisticasEdadRepository.save(estadistica);
        }


    }


    private void calcularEstados(List<UserEvent> eventos) {
        long total = eventos.size();



        if (total == 0) {
            return; // nada que calcular
        }

        // Agrupar por estado
        Map<String, Long> conteoPorEstado = eventos.stream()
                .collect(Collectors.groupingBy(UserEvent::getEstado, Collectors.counting()));

        for (Map.Entry<String, Long> entry : conteoPorEstado.entrySet()) {
            String estado = entry.getKey();
            long totalEstado = entry.getValue();

            // Calcular porcentaje
            double porcentaje = (totalEstado * 100.0) / total;

            // Buscar si ya existe en BD
            Optional<EstadisticasEstado> opt = estadisticasEstadoRepository.findByEstado(estado);

            EstadisticasEstado estadistica;
            if (opt.isPresent()) {
                estadistica = opt.get();
            } else {
                estadistica = new EstadisticasEstado();
                estadistica.setCodigo(UUID.randomUUID().toString()); // o tu generador
                estadistica.setEstado(estado);
            }

            // Actualizar campos
            estadistica.setPorcentaje(Math.round(porcentaje * 100.0) / 100.0);
            estadistica.setTotalUsuarios((int) totalEstado);
            estadistica.setFechaActualizacion(LocalDate.now());
            estadistica.setHoraActualizacion(LocalTime.now());

            // Guardar (insert o update)
            estadisticasEstadoRepository.save(estadistica);
        }
    }

    public void calcularVerificados(List<UserEvent> eventos) {
        long total = eventos.size();
        Map<String, Long> conteoPorVerificado = eventos.stream()
                .collect(Collectors.groupingBy(e -> {
                    Boolean verificado = e.getVerificado();

                    if (Boolean.TRUE.equals(verificado)) {
                        return "Verificado";
                    } else {
                        return "No Verificado";
                    }
                }, Collectors.counting()));
        for (Map.Entry<String, Long> entry : conteoPorVerificado.entrySet()) {
            String verificado = entry.getKey();
            long totalGenero = entry.getValue();
            Optional<EstadisticasVerificacion> estadisticaOpt = estadisticasVerificacionRepository.findByVerificacion(verificado);
            EstadisticasVerificacion estadistica = estadisticaOpt.orElseGet(() -> {
                EstadisticasVerificacion nueva = new EstadisticasVerificacion();
                nueva.setVerificacion(verificado);
                return nueva;
            });
            // Calcular porcentaje
            double porcentaje = total == 0 ? 0.0 : (totalGenero * 100.0) / total;

            estadistica.setPorcentaje(Math.round(porcentaje * 100.0) / 100.0);
            estadistica.setTotalUsuarios((int) totalGenero);
            estadistica.setFechaActualizacion(LocalDate.now());
            estadistica.setHoraActualizacion(LocalTime.now());

            estadisticasVerificacionRepository.save(estadistica);
        }

    }



  @Scheduled(cron = "59 59 23 ? * SUN")
   //  @Scheduled(cron = "0 * * * * *")
    public void calcularEstadisticaSemana() {
        System.out.println("⏰ Ejecutando cálculo semanal...");

        // Semana actual
        LocalDate hoy = LocalDate.now();
        LocalDate primerDiaSemana = hoy.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate ultimoDiaSemana = hoy.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));

        int numeroSemana = hoy.get(WeekFields.ISO.weekOfYear());
        String mesAnio = String.format("%02d%04d", hoy.getMonthValue(), hoy.getYear());

        // 🔹 Obtener usuarios registrados en la semana
        List<UserEvent> registrosSemana = userEventRepository.findByFechaRegistroBetween(primerDiaSemana, ultimoDiaSemana);
        long totalSemana = registrosSemana.size();

        // 🔹 Obtener semana anterior (última guardada en BD)
        Optional<EstadisticasSemana> semanaAnteriorOpt = estadisticasSemanaRepository.findTopByOrderByNumeroSemanaDesc();
        double porcentajeCambio = 0.0;

        if (semanaAnteriorOpt.isPresent()) {
            EstadisticasSemana semanaAnterior = semanaAnteriorOpt.get();
            if (semanaAnterior.getTotalRegistros() > 0) {
                porcentajeCambio = ((double) (totalSemana - semanaAnterior.getTotalRegistros())
                        / semanaAnterior.getTotalRegistros()) * 100.0;
            }
        }

        // 🔹 Crear nueva estadística
        EstadisticasSemana estadistica = new EstadisticasSemana();
        estadistica.setCodigo(UUID.randomUUID().toString().substring(0, 8));
        estadistica.setNumeroSemana(numeroSemana);
        estadistica.setMesAnio(mesAnio);
        estadistica.setPrimerDiaSemana(primerDiaSemana);
        estadistica.setUltimoDiaSemana(ultimoDiaSemana);
        estadistica.setTotalRegistros((int) totalSemana);
        estadistica.setPorcentajeCambio(Math.round(porcentajeCambio * 100.0) / 100.0);
        estadistica.setFechaRegistro(LocalDate.now());
        estadistica.setHoraActualizacion(LocalTime.now());


        estadisticasSemanaRepository.save(estadistica);

        System.out.println("✅ Estadística semanal registrada: " + estadistica);
    }
}