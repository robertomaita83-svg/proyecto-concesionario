package com.concesionario.infraestructura;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import com.concesionario.dominio.LectorVehiculos;
import com.concesionario.dominio.Vehiculo;

public class LectorTxtVehiculos implements LectorVehiculos {

    @Override
    public List<Vehiculo> leer(String rutaArchivo) throws Exception {
        List<Vehiculo> vehiculos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int numeroLinea = 0;

            while ((linea = br.readLine()) != null) {
                numeroLinea++;
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linea.split(";");
                if (partes.length != 5) {
                    throw new IllegalArgumentException(
                        "Formato inválido en línea " + numeroLinea + ": se esperaban 5 campos separados por ';'"
                    );
                }

                Vehiculo v = new Vehiculo();
                v.setMarca(partes[0].trim());
                v.setModelo(partes[1].trim());
                v.setAno(Integer.parseInt(partes[2].trim()));
                v.setChasis(partes[3].trim());
                v.setPrecio(Double.parseDouble(partes[4].trim()));

                vehiculos.add(v);
            }
        }

        return vehiculos;
    }
}