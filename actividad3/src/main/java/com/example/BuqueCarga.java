package com.example;
public class BuqueCarga extends Transporte {

    private int cantidadContenedores;

    public BuqueCarga(String idTransporte, double combustible, double capacidadCarga, int cantidadContenedores) {
        super(idTransporte, combustible, capacidadCarga);
        this.cantidadContenedores = cantidadContenedores;
    }

    public int getCantidadContenedores() {
        return cantidadContenedores;
    }

    public void atracarEnPuerto() {
        System.out.println("El buque " + getIdTransporte() + " está listo para la descarga.");
    }
 

    @Override
    public void mostrarDatos() {

        System.out.println("ID Transporte: " + getIdTransporte());
        System.out.println("Combustible: " + getCombustible());
        System.out.println("Capacidad de carga: " + getCapacidadCarga());
        System.out.println("Cantidad de contenedores: " + cantidadContenedores);

        double costoViaje = getCombustible() * 2;

        System.out.println("Costo de Viaje: USD " + costoViaje);
    }
}