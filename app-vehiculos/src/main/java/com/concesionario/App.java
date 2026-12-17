package com.concesionario;

import com.concesionario.aplicacion.ConfiguracionServicio;
import com.concesionario.aplicacion.GestorSalida;
import com.concesionario.aplicacion.ValidadorVehiculo;
import com.concesionario.aplicacion.VehiculoRepositorioFactory;
import com.concesionario.dominio.Configuracion;
import com.concesionario.dominio.LectorVehiculos;
import com.concesionario.dominio.Vehiculo;

import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main(String[] args) {
        try {
            Configuracion config = ConfiguracionServicio.cargar("configuracion.json");

            LectorVehiculos lector = VehiculoRepositorioFactory.obtener(
                    config.getTipoArchivo(),
                    config.getNombreArchivo()
            );

            ValidadorVehiculo validador = new ValidadorVehiculo();
            List<Vehiculo> vehiculosValidos = new ArrayList<>();

            for (Vehiculo v : lector.leer(config.getNombreArchivo())) {
                try {
                    validador.validarVehiculo(v);
                    vehiculosValidos.add(v);
                } catch (Exception e) {
                    System.err.println("Vehículo descartado -> " + e.getMessage());
                }
            }

            GestorSalida gestorSalida = new GestorSalida(config);
            gestorSalida.mostrar(vehiculosValidos);
        } catch (Exception e) {
            System.err.println("Error en la aplicación: " + e.getMessage());
            e.printStackTrace();
        }
    }
}