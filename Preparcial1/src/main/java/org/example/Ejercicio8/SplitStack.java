package org.example.Ejercicio8;

import java.util.Stack;

public class SplitStack {

    public static Pair<Stack<Integer>, Stack<Integer>> splitStack(Stack<Integer> pila, int i) {

        Stack<Integer> temp = new Stack<>();
        Stack<Integer> pila1 = new Stack<>();
        Stack<Integer> pila2 = new Stack<>();

        while (!pila.isEmpty()) {
            temp.push(pila.pop());
        }

        int pos = 0;

        while (!temp.isEmpty()) {
            int elemento = temp.pop();

            if (pos > i) {
                pila1.push(elemento);
            } else {
                pila2.push(elemento);
            }

            pos++;
        }

        return new Pair<>(pila1, pila2);
    }
}