package org.example.Ejercicio5;

import java.util.Stack;

public class Main {

    public static void main(String[] args) {

        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(5);

        StackSplicer splicer = new StackSplicer();
        Stack<Integer> removed = splicer.spliceStack(s, 1, 3);

        System.out.println("Stack original: " + s);
        System.out.println("Stack removido: " + removed);
    }
}

