package com.concesionario.aplicacion;

import com.concesionario.dominio.SalidaDatos;
import com.concesionario.infraestructura.SalidaConsola;
import com.concesionario.infraestructura.SalidaHtml;
import com.concesionario.infraestructura.SalidaLog;
import com.concesionario.presentacion.SalidaVentana;

public class SalidaFactory {
    public static SalidaDatos crear(String tipo) {
        return crear(tipo, null);
    }

    public static SalidaDatos crear(String tipo, String rutaArchivo) {
        if (tipo == null) {
            return new SalidaConsola();
        }
        switch (tipo.toLowerCase()) {
            case "html":
                return new SalidaHtml(rutaArchivo != null ? rutaArchivo : "salida_vehiculos.html");
            case "log":
                return new SalidaLog(rutaArchivo != null ? rutaArchivo : "salida_vehiculos.log");
            case "ventana":
                return new SalidaVentana();
            default:
                return new SalidaConsola();
        }
    }
}