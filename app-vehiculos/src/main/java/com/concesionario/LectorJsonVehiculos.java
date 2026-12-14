package com.concesionario;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.List;

public class LectorJsonVehiculos implements LectorVehiculos {
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public List<Vehiculo> leer(String rutaArchivo) throws Exception {
        File archivo = new File(rutaArchivo);
        return mapper.readValue(archivo, new TypeReference<List<Vehiculo>>() {});
    }
}