package com.concesionario.presentacion;

import com.concesionario.dominio.SalidaDatos;
import com.concesionario.dominio.Vehiculo;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class SalidaVentana implements SalidaDatos {

    @Override
    public void mostrar(List<Vehiculo> vehiculos) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Listado de Vehículos - Concesionario");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(750, 400);
            frame.setLocationRelativeTo(null);

            String[] columnas = {"Marca", "Modelo", "Año", "Chasis", "Precio"};
            DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0);

            for (Vehiculo v : vehiculos) {
                Object[] fila = {
                    v.getMarca(),
                    v.getModelo(),
                    v.getAno(),
                    v.getChasis(),
                    v.getPrecio()
                };
                modeloTabla.addRow(fila);
            }

            JTable tabla = new JTable(modeloTabla);
            frame.add(new JScrollPane(tabla));
            frame.setVisible(true);
        });
    }
}