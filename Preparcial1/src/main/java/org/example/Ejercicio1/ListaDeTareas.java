package org.example.Ejercicio1;

import java.util.ArrayList;
import java.util.Comparator;

public class ListaDeTareas<T extends Tarea> {
    ArrayList<T> listaTareas = new ArrayList<>();

    public void agregarTarea(T t){
        listaTareas.add(t);
    }

    public T prioridadDeTarea(){
        T mayor = listaTareas.getFirst();
        for(T t : listaTareas){
            if(t.getPrioridad()> mayor.getPrioridad()){
                mayor = t;
            }
        }
        return mayor;
    }

    public void ordenarPorFecha(){
        listaTareas.sort(new Comparator<T>() {
            @Override
            public int compare(T t1, T t2) {
                return t1.getFechaVencimiento().compareTo(t2.getFechaVencimiento());
            }
        });
    }

    public void mostrarTareas() {
        for (T t : listaTareas) {
            System.out.println(t);
        }
    }
}
