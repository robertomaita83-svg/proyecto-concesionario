package com.concesionario;

import com.concesionario.aplicacion.ValidadorVehiculo;
import com.concesionario.dominio.LectorVehiculos;
import com.concesionario.dominio.SalidaDatos;
import com.concesionario.dominio.Vehiculo;
import com.concesionario.infraestructura.LectorJsonVehiculos;
import com.concesionario.infraestructura.LectorTxtVehiculos;
import com.concesionario.infraestructura.SalidaConsola;
import com.concesionario.infraestructura.SalidaHtml;
import com.concesionario.infraestructura.SalidaLog;
import java.util.List;
import java.util.Scanner;
import com.concesionario.dominio.DatoInvalidoException;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Ingresa la ruta o nombre del archivo (ej. ../vehiculos.json o ../vehiculos.txt): ");
            String rutaArchivo = scanner.nextLine().trim();

            System.out.print("Ingresa el tipo de formato (json / txt): ");
            String tipo = scanner.nextLine().trim().toLowerCase();

            LectorVehiculos lector;
            if ("json".equals(tipo)) {
                lector = new LectorJsonVehiculos();
            } else if ("txt".equals(tipo)) {
                lector = new LectorTxtVehiculos();
            } else {
                throw new IllegalArgumentException("Tipo de formato no soportado: " + tipo + ". Usa 'json' o 'txt'.");
            }

            List<Vehiculo> vehiculos = lector.leer(rutaArchivo);

            ValidadorVehiculo validador = new ValidadorVehiculo();
            validador.validarLista(vehiculos);

            System.out.println("Elige el medio de salida:");
            System.out.println("1. Consola");
            System.out.println("2. Archivo LOG (salida_vehiculos.log)");
            System.out.println("3. Archivo HTML (salida_vehiculos.html)");
            System.out.print("Opcion (1/2/3): ");
            String opcionSalida = scanner.nextLine().trim();

            SalidaDatos salida;
            switch (opcionSalida) {
                case "1":
                    salida = new SalidaConsola();
                    break;
                case "2":
                    salida = new SalidaLog("salida_vehiculos.log");
                    break;
                case "3":
                    salida = new SalidaHtml("salida_vehiculos.html");
                    break;
                default:
                    throw new IllegalArgumentException("Opcion de salida no valida: " + opcionSalida);
            }

            salida.mostrar(vehiculos);
            System.out.println("Proceso completado con exito.");

        } catch (DatoInvalidoException e) {
            System.err.println("Error de validacion de datos: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error en la aplicacion: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}