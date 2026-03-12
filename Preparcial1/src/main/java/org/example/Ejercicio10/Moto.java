package org.example.Ejercicio10;

public class Moto extends Vehiculo {

    private String nombre;

    public Moto(String nombre){
        this.nombre = nombre;
    }
    @Override
    public void alquilarVehiculo() {
        System.out.println("Moto alquilada");
    }

    public void conducir() {
        System.out.println("La moto " + nombre +  " se esta conduciendo");
    }


}

