package com.concesionario;

import java.util.List;

public interface LectorVehiculos {
    List<Vehiculo> leer(String rutaArchivo) throws Exception;
}