package org.example.Ejercicio7;

public class ComparadorDeCadena implements ComparadorPropio<String>{
    @Override
    public int comparador(String valor1, String valor2) {
        return valor1.compareTo(valor2);
    }

}
