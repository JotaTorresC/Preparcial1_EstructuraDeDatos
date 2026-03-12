package org.example.Ejercicio10;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Auto> autos = new ArrayList<>();
        autos.add(new Auto());
        autos.add(new Auto());
        SistemaAlquilar.alquilarVehiculos(autos);

        Moto moto1 = new Moto("mt09");
        List<Moto> motos = new ArrayList<>();
        motos.add(moto1);
        SistemaAlquilar.alquilarVehiculos(motos);
        moto1.conducir();


        Camion camion1 = new Camion("tractor");
        List<Camion> camiones = new ArrayList<>();
        camiones.add(camion1);
        SistemaAlquilar.alquilarVehiculos(camiones);
        camion1.cargar();






    }
}

