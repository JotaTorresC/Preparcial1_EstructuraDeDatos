package org.example.Ejercicio11;

import java.util.LinkedList;
import java.util.Queue;

public class MergeQueues <T>{
    public Queue<T> mergeQueues(Queue<T> cola1, Queue<T> cola2) {

        Queue<T> resultado = new LinkedList<>();

        while (!cola1.isEmpty() || !cola2.isEmpty()) {

            if (!cola1.isEmpty()) {
                resultado.add(cola1.poll());
            }

            if (!cola2.isEmpty()) {
                resultado.add(cola2.poll());
            }
        }

        return resultado;
    }
}
