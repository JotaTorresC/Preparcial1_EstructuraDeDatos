package org.example.Ejercicio2;

import javax.print.DocFlavor;

public class Main {
    /*Crea una clase PairList genérica que almacene una lista de pares de valores(clave ,valor)
    genéricos y tenga métodos para agregar, eliminar y obtener pares.*/

    public static void main(String[] args) {
        PairList<Integer, String> listaMapas = new PairList<>();

        listaMapas.agregarMapa(111, "hola mundo");
        listaMapas.agregarMapa(222, "adios mundo");
        listaMapas.agregarMapa(333, "mundo cruel");
        listaMapas.agregarMapa(444, "mundo feliz");

        listaMapas.mostrarMapa();

        listaMapas.eliminarMapa(333);

        listaMapas.mostrarMapa();

    }
}
