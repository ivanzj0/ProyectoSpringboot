package com.tareas.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

/* Mensajes simples para ambiente de producción */
@Service
@Profile("prod")
public class MensajeProdService implements MensajeService {

    @Override
    public void mostrarBienvenida() {
        System.out.println("Sistema de Gestión de Tareas iniciado correctamente.");
    }

    @Override
    public void mostrarDespedida() {
        System.out.println("Sistema finalizado.");
    }
}