package com.tareas.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/* Clase que representa una tarea en el sistema */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tarea {
    private Long id;
    private String descripcion;
    private boolean completada;
    private Prioridad prioridad;

    // Constructor sin ID (para nuevas tareas)
    public Tarea(String descripcion, boolean completada, Prioridad prioridad) {
        this.descripcion = descripcion;
        this.completada = completada;
        this.prioridad = prioridad;
    }
}
