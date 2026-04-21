package com.herencia;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // 1. Instanciación Segura
        CamionDeReparto camion = new CamionDeReparto("CAM-001", 100, 5000, true);
        BuqueCarga buque = new BuqueCarga("BUQ-001", 100, 50000, 50);

        // 2. Prueba de Fuego (Validación del setter)
        System.out.println("=== Prueba de Fuego ===");
        camion.setCombustible(-20);
        System.out.println("Combustible tras setCombustible(-20): " + camion.getCombustible());
        // Resultado esperado: 0.0

        System.out.println();

        // Mostrar datos iniciales
        System.out.println("=== Datos Iniciales ===");
        camion.mostrarDatos();
        System.out.println();
        buque.mostrarDatos();
        buque.atracarEnPuerto();

        System.out.println();

        // Restaurar combustible para la demo de polimorfismo
        camion.setCombustible(100);
        buque.setCombustible(100);

        // 3. Demostración de Polimorfismo con ArrayList
        System.out.println("=== Demostración de Polimorfismo ===");
        ArrayList<Transporte> flota = new ArrayList<>();
        flota.add(camion);
        flota.add(buque);

        for (Transporte t : flota) {
            t.viajar(100);
        }
        // El camión gasta el doble por refrigeración, el buque consume normal
    }
}