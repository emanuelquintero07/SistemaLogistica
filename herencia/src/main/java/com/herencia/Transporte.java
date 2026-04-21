package com.herencia;

public class Transporte {

    private String idTransporte;
    private double combustible;
    private double capacidadCarga;

    // Constructor
    public Transporte(String idTransporte, double combustible, double capacidadCarga) {
        this.idTransporte = idTransporte;
        this.combustible = combustible;
        this.capacidadCarga = capacidadCarga;
    }

    // Getter y Setter de idTransporte
    public String getIdTransporte() {
        return idTransporte;
    }

    public void setIdTransporte(String idTransporte) {
        this.idTransporte = idTransporte;
    }

    // Setter con lógica: combustible entre 0 y 100
    public double getCombustible() {
        return combustible;
    }

    public void setCombustible(double nivel) {
        if (nivel < 0) {
            this.combustible = 0;
        } else if (nivel > 100) {
            this.combustible = 100;
        } else {
            this.combustible = nivel;
        }
    }

    // Setter con lógica: capacidadCarga no puede ser negativa
    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(double carga) {
        if (carga < 0) {
            System.out.println("Error: la capacidad de carga no puede ser negativa.");
        } else {
            this.capacidadCarga = carga;
        }
    }

    // Método viajar: resta 1 unidad de combustible por cada 10km
    public void viajar(int distancia) {
        double consumo = distancia / 10.0;
        setCombustible(this.combustible - consumo);
        System.out.println("Transporte " + idTransporte + " viajó " + distancia
                + " km. Combustible restante: " + this.combustible);
    }

    // Método mostrarDatos
    public void mostrarDatos() {
        System.out.println("--- Datos del Transporte ---");
        System.out.println("ID: " + idTransporte);
        System.out.println("Combustible: " + combustible);
        System.out.println("Capacidad de Carga: " + capacidadCarga);
    }
}
