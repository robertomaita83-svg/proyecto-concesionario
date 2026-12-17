package com.concesionario.aplicacion;

import com.concesionario.dominio.Configuracion;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class ConfiguracionServicio {

    public static Configuracion cargar(String rutaArchivo) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(new File(rutaArchivo), Configuracion.class);
        } catch (Exception e) {
            throw new RuntimeException("Error al leer " + rutaArchivo + ": " + e.getMessage(), e);
        }
    }
}