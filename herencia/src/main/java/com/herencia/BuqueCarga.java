package com.herencia;

public class BuqueCarga extends Transporte {

    private int cantidadContenedores;

    // Constructor usando super()
    public BuqueCarga(String idTransporte, double combustible,
                      double capacidadCarga, int cantidadContenedores) {
        super(idTransporte, combustible, capacidadCarga);
        this.cantidadContenedores = cantidadContenedores;
    }

    public int getCantidadContenedores() {
        return cantidadContenedores;
    }

    public void setCantidadContenedores(int cantidadContenedores) {
        this.cantidadContenedores = cantidadContenedores;
    }

    // Método propio del buque
    public void atracarEnPuerto() {
        System.out.println("El buque " + getIdTransporte() + " está listo para descarga en el puerto.");
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Cantidad de Contenedores: " + cantidadContenedores);
    }
}

