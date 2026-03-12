package org.example.Ejercicio7;

public class Main {
    /*Interfaz Genérica Comparador:
    Enunciado: Crea una interfaz genérica Comparador<T> que tenga un método
    comparar que reciba dos objetos del tipo T y retorne un valor int similar al método
    compareTo de Comparable.

    Requisitos:  Crea una implementación de la interfaz Comparador que permita comparar dos números,
    dos cadenas de texto o cualquier otro tipo que implemente esta interfaz.*/

    public static void main(String[] args) {
        ComparadorNumerico compararNumeros = new ComparadorNumerico();

        int resultado1 = compararNumeros.comparador(10, 46);

        if(resultado1 > 0){
            System.out.println("el primer numero es mayor");
        }else if (resultado1 < 0){
            System.out.println("el segundo numero es mayor");
        }else {
            System.out.println("ambos numeros son iguales");
        }

        ComparadorDeCadena comparadorString = new ComparadorDeCadena();

        String a = "Hola";
        String b = "Adios";

        int resultado = comparadorString.comparador(a, b);

        if (resultado > 0) {
            System.out.println(a + " es mayor");
        } else if (resultado < 0) {
            System.out.println(b + " es mayor");
        } else {
            System.out.println("Son iguales: " + a);
        }


    }
}
