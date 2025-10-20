package com.universidad.tareas.dao;

import com.universidad.tareas.model.Tarea;
import java.util.ArrayList;
import java.util.List;

public class TareaDAO {

    private final List<Tarea> tareas = new ArrayList<>();

    public void agregarTarea(Tarea tarea) {
        tareas.add(tarea);
    }

    public List<Tarea> obtenerTareas() {
        return tareas;
    }

    public void actualizarTarea(int id, Tarea tareaActualizada) {
        for (int i = 0; i < tareas.size(); i++) {
            if (tareas.get(i).getId() == id) {
                tareas.set(i, tareaActualizada);
                return;
            }
        }
    }

    public void eliminarTarea(int id) {
        tareas.removeIf(t -> t.getId() == id);
    }
}
