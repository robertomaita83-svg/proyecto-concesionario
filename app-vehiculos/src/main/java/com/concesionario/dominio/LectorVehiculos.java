package com.concesionario.dominio;

import java.util.List;

public interface LectorVehiculos {
    List<Vehiculo> leer(String ruta);
    boolean grabar(Vehiculo vehiculo);
}