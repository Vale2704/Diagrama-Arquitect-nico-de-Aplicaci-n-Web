package com.universidad.tareas.service;

import com.universidad.tareas.dao.TareaDAO;
import com.universidad.tareas.model.Tarea;

import java.util.List;

public class TareaService {

    private final TareaDAO tareaDAO = new TareaDAO();

    public void agregarTarea(Tarea tarea) {
        if (tarea.getTitulo() == null || tarea.getTitulo().isEmpty()) {
            throw new IllegalArgumentException("El título de la tarea no puede estar vacío");
        }
        tareaDAO.agregarTarea(tarea);
    }

    public List<Tarea> listarTareas() {
        return tareaDAO.obtenerTareas();
    }

    public void actualizarTarea(int id, Tarea tarea) {
        tareaDAO.actualizarTarea(id, tarea);
    }

    public void eliminarTarea(int id) {
        tareaDAO.eliminarTarea(id);
    }
}
