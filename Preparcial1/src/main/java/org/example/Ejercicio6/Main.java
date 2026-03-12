package org.example.Ejercicio6;

import java.util.ArrayList;
import java.util.List;

public class Main {
    /*Crea un método genérico llamado maximo que reciba una lista de objetos de
    cualquier tipo que implemente la interfaz Comparable y retorne el objeto máximo.
     */

    public static void main(String[] args) {

        List<Objeto> lista = new ArrayList<>();

        lista.add(new Objeto(5));
        lista.add(new Objeto(20));
        lista.add(new Objeto(10));

        Objeto mayor = numeroMayor(lista);

        System.out.println("El numero mayor es: " + mayor.getValor());
    }

    public static Objeto numeroMayor(List<Objeto> lista) {

        Objeto mayor = lista.get(0);

        for (Objeto n : lista) {
            if (n.compareTo(mayor) > 0) {
                mayor = n;
            }
        }

        return mayor;
    }
}
