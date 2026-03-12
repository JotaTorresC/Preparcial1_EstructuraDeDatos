package org.example.Ejercicio7;

public class ComparadorNumerico implements ComparadorPropio<Integer>{

    @Override
    public int comparador(Integer valor1, Integer valor2) {
        return valor1 - valor2;
    }
}
