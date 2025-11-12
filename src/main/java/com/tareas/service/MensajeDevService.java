package com.tareas.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

/* Mensajes detallados para ambiente de desarrollo */
@Service
@Profile("dev")
public class MensajeDevService implements MensajeService {

    @Override
    public void mostrarBienvenida() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("¡Bienvenido al Sistema de Gestión de Tareas! (Modo Desarrollo)");
        System.out.println("=".repeat(70));
        System.out.println("Estás en modo DEV - Se mostrarán logs detallados");
        System.out.println("Límite de tareas reducido para pruebas");
        System.out.println("Las estadísticas están habilitadas");
        System.out.println("Los cambios se recargarán automáticamente con DevTools");
        System.out.println("=".repeat(70) + "\n");
    }

    @Override
    public void mostrarDespedida() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("¡Hasta pronto! Gracias por usar el sistema");
        System.out.println("Recuerda: Estás en modo desarrollo");
        System.out.println("Revisa los logs para más detalles de la ejecución");
        System.out.println("=".repeat(70) + "\n");
    }
}