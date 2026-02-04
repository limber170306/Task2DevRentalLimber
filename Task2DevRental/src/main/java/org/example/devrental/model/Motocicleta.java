package org.example.devrental.model;

public class Motocicleta extends Vehiculo {
    private int cilindrada;

    public Motocicleta(String placa, String marca, String modelo, double precioDia, int cilindrada) {
        super(placa, marca, modelo, precioDia);
        this.setCilindrada(cilindrada);
    }

    public int getCilindrada() {
        return this.cilindrada;
    }

    public final void setCilindrada(int cilindrada) {
        if (cilindrada <= 0) {
            throw new IllegalArgumentException("La cilindrada debe ser mayor que 0.");
        } else {
            this.cilindrada = cilindrada;
        }
    }

    public String getInfoDetallada() {
        String var10000 = this.getMarca();
        return "Motocicleta - " + var10000 + " " + this.getModelo() + " | Cilindrada: " + this.cilindrada + "cc | Precio/Día: $" + String.format("%.2f", this.getPrecioDia());
    }
}
