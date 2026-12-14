package com.concesionario;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.List;

public class SalidaLog implements SalidaDatos {
    private final String rutaLog;

    public SalidaLog(String rutaLog) {
        this.rutaLog = rutaLog;
    }

    @Override
    public void mostrar(List<Vehiculo> vehiculos) throws Exception {
        try (PrintWriter pw = new PrintWriter(new FileWriter(rutaLog, true))) {
            pw.println("[" + LocalDateTime.now() + "] Total vehiculos: " + vehiculos.size());
            for (Vehiculo v : vehiculos) {
                pw.println("  - " + v);
            }
            pw.println("----------------------------------------");
        }
    }
}