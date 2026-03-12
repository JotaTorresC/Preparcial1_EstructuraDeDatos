package org.example.Ejercicio4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Repositorio <T> implements Iterable<T>{
    List<T> lista = new ArrayList<>();

    public void agregar(T t){
        lista.add(t);
    }

    //le coloco el -1 para q me de la posicion de la lista si le lo quito
    //me da es la posicion del indice
    public T obtener(int indice){
       return lista.get(indice - 1);
    }

    //este metodo hace lo mismo pero con un for
    public T obtenerV2(int indice){
        int i = 0;

        for (T t : lista){
            if (i == indice - 1){
                return t;
            }
            i++;
        }
        return null;
    }

    //aqui se usa el for each
    @Override
    public Iterator<T> iterator() {
        return lista.iterator();
    }

    public Iterator<T> iteradorReversa() {
        return new IteradorPropio<>(lista);
    }
}
