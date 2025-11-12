package com.tareas;

import com.tareas.model.Prioridad;
import com.tareas.model.Tarea;
import com.tareas.service.MensajeService;
import com.tareas.service.TareaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

/* Clase principal de la aplicación que ejecuta el flujo de tareas */
@SpringBootApplication
public class GestionTareasApplication implements CommandLineRunner {

    private final TareaService tareaService;
    private final MensajeService mensajeService;

    /* Inyección de dependencias por constructor */
    public GestionTareasApplication(TareaService tareaService, MensajeService mensajeService) {
        this.tareaService = tareaService;
        this.mensajeService = mensajeService;
    }

    public static void main(String[] args) {
        SpringApplication.run(GestionTareasApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        /* 1. Mostrar mensaje de bienvenida */
        mensajeService.mostrarBienvenida();

        /* 2. Mostrar la configuración actual */
        tareaService.imprimirConfiguracion();

        /* 3. Listar todas las tareas iniciales */
        System.out.println("Tareas iniciales:");
        System.out.println("-".repeat(60));
        List<Tarea> tareasIniciales = tareaService.listarTodasLasTareas();
        tareasIniciales.forEach(System.out::println);
        System.out.println();

        /* 4. Agregar una nueva tarea */
        System.out.println("Agregar nueva tarea:");
        System.out.println("-".repeat(60));
        try {
            Tarea nuevaTarea = tareaService.agregarTarea(
                    "Estudiar perfiles de spronboot",
                    Prioridad.ALTA
            );
            System.out.println("Tarea agregada: " + nuevaTarea);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println();

        /* 5. Listar tareas pendientes */
        System.out.println("Tareas pendientes:");
        System.out.println("-".repeat(60));
        List<Tarea> tareasPendientes = tareaService.listarTareasPendientes();
        if (tareasPendientes.isEmpty()) {
            System.out.println("No se encontraron tareas pendientes");
        } else {
            tareasPendientes.forEach(System.out::println);
        }
        System.out.println();

        /* 6. Marcar una tarea como completada */
        System.out.println("MARCANDO TAREA COMO COMPLETADA:");
        System.out.println("-".repeat(60));
        boolean resultado = tareaService.marcarComoCompletada(1L);
        if (resultado) {
            System.out.println("Tarea #1 marcada como completada");
        } else {
            System.out.println("No se encontró la tarea #1");
        }
        System.out.println();

        /* 7. Mostrar estadísticas */
        if (tareaService.isMostrarEstadisticas()) {
            System.out.println(tareaService.obtenerEstadisticas());
            System.out.println();
        }

        /* 8. Listar tareas completadas */
        System.out.println("TAREAS COMPLETADAS:");
        System.out.println("-".repeat(60));
        List<Tarea> tareasCompletadas = tareaService.listarTareasCompletadas();
        if (tareasCompletadas.isEmpty()) {
            System.out.println("No hay tareas completadas");
        } else {
            tareasCompletadas.forEach(System.out::println);
        }
        System.out.println();

        /* 9. Mostrar mensaje de despedida */
        mensajeService.mostrarDespedida();
    }
}