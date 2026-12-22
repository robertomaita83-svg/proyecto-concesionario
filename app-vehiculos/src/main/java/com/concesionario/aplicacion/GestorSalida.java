package com.concesionario.aplicacion;

import com.concesionario.dominio.Configuracion;
import com.concesionario.dominio.SalidaDatos;
import com.concesionario.dominio.Vehiculo;
import com.concesionario.infraestructura.SalidaConsola;
import com.concesionario.infraestructura.SalidaHtml;
import com.concesionario.infraestructura.SalidaLog;
import com.concesionario.presentacion.SalidaVentana;
import java.util.List;

public class GestorSalida {

    private final Configuracion config;

    public GestorSalida(Configuracion config) {
        this.config = config;
    }

    public void mostrar(List<Vehiculo> vehiculosValidos) throws Exception {
        String tipo = config.getTipoSalida() == null ? "consola" : config.getTipoSalida().trim().toLowerCase();

        SalidaDatos salida;
        switch (tipo) {
            case "ventana":
                salida = new SalidaVentana();
                break;
            case "html":
                salida = new SalidaHtml(config.getNombreArchivoHTML());
                break;
            case "log":
                salida = new SalidaLog("salida_vehiculos.log");
                break;
            case "consola":
            default:
                salida = new SalidaConsola();
                break;
        }

        salida.mostrar(vehiculosValidos);
    }
}	