package org.example.Ejercicio10;

import java.util.List;

public class SistemaAlquilar {

    public static void alquilarVehiculos(List<? extends Vehiculo> lista) {

        for (Vehiculo vehiculo : lista) {
            vehiculo.alquilarVehiculo();
        }

    }
}
