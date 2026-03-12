package org.example.Ejercicio8;

import java.util.Stack;

public class Main {
    //preguntar al profesor porq no se ni como iniciarlo
    public static void main(String[] args) {
        Stack<Integer> pila = new Stack<>();

        pila.push(4);
        pila.push(3);
        pila.push(2);
        pila.push(1);
        pila.push(5);

        Pair<Stack<Integer>, Stack<Integer>> resultado =
                SplitStack.splitStack(pila, 2);

        System.out.println("Subpila 1: " + resultado.getFirst());
        System.out.println("Subpila 2: " + resultado.getSecond());
    }
}
