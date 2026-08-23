package com.example;
import java.util.ArrayList;
public class Main {

    public static void main(String[] args) {
       CamionDeReparto  camion = new CamionDeReparto 
        ("CAM-001", 80, 20, true);

        BuqueCarga buque = new BuqueCarga
        ("BUQ-001", 80, 500, 50);

        System.out.println("===== DATOS INICIALES =====");

        camion.mostrarDatos();

        System.out.println();

        buque.mostrarDatos();

        System.out.println("\n===== PRUEBA DE VALIDACIÓN =====");

        camion.setCombustible(-20);

        System.out.println("Combustible actual del camión: "
            + camion.getCombustible());

        System.out.println("\n===== POLIMORFISMO =====");

        ArrayList<Transporte> flota = new ArrayList<>();

        flota.add(camion);
        flota.add(buque);

        for (Transporte transporte : flota) {

            transporte.viajar(100);

            System.out.println();
        }

        System.out.println("===== BUQUE =====");

        buque.atracarEnPuerto();

        System.out.println("\n===== DATOS FINALES =====");

        camion.mostrarDatos();

        System.out.println();

        buque.mostrarDatos();
    }
}