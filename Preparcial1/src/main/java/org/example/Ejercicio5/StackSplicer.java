package org.example.Ejercicio5;

import java.util.Stack;

public class StackSplicer {

    public Stack<Integer> spliceStack(Stack<Integer> s, int i, int j) {

        Stack<Integer> temp = new Stack<>();
        Stack<Integer> result = new Stack<>();

        // invertir la pila para acceder desde el fondo
        while (!s.isEmpty()) {
            temp.push(s.pop());
        }

        int pos = 0;

        // recorrer desde el fondo
        while (!temp.isEmpty()) {
            int val = temp.pop();

            if (pos >= i && pos < j) {
                result.push(val);   // elementos que se extraen
            } else {
                s.push(val);        // elementos que permanecen
            }

            pos++;
        }

        return result;
    }
}