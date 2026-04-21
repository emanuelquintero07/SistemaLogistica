package com.herencia;

public class CamionDeReparto extends Transporte {

    private boolean tieneRefrigeracion;

    // Constructor usando super()
    public CamionDeReparto(String idTransporte, double combustible,
                           double capacidadCarga, boolean tieneRefrigeracion) {
        super(idTransporte, combustible, capacidadCarga);
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    public boolean isTieneRefrigeracion() {
        return tieneRefrigeracion;
    }

    public void setTieneRefrigeracion(boolean tieneRefrigeracion) {
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    // Sobrescritura: si tiene refrigeración consume el doble (2 por cada 10km)
    @Override
    public void viajar(int distancia) {
        if (tieneRefrigeracion) {
            double consumo = (distancia / 10.0) * 2;
            setCombustible(getCombustible() - consumo);
            System.out.println("Camión " + getIdTransporte() + " (con refrigeración) viajó "
                    + distancia + " km. Combustible restante: " + getCombustible());
        } else {
            super.viajar(distancia);
        }
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Tiene Refrigeración: " + tieneRefrigeracion);
    }
}

