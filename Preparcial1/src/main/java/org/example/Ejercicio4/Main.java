package org.example.Ejercicio4;

import java.util.Iterator;

/*Implemente una clase genérica Repositorio<T> que utilice un List<T> interno
para almacenar objetos.Debe tener los métodos:

void agregar(T elemento)
T obtener(int indice)
Iterator<T> iterator()

Haga que Repositorio<T> se pueda recorrer con for-each.  Implemente
además un nuevo mecanismo personalizado que recorra la  lista de atrás hacia adelante.
 */
public class Main {
    public static void main(String[] args) {
        Repositorio<String> listaRepositorios = new Repositorio<>();

        listaRepositorios.agregar("hola");
        listaRepositorios.agregar("adios");
        listaRepositorios.agregar("silla");
        listaRepositorios.agregar("cama");

        String resultado = listaRepositorios.obtener(2);
        System.out.println(resultado);

        String resultado2 = listaRepositorios.obtenerV2(4);
        System.out.println(resultado2);

        Iterator<String> iterator = listaRepositorios.iteradorReversa();
        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }
}
