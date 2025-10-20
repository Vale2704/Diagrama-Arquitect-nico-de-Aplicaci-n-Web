package com.universidad.tareas;

import com.universidad.tareas.controller.TareaController;

public class Main {
    public static void main(String[] args) {
        TareaController controller = new TareaController();

        controller.crearTarea("Matemáticas", "Resolver ejercicios página 45", "2025-10-25");
        controller.crearTarea("Historia", "Leer capítulo 3 del libro", "2025-10-22");

        System.out.println("\n📋 Lista de tareas:");
        controller.listarTareas();

        controller.actualizarTarea(1, "Matemáticas", "Resolver ejercicios página 50", "2025-10-26", true);

        controller.eliminarTarea(1);

        System.out.println("\n📋 Lista final de tareas:");
        controller.listarTareas();
    }
}
