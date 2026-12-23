package com.concesionario.infraestructura;

import com.concesionario.dominio.LectorVehiculos;
import com.concesionario.dominio.Vehiculo;
import java.util.ArrayList;
import java.util.List;

public class LectorMySqlVehiculos implements LectorVehiculos {

    @Override
    public List<Vehiculo> leer(String ruta) {
        return new ArrayList<>();
    }

    @Override
    public boolean grabar(Vehiculo vehiculo) {
        return false;
    }
}