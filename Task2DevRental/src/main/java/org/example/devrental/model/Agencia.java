package org.example.devrental.model;

import java.util.ArrayList;
import java.util.List;

public class Agencia {
    private List<Vehiculo> inventario = new ArrayList();
    private List<Alquiler> alquileres = new ArrayList();

    public Agencia() {
        this.cargarVehiculosIniciales();
    }

    private void cargarVehiculosIniciales() {
        this.inventario.add(new Coche("ABC123", "Toyota", "Corolla", (double)45.0F, 4));
        this.inventario.add(new Coche("XYZ987", "Chevrolet", "Spark", (double)35.0F, 2));
        this.inventario.add(new Motocicleta("MOTO1", "Yamaha", "FZ", (double)25.0F, 150));
    }

    public List<Vehiculo> getInventario() {
        return this.inventario;
    }

    public void registrarAlquiler(Alquiler alquiler) {
        this.alquileres.add(alquiler);
    }

    public List<Alquiler> getAlquileres() {
        return this.alquileres;
    }
}
