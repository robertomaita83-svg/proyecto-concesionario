package com.concesionario.infraestructura;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.List;
import com.concesionario.dominio.LectorVehiculos;
import com.concesionario.dominio.Vehiculo;

public class LectorJsonVehiculos implements LectorVehiculos {
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public List<Vehiculo> leer(String rutaArchivo) throws Exception {
        File archivo = new File(rutaArchivo);
        return mapper.readValue(archivo, new TypeReference<List<Vehiculo>>() {});
    }
}