package com.concesionario.dominio;

import java.util.List;

public interface LectorVehiculos {
    List<Vehiculo> leer(String rutaArchivo) throws Exception;
}