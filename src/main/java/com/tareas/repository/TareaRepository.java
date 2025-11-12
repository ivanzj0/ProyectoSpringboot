package com.tareas.repository;

import com.tareas.model.Prioridad;
import com.tareas.model.Tarea;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TareaRepository {

    private final List<Tarea> tareas;
    private final AtomicLong contadorId;

    public TareaRepository() {
        this.tareas = new ArrayList<>();
        this.contadorId = new AtomicLong(0);

        // Inicializar con tareas de ejemplo
        guardar(new Tarea("Completar documentación del proyecto", false, Prioridad.ALTA));
        guardar(new Tarea("Revisar código del módulo de usuarios", true, Prioridad.MEDIA));
        guardar(new Tarea("Actualizar dependencias de Spring Boot", false, Prioridad.BAJA));
        guardar(new Tarea("Implementar tests unitarios", false, Prioridad.ALTA));
        guardar(new Tarea("Configurar base de datos de producción", true, Prioridad.MEDIA));
    }

    /**
     * Guarda una tarea generando automáticamente su ID
     * @param tarea La tarea a guardar
     * @return La tarea guardada con su ID asignado
     */
    public Tarea guardar(Tarea tarea) {
        if (tarea.getId() == null) {
            tarea.setId(contadorId.incrementAndGet());
        }
        tareas.add(tarea);
        return tarea;
    }

    /**
     * Obtiene todas las tareas
     * @return Lista de todas las tareas
     */
    public List<Tarea> obtenerTodas() {
        return new ArrayList<>(tareas);
    }

    /**
     * Busca una tarea por su ID
     * @param id El ID de la tarea a buscar
     * @return Optional con la tarea si existe, vacío si no
     */
    public Optional<Tarea> buscarPorId(Long id) {
        return tareas.stream()
                .filter(tarea -> tarea.getId().equals(id))
                .findFirst();
    }

    /**
     * Elimina una tarea por su ID
     * @param id El ID de la tarea a eliminar
     * @return true si se eliminó, false si no existía
     */
    public boolean eliminarPorId(Long id) {
        return tareas.removeIf(tarea -> tarea.getId().equals(id));
    }

    /**
     * Actualiza una tarea existente
     * @param tarea La tarea con los datos actualizados
     * @return Optional con la tarea actualizada si existía, vacío si no
     */
    public Optional<Tarea> actualizar(Tarea tarea) {
        Optional<Tarea> tareaExistente = buscarPorId(tarea.getId());
        if (tareaExistente.isPresent()) {
            eliminarPorId(tarea.getId());
            tareas.add(tarea);
            return Optional.of(tarea);
        }
        return Optional.empty();
    }
}
