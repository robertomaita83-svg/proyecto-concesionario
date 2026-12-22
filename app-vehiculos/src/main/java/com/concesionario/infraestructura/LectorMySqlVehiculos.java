package com.concesionario.infraestructura;

import com.concesionario.dominio.LectorVehiculos;
import com.concesionario.dominio.Vehiculo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class LectorMySqlVehiculos implements LectorVehiculos {

    private static final String URL = "jdbc:mysql://localhost:3308/concesionariodb?useSSL=false&serverTimezone=UTC";
    private static final String USER = "admin";
    private static final String PASS = "admin";

    @Override
    public List<Vehiculo> leer(String nombreArchivo) {
        List<Vehiculo> lista = new ArrayList<>();
        String sql = "SELECT placa, marca, modelo, anio, precio, estado FROM vehiculos";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
                 PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Vehiculo v = new Vehiculo();
                    String placa = rs.getString("placa");
                    v.setMarca(rs.getString("marca"));
                    v.setModelo(rs.getString("modelo"));
                    v.setAno(rs.getInt("anio"));
                    v.setPrecio(rs.getDouble("precio"));
                    v.setChasis("CHS-" + placa);
                    lista.add(v);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error leyendo vehiculos desde MySQL: " + e.getMessage(), e);
        }
        return lista;
    }
}