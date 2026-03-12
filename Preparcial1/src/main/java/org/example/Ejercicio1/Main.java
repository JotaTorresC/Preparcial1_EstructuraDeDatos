package org.example.Ejercicio1;

import java.time.LocalDate;

public class Main {
    /*Implementa un sistema de gestión de tareas utilizando clases y métodos genéricos.
    Cada tarea tiene una descripción, un nivel de prioridad y una fecha de vencimiento.
    Crea una clase Tarea genérica con los siguientes atributos:

    descripcion (String)
    prioridad (int)
    fechaVencimiento (Date)

    Además, crea una clase ListaDeTareas que permita agregar tareas,
    obtener tareas por prioridad y mostrar todas las tareas ordenadas por fecha de vencimiento.*/

    public static void main(String[] args) {
        Tarea tarea1 = new Tarea("hacer aseo", 10, LocalDate.of(2026, 3, 10));
        Tarea tarea2 = new Tarea("hacer el almuerzo", 5, LocalDate.of(2026, 3, 20));
        Tarea tarea3 = new Tarea("mercar", 11, LocalDate.of(2026, 4, 10));

        ListaDeTareas<Tarea> listaDeTareas1 = new ListaDeTareas<>();

        listaDeTareas1.agregarTarea(tarea2);
        listaDeTareas1.agregarTarea(tarea1);
        listaDeTareas1.agregarTarea(tarea3);

        Tarea resultado = listaDeTareas1.prioridadDeTarea();
        System.out.println(resultado.getPrioridad());

        System.out.println("fechas sin ordenar");
        listaDeTareas1.mostrarTareas();

        System.out.println("Fechas ordenadas");
        listaDeTareas1.ordenarPorFecha();
        listaDeTareas1.mostrarTareas();
    }
}