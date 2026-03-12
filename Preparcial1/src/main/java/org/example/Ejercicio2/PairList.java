package org.example.Ejercicio2;

import java.util.*;

public class PairList <K, V> {
    Map<K, V> listaCLaveValor = new HashMap<>();

    public void agregarMapa(K k , V v){
        listaCLaveValor.put(k, v);
    }

    public void eliminarMapa(K k){
        listaCLaveValor.remove(k);
    }

    //esta es la manera de mostrar un mapa pero solo utilizando la clave lo cual es lo ideal
    //en este caso estamos mostrando tanto la clave como el valor pero deberia mostrar solo el valor
    public void mostrarMapa() {
        for (K clave : listaCLaveValor.keySet()) {
            System.out.println(clave + " -> " + listaCLaveValor.get(clave));
        }
    }


    //esta es la manera de mostrar el contenido del mapa pero usando clave valor
    public void mostrarMapaV2() {
        for (Map.Entry<K, V> entry : listaCLaveValor.entrySet()) {
            K clave = entry.getKey();
            V valor = entry.getValue();

            System.out.println(clave + " -> " + valor);
        }
    }
}
