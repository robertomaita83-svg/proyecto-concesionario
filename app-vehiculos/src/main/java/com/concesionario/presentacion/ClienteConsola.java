package com.concesionario.presentacion;

import com.concesionario.dominio.Cliente;
import java.util.List;

public class ClienteConsola {
    public void mostrar(List<Cliente> clientes) {
        System.out.println("=== CLIENTES ===");
        if (clientes == null || clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        for (Cliente c : clientes) {
            System.out.println(c.getCedula() + " | " + c.getNombre() + " | " + c.getTelefono());
        }
    }
}