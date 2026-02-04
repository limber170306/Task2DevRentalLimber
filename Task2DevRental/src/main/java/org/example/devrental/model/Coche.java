package org.example.devrental.model;

public class Coche extends Vehiculo {
    private int numPuertas;

    public Coche(String placa, String marca, String modelo, double precioDia, int numPuertas) {
        super(placa, marca, modelo, precioDia);
        this.setNumPuertas(numPuertas);
    }

    public int getNumPuertas() {
        return this.numPuertas;
    }

    public final void setNumPuertas(int numPuertas) {
        if (numPuertas <= 0) {
            throw new IllegalArgumentException("El número de puertas debe ser mayor que 0.");
        } else {
            this.numPuertas = numPuertas;
        }
    }

    public String getInfoDetallada() {
        String var10000 = this.getMarca();
        return "Coche - " + var10000 + " " + this.getModelo() + " | Puertas: " + this.numPuertas + " | Precio/Día: $" + String.format("%.2f", this.getPrecioDia());
    }
}
