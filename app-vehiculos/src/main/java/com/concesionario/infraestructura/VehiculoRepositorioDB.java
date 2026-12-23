package com.concesionario.infraestructura;

import com.concesionario.dominio.LectorVehiculos;
import com.concesionario.dominio.Vehiculo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VehiculoRepositorioDB implements LectorVehiculos {

    protected static final String sqlConsultaPorCodigo =
            "SELECT codigo, marca, modelo, ano, precio, chasis FROM vehiculos WHERE codigo = ?";
    protected static final String sqlInsertar =
            "INSERT INTO vehiculos (codigo, marca, modelo, ano, precio, chasis) VALUES (?, ?, ?, ?, ?, ?)";
    protected static final String sqlDelete =
            "DELETE FROM vehiculos WHERE codigo = ?";
    protected static final String sqlUpdate =
            "UPDATE vehiculos SET marca = ?, modelo = ?, ano = ?, precio = ?, chasis = ? WHERE codigo = ?";

    private final Connection conexion;

    public VehiculoRepositorioDB(Connection conexion) {
        this.conexion = conexion;
    }

    @Override
    public List<Vehiculo> leer(String ruta) {
        return new ArrayList<>();
    }

    public boolean existe(String codigo) {
        try (PreparedStatement ps = conexion.prepareStatement(sqlConsultaPorCodigo)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al verificar existencia del vehiculo: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean grabar(Vehiculo vehiculo) {
        if (vehiculo == null || vehiculo.getCodigo() == null || vehiculo.getCodigo().isBlank()) {
            return false;
        }
        if (existe(vehiculo.getCodigo())) {
            return false;
        }
        try (PreparedStatement ps = conexion.prepareStatement(sqlInsertar)) {
            ps.setString(1, vehiculo.getCodigo());
            ps.setString(2, vehiculo.getMarca());
            ps.setString(3, vehiculo.getModelo());
            ps.setInt(4, vehiculo.getAno());
            ps.setDouble(5, vehiculo.getPrecio());
            ps.setString(6, vehiculo.getChasis());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al grabar vehiculo en MySQL: " + e.getMessage(), e);
        }
    }
}