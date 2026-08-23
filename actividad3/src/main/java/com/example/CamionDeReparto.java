package com.example;

public class CamionDeReparto 

extends Transporte {

    private boolean tieneRefrigeracion;


    public CamionDeReparto(String idTransporte, double combustible, double capacidadCarga, boolean tieneRefrigeracion) {

        super(idTransporte, combustible, capacidadCarga);
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    public boolean isTieneRefrigeracion() {
        return tieneRefrigeracion;
    }

    @Override
    public void viajar(int distancia) { 

        double consumo;

        if (tieneRefrigeracion) {
            consumo = (distancia / 10.0) * 2;
        } else {
            consumo = distancia / 10.0;
        }

        setCombustible(getCombustible() - consumo);

        System.out.println(getIdTransporte() + " (Camión) recorrió "  + distancia + " km.");

        System.out.println("Consumo: " + consumo);
        System.out.println("Combustible restante: "
                + getCombustible());
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Refrigeración: "
                + (tieneRefrigeracion ? "Sí" : "No"));
    }
}