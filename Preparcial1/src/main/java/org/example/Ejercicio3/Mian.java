package org.example.Ejercicio3;

import java.util.LinkedHashSet;
import java.util.Set;

//Dado el siguiente código escribir que imprime la ejecución del programa

public class Mian {
        public static void main(String[] args) {
            Set set = new LinkedHashSet();
            set.add(new String("Chicago"));
            set.add(new String("Boston"));
            set.add(new String("Alabama"));
            set.add(new String("Chicago"));
            System.out.println(set);
        }
    //escribe chicago, boston, alabama
    //no escribe el ultimo chicgo porque los set no permiten duplicados
}
