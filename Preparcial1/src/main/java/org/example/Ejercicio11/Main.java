package org.example.Ejercicio11;

import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {

        Queue<Integer> cola1 = new LinkedList<>();
        cola1.add(1);
        cola1.add(3);
        cola1.add(5);

        Queue<Integer> cola2 = new LinkedList<>();
        cola2.add(2);
        cola2.add(4);
        cola2.add(6);

        MergeQueues<Integer> mezclador = new MergeQueues<>();

        Queue<Integer> resultado = mezclador.mergeQueues(cola1, cola2);

        System.out.println(resultado);
    }
}

