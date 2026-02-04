package org.example.devrental.model;

import java.time.LocalDate;

public class Alquiler {
    private String cliente;
    private Vehiculo vehiculo;
    private int dias;
    private double total;
    private LocalDate fecha;

    public Alquiler(String cliente, Vehiculo vehiculo, int dias) {
        this.setCliente(cliente);
        this.setVehiculo(vehiculo);
        this.setDias(dias);
        this.total = vehiculo.calcularCostoTotal(dias);
        this.fecha = LocalDate.now();
    }

    public String getCliente() {
        return this.cliente;
    }

    public final void setCliente(String cliente) {
        if (cliente != null && !cliente.trim().isEmpty()) {
            this.cliente = cliente.trim();
        } else {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacío.");
        }
    }

    public Vehiculo getVehiculo() {
        return this.vehiculo;
    }

    public final void setVehiculo(Vehiculo vehiculo) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("Debe seleccionar un vehículo.");
        } else {
            this.vehiculo = vehiculo;
        }
    }

    public int getDias() {
        return this.dias;
    }

    public final void setDias(int dias) {
        if (dias <= 0) {
            throw new IllegalArgumentException("Los días deben ser mayores que 0.");
        } else {
            this.dias = dias;
        }
    }

    public double getTotal() {
        return this.total;
    }

    public LocalDate getFecha() {
        return this.fecha;
    }

    public double calcularCostoTotal() {
        return this.total;
    }

    public String toString() {
        String var10000 = this.cliente;
        return "Cliente: " + var10000 + " | Vehículo: " + this.vehiculo.getInfoDetallada() + " | Días: " + this.dias + " | Total: $" + String.format("%.2f", this.total) + " | Fecha: " + String.valueOf(this.fecha);
    }
}
