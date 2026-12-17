package com.concesionario.dominio;

public class Configuracion {
    private String tipoArchivo;
    private String nombreArchivo;
    private String tipoSalida;
    private String nombreArchivoHTML;
    private String nombrePlantillaHTML;

    public Configuracion() {
    }

    public Configuracion(String tipoArchivo, String nombreArchivo, String tipoSalida,
                         String nombreArchivoHTML, String nombrePlantillaHTML) {
        this.tipoArchivo = tipoArchivo;
        this.nombreArchivo = nombreArchivo;
        this.tipoSalida = tipoSalida;
        this.nombreArchivoHTML = nombreArchivoHTML;
        this.nombrePlantillaHTML = nombrePlantillaHTML;
    }

    public String getTipoArchivo() {
        return tipoArchivo;
    }

    public void setTipoArchivo(String tipoArchivo) {
        this.tipoArchivo = tipoArchivo;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getTipoSalida() {
        return tipoSalida;
    }

    public void setTipoSalida(String tipoSalida) {
        this.tipoSalida = tipoSalida;
    }

    public String getNombreArchivoHTML() {
        return nombreArchivoHTML;
    }

    public void setNombreArchivoHTML(String nombreArchivoHTML) {
        this.nombreArchivoHTML = nombreArchivoHTML;
    }

    public String getNombrePlantillaHTML() {
        return nombrePlantillaHTML;
    }

    public void setNombrePlantillaHTML(String nombrePlantillaHTML) {
        this.nombrePlantillaHTML = nombrePlantillaHTML;
    }
}