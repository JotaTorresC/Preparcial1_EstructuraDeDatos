package org.example.Ejercicio10;

public class Camion extends Vehiculo {
    private String nombre;

    public Camion (String nombre) {
        this.nombre = nombre;

    }
    @Override
    public void alquilarVehiculo() {
        System.out.println("Camion alquilado");
    }

    public void cargar() {
        System.out.println("El " + nombre +" se esta cargando");
    }
}
