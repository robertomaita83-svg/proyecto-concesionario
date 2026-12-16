package com.concesionario.aplicacion;

import java.util.List;
import com.concesionario.dominio.DatoInvalidoException;
import com.concesionario.dominio.Vehiculo;

public class ValidadorVehiculo {

    public void validarVehiculo(Vehiculo v) throws DatoInvalidoException {
        if (v == null) {
            throw new DatoInvalidoException("El objeto Vehiculo no puede ser nulo.");
        }
        if (v.getMarca() == null || v.getMarca().trim().isEmpty()) {
            throw new DatoInvalidoException("La marca del vehículo es obligatoria.");
        }
        if (v.getModelo() == null || v.getModelo().trim().isEmpty()) {
            throw new DatoInvalidoException("El modelo del vehículo es obligatorio.");
        }
        if (v.getChasis() == null || v.getChasis().trim().isEmpty()) {
            throw new DatoInvalidoException("El chasis del vehículo es obligatorio.");
        }
        if (v.getAno() < 1950 || v.getAno() > 2027) {
            throw new DatoInvalidoException("Año inválido (" + v.getAno() + ") para el vehículo " + v.getMarca() + " " + v.getModelo() + ".");
        }
        if (v.getPrecio() <= 0) {
            throw new DatoInvalidoException("El precio debe ser mayor a 0 para el vehículo " + v.getMarca() + " " + v.getModelo() + ".");
        }
    }

    public void validarLista(List<Vehiculo> vehiculos) throws DatoInvalidoException {
        if (vehiculos == null || vehiculos.isEmpty()) {
            throw new DatoInvalidoException("La lista de vehículos está vacía.");
        }
        for (Vehiculo v : vehiculos) {
            validarVehiculo(v);
        }
    }
}