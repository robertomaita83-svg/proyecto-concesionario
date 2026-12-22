package com.concesionario.infraestructura;

import com.concesionario.dominio.Vehiculo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculoRepositorioDB {
    private final String url;
    private final String user;
    private final String password;

    public VehiculoRepositorioDB(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    public List<Vehiculo> listar() throws SQLException {
        List<Vehiculo> lista = new ArrayList<>();
        String sql = "SELECT marca, modelo, anio, precio FROM vehiculos";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Vehiculo v = new Vehiculo();
                // Ajusta setters según tu Vehiculo.java
                lista.add(v);
            }
        }
        return lista;
    }
}