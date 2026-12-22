package com.concesionario.infraestructura;

import com.concesionario.dominio.Cliente;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class ClienteRepositorioJSON {
    private final String rutaArchivo;
    private final ObjectMapper mapper = new ObjectMapper();

    public ClienteRepositorioJSON(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public List<Cliente> listar() throws IOException {
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) {
            return Collections.emptyList();
        }
        return mapper.readValue(archivo, new TypeReference<List<Cliente>>() {});
    }
}