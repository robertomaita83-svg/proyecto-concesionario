package com.concesionario;

import java.util.List;

public class SalidaConsola implements SalidaDatos {

    @Override
    public void mostrar(List<Vehiculo> vehiculos) {
        System.out.println("=== REPORTE DE VEHICULOS (CONSOLA) ===");
        System.out.println("Total cargados: " + vehiculos.size());
        for (Vehiculo v : vehiculos) {
            System.out.println(v);
        }
    }
}