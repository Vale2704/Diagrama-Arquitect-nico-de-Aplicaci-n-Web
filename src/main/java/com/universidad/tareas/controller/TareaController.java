package com.universidad.tareas.controller;

import com.universidad.tareas.model.Tarea;
import com.universidad.tareas.service.TareaService;

import java.time.LocalDate;
import java.util.List;

public class TareaController {

    private final TareaService tareaService = new TareaService();

    public void crearTarea(String titulo, String descripcion, String fechaEntrega) {
        Tarea nueva = new Tarea(
                (int) (Math.random() * 1000),
                titulo,
                descripcion,
                LocalDate.parse(fechaEntrega),
                false
        );
        tareaService.agregarTarea(nueva);
        System.out.println("✅ Tarea creada exitosamente.");
    }

    public void listarTareas() {
        List<Tarea> tareas = tareaService.listarTareas();
        tareas.forEach(System.out::println);
    }

    public void actualizarTarea(int id, String titulo, String descripcion, String fechaEntrega, boolean completada) {
        Tarea tarea = new Tarea(id, titulo, descripcion, LocalDate.parse(fechaEntrega), completada);
        tareaService.actualizarTarea(id, tarea);
        System.out.println("✅ Tarea actualizada correctamente.");
    }

    public void eliminarTarea(int id) {
        tareaService.eliminarTarea(id);
        System.out.println("🗑️ Tarea eliminada correctamente.");
    }
}

