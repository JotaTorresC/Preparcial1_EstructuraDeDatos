package org.example.Ejercicio4;

import java.util.Iterator;
import java.util.List;

public class IteradorPropio<T> implements Iterator<T> {
    private List<T> lista;
    private int indice;

    public IteradorPropio(List<T> lista) {
        this.lista = lista;
        this.indice = lista.size() - 1;
    }

    @Override
    public boolean hasNext() {
        return indice >= 0;
    }

    @Override
    public T next() {
        return lista.get(indice--);
    }
}
