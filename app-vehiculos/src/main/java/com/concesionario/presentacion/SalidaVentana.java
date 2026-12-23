package com.concesionario.presentacion;

import com.concesionario.dominio.LectorVehiculos;
import com.concesionario.dominio.SalidaDatos;
import com.concesionario.dominio.Vehiculo;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class SalidaVentana extends JFrame implements SalidaDatos {

    private final LectorVehiculos repositorio;

    private final JTextField txtCodigo = new JTextField();
    private final JTextField txtMarca = new JTextField();
    private final JTextField txtModelo = new JTextField();
    private final JTextField txtAno = new JTextField();
    private final JTextField txtPrecio = new JTextField();
    private final JTextField txtChasis = new JTextField();

    private final JButton btnGrabar = new JButton("Grabar");
    private final JButton btnBorrar = new JButton("Borrar");

    private final DefaultTableModel modeloTabla = new DefaultTableModel(
            new Object[]{"Codigo", "Marca", "Modelo", "Ano", "Precio", "Chasis"}, 0
    );
    private final JTable tablaVehiculos = new JTable(modeloTabla);

    public SalidaVentana() {
        this(null);
    }

    public SalidaVentana(LectorVehiculos repositorio) {
        this.repositorio = repositorio;
        inicializarComponentes();
        configurarEventos();
    }

    private void inicializarComponentes() {
        setTitle("Concesionario - Vehiculos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel panelForm = new JPanel(new GridLayout(7, 2, 6, 6));
        panelForm.add(new JLabel("Codigo:"));
        panelForm.add(txtCodigo);
        panelForm.add(new JLabel("Marca:"));
        panelForm.add(txtMarca);
        panelForm.add(new JLabel("Modelo:"));
        panelForm.add(txtModelo);
        panelForm.add(new JLabel("Ano:"));
        panelForm.add(txtAno);
        panelForm.add(new JLabel("Precio:"));
        panelForm.add(txtPrecio);
        panelForm.add(new JLabel("Chasis:"));
        panelForm.add(txtChasis);
        panelForm.add(btnGrabar);
        panelForm.add(btnBorrar);

        add(panelForm, BorderLayout.NORTH);
        add(new JScrollPane(tablaVehiculos), BorderLayout.CENTER);
        pack();
        setLocationRelativeTo(null);
    }

    @Override
    public void mostrar(List<Vehiculo> vehiculos) {
        modeloTabla.setRowCount(0);
        if (vehiculos != null) {
            for (Vehiculo v : vehiculos) {
                modeloTabla.addRow(new Object[]{
                    v.getCodigo(),
                    v.getMarca(),
                    v.getModelo(),
                    v.getAno(),
                    v.getPrecio(),
                    v.getChasis()
                });
            }
        }
        setVisible(true);
    }

    public JButton getBtnGrabar() {
        return btnGrabar;
    }

    public JButton getBtnBorrar() {
        return btnBorrar;
    }

    public Vehiculo leerDatos() {
        String codigo = txtCodigo.getText().trim();
        String marca = txtMarca.getText().trim();
        String modelo = txtModelo.getText().trim();
        int ano = Integer.parseInt(txtAno.getText().trim());
        double precio = Double.parseDouble(txtPrecio.getText().trim());
        String chasis = txtChasis.getText().trim();
        return new Vehiculo(codigo, marca, modelo, ano, precio, chasis);
    }

    public void cargarDatos(int fila) {
        if (fila < 0 || fila >= modeloTabla.getRowCount()) {
            return;
        }
        txtCodigo.setText(String.valueOf(modeloTabla.getValueAt(fila, 0)));
        txtMarca.setText(String.valueOf(modeloTabla.getValueAt(fila, 1)));
        txtModelo.setText(String.valueOf(modeloTabla.getValueAt(fila, 2)));
        txtAno.setText(String.valueOf(modeloTabla.getValueAt(fila, 3)));
        txtPrecio.setText(String.valueOf(modeloTabla.getValueAt(fila, 4)));
        txtChasis.setText(String.valueOf(modeloTabla.getValueAt(fila, 5)));
    }

    private void configurarEventos() {
        tablaVehiculos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarDatos(tablaVehiculos.getSelectedRow());
            }
        });

        btnGrabar.addActionListener(e -> {
            if (repositorio == null) {
                JOptionPane.showMessageDialog(this, "No hay repositorio configurado.");
                return;
            }
            try {
                Vehiculo vehiculo = leerDatos();
                boolean guardado = repositorio.grabar(vehiculo);
                if (guardado) {
                    JOptionPane.showMessageDialog(this, "Registro guardado en MySQL.");
                } else {
                    JOptionPane.showMessageDialog(this, "El codigo ya existe o los datos no son validos.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Revisa los campos numericos (Ano / Precio).");
            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
    }
}