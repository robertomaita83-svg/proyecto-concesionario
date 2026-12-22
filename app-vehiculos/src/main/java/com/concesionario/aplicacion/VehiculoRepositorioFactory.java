package com.concesionario.aplicacion;

import com.concesionario.dominio.LectorVehiculos;
import com.concesionario.infraestructura.LectorJsonVehiculos;
import com.concesionario.infraestructura.LectorMySqlVehiculos;
import com.concesionario.infraestructura.LectorTxtVehiculos;

public class VehiculoRepositorioFactory {

    public static LectorVehiculos obtener(String tipoArchivo, String nombreArchivo) {
        if (tipoArchivo == null) {
            throw new IllegalArgumentException("El tipo de archivo en configuracion.json no puede ser nulo.");
        }
        switch (tipoArchivo.trim().toLowerCase()) {
            case "json":
                return new LectorJsonVehiculos();
            case "txt":
                return new LectorTxtVehiculos();
            case "db":
            case "mysql":
                return new LectorMySqlVehiculos();
            default:
                throw new IllegalArgumentException("Tipo de archivo no soportado: " + tipoArchivo);
        }
    }
}