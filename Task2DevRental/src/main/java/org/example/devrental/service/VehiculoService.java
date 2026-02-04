package org.example.devrental.service;

import org.example.devrental.model.Vehiculo;
import org.example.devrental.repository.IVehiculoRepository;

public class VehiculoService {
    private final IVehiculoRepository repository;

    public VehiculoService(IVehiculoRepository repository) {
        this.repository = repository;
    }

    public void registrarVehiculo(Vehiculo v) {
        System.out.println("Capa de Servicio: Registrando vehículo...");
        this.repository.guardar(v);
    }
}
