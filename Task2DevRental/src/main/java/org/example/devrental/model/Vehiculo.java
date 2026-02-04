package org.example.devrental.model;

public abstract class Vehiculo implements Facturable {
    private String placa;
    private String marca;
    private String modelo;
    private double precioDia;

    public Vehiculo(String placa, String marca, String modelo, double precioDia) {
        this.setPlaca(placa);
        this.setMarca(marca);
        this.setModelo(modelo);
        this.setPrecioDia(precioDia);
    }

    public String getPlaca() {
        return this.placa;
    }

    public final void setPlaca(String placa) {
        if (placa != null && !placa.trim().isEmpty()) {
            this.placa = placa.trim().toUpperCase();
        } else {
            throw new IllegalArgumentException("La placa no puede estar vacía.");
        }
    }

    public String getMarca() {
        return this.marca;
    }

    public final void setMarca(String marca) {
        if (marca != null && !marca.trim().isEmpty()) {
            this.marca = marca.trim();
        } else {
            throw new IllegalArgumentException("La marca no puede estar vacía.");
        }
    }

    public String getModelo() {
        return this.modelo;
    }

    public final void setModelo(String modelo) {
        if (modelo != null && !modelo.trim().isEmpty()) {
            this.modelo = modelo.trim();
        } else {
            throw new IllegalArgumentException("El modelo no puede estar vacío.");
        }
    }

    public double getPrecioDia() {
        return this.precioDia;
    }

    public final void setPrecioDia(double precioDia) {
        if (precioDia <= (double)0.0F) {
            throw new IllegalArgumentException("El precio por día debe ser mayor que 0.");
        } else {
            this.precioDia = precioDia;
        }
    }

    public double calcularCostoTotal(int dias) {
        if (dias <= 0) {
            throw new IllegalArgumentException("Los días deben ser mayores que 0.");
        } else {
            return this.precioDia * (double)dias;
        }
    }

    public abstract String getInfoDetallada();

    public String toString() {
        String var10000 = this.marca;
        return var10000 + " " + this.modelo + " - Placa: " + this.placa + " - Precio/Día: $" + String.format("%.2f", this.precioDia);
    }
}
