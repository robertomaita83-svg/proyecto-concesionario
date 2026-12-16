package com.concesionario.infraestructura;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.List;
import com.concesionario.dominio.SalidaDatos;
import com.concesionario.dominio.Vehiculo;

public class SalidaHtml implements SalidaDatos {
    private final String rutaHtml;

    public SalidaHtml(String rutaHtml) {
        this.rutaHtml = rutaHtml;
    }

    @Override
    public void mostrar(List<Vehiculo> vehiculos) throws Exception {
        try (PrintWriter pw = new PrintWriter(new FileWriter(rutaHtml))) {
            pw.println("<!DOCTYPE html>");
            pw.println("<html lang=\"es\"><head><meta charset=\"UTF-8\"><title>Vehiculos</title>");
            pw.println("<style>table{border-collapse:collapse;width:80%;font-family:Arial;}th,td{border:1px solid #ccc;padding:8px;text-align:left;}</style>");
            pw.println("</head><body>");
            pw.println("<h2>Listado de Vehiculos</h2>");
            pw.println("<table><tr><th>Marca</th><th>Modelo</th><th>Ano</th><th>Chasis</th><th>Precio</th></tr>");
            for (Vehiculo v : vehiculos) {
                pw.println("<tr><td>" + v.getMarca() + "</td><td>" + v.getModelo() + "</td><td>"
                        + v.getAno() + "</td><td>" + v.getChasis() + "</td><td>$" + v.getPrecio() + "</td></tr>");
            }
            pw.println("</table></body></html>");
        }
    }
}