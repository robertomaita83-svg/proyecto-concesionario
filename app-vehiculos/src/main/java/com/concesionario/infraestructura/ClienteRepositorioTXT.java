package com.concesionario.infraestructura;

import com.concesionario.dominio.Cliente;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepositorioTXT {
    private final String rutaArchivo;

    public ClienteRepositorioTXT(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public List<Cliente> listar() throws IOException {
        List<Cliente> clientes = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split("\\|");
                if (partes.length >= 3) {
                    clientes.add(new Cliente(
                        partes[0].trim(),
                        partes[1].trim(),
                        partes[2].trim()
                    ));
                }
            }
        }
        return clientes;
    }
}