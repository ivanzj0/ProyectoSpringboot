package com.tareas.service;

import com.tareas.model.Prioridad;
import com.tareas.model.Tarea;
import com.tareas.repository.TareaRepository;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/* Servicio con la lógica de negocio de las tareas */
@Service
public class TareaService {

    private final TareaRepository tareaRepository;

    /* Propiedades inyectadas desde application.properties */
    @Value("${app.nombre}")
    @Getter
    private String nombreAplicacion;

    @Value("${app.max-tareas}")
    @Getter
    private int maxTareas;

    @Value("${app.mostrar-estadisticas}")
    @Getter
    private boolean mostrarEstadisticas;

    /* Constructor con inyección de dependencias */
    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    /* Agrega una nueva tarea validando el límite máximo */
    public Tarea agregarTarea(String descripcion, Prioridad prioridad) {
        if (tareaRepository.obtenerTodas().size() >= maxTareas) {
            throw new IllegalStateException(
                    String.format("No se puede agregar la tarea. Se alcanzó el límite máximo de %d tareas.", maxTareas)
            );
        }

        Tarea nuevaTarea = new Tarea(descripcion, false, prioridad);
        return tareaRepository.guardar(nuevaTarea);
    }

    /* Retorna todas las tareas */
    public List<Tarea> listarTodasLasTareas() {
        return tareaRepository.obtenerTodas();
    }

    /* Retorna solo las tareas que no están completadas */
    public List<Tarea> listarTareasPendientes() {
        return tareaRepository.obtenerTodas().stream()
                .filter(tarea -> !tarea.isCompletada())
                .collect(Collectors.toList());
    }

    /* Retorna solo las tareas completadas */
    public List<Tarea> listarTareasCompletadas() {
        return tareaRepository.obtenerTodas().stream()
                .filter(Tarea::isCompletada)
                .collect(Collectors.toList());
    }

    /* Marca una tarea como completada según su ID */
    public boolean marcarComoCompletada(Long id) {
        Optional<Tarea> tareaOptional = tareaRepository.buscarPorId(id);

        if (tareaOptional.isPresent()) {
            Tarea tarea = tareaOptional.get();
            tarea.setCompletada(true);
            tareaRepository.actualizar(tarea);
            return true;
        }

        return false;
    }

    /* Genera estadísticas formateadas de las tareas */
    public String obtenerEstadisticas() {
        List<Tarea> todasLasTareas = tareaRepository.obtenerTodas();

        long total = todasLasTareas.size();
        long completadas = todasLasTareas.stream()
                .filter(Tarea::isCompletada)
                .count();
        long pendientes = total - completadas;

        return String.format("""
                ========== ESTADÍSTICAS DE TAREAS ==========
                Total de tareas:       %d
                Tareas completadas:    %d
                Tareas pendientes:     %d
                Porcentaje completado: %.2f%%
                ===========================================""",
                total, completadas, pendientes,
                total > 0 ? (completadas * 100.0 / total) : 0.0);
    }

    /* Busca una tarea por ID */
    public Optional<Tarea> buscarTareaPorId(Long id) {
        return tareaRepository.buscarPorId(id);
    }

    /* Elimina una tarea según su ID */
    public boolean eliminarTarea(Long id) {
        return tareaRepository.eliminarPorId(id);
    }

    /* Filtra tareas por prioridad específica */
    public List<Tarea> listarTareasPorPrioridad(Prioridad prioridad) {
        return tareaRepository.obtenerTodas().stream()
                .filter(tarea -> tarea.getPrioridad() == prioridad)
                .collect(Collectors.toList());
    }

    /* Muestra la configuración actual de la aplicación */
    public void imprimirConfiguracion() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("          CONFIGURACIÓN DE LA APLICACIÓN");
        System.out.println("=".repeat(60));
        System.out.println("Nombre de la aplicación:      " + nombreAplicacion);
        System.out.println("Máximo de tareas permitidas:  " + maxTareas);
        System.out.println("Mostrar estadísticas:         " + (mostrarEstadisticas ? "Sí" : "No"));
        System.out.println("Tareas actuales en sistema:   " + tareaRepository.obtenerTodas().size());
        System.out.println("Espacio disponible:           " + (maxTareas - tareaRepository.obtenerTodas().size()) + " tareas");
        System.out.println("=".repeat(60) + "\n");
    }

}