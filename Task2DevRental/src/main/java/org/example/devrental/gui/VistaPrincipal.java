package org.example.devrental.gui;

import javax.swing.*;
import org.example.devrental.model.Coche;
import org.example.devrental.model.Motocicleta;
import org.example.devrental.model.Vehiculo;
import org.example.devrental.persistence.MongoVehiculoRepository;
import org.example.devrental.repository.IVehiculoRepository;
import org.example.devrental.service.VehiculoService;

public class VistaPrincipal extends JFrame {

    private JPanel mainPanel;
    private JTextField txtPlaca;
    private JTextField txtMarca;
    private JTextField txtModelo;
    private JTextField txtPrecioDia;
    private JComboBox<String> cmbTipoVehiculo;
    private JButton btnRegistrar;

    private final VehiculoService vehiculoService;

    public VistaPrincipal(VehiculoService service) {
        this.vehiculoService = service;

        setContentPane(mainPanel);
        setTitle("DevRental - DIP Implementado");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);

        cmbTipoVehiculo.addItem("Coche");
        cmbTipoVehiculo.addItem("Motocicleta");

        btnRegistrar.addActionListener(e -> {
            try {
                String placa = txtPlaca.getText();
                String marca = txtMarca.getText();
                String modelo = txtModelo.getText();
                double precio = Double.parseDouble(txtPrecioDia.getText());
                String tipo = (String) cmbTipoVehiculo.getSelectedItem();

                Vehiculo v;
                if ("Coche".equals(tipo)) {
                    v = new Coche(placa, marca, modelo, precio, 4);
                } else {
                    v = new Motocicleta(placa, marca, modelo, precio, 250);
                }

                vehiculoService.registrarVehiculo(v);
                JOptionPane.showMessageDialog(this, "Vehículo registrado con éxito");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public static void main(String[] args) {
        IVehiculoRepository repo = new MongoVehiculoRepository();
        VehiculoService service = new VehiculoService(repo);

        SwingUtilities.invokeLater(() ->
                new VistaPrincipal(service).setVisible(true)
        );
    }

    private void createUIComponents() {
    }
}
