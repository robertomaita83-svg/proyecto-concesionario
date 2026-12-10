package com.concesionario;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.List;

public class App {
    public static void main(String[] args) {
        ObjectMapper mapper = new ObjectMapper();
        File archivoJson = new File("../vehiculos.json");

        try {
            List<Vehiculo> vehiculos = mapper.readValue(
                    archivoJson,
                    new TypeReference<List<Vehiculo>>() {}
            );

            System.out.println("Total de vehiculos cargados: " + vehiculos.size());
            for (Vehiculo v : vehiculos) {
                System.out.println(v);
            }
        } catch (Exception e) {
            System.err.println("Error al leer vehiculos.json: " + e.getMessage());
            e.printStackTrace();
        }
    }
}