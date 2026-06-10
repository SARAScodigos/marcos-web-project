package com.sarah.aservice.entity;

public class Servicio {
    private String icono;
    private String titulo;
    private String descripcion;

    public Servicio() {
    }

    public Servicio(String icono, String titulo, String descripcion) {
        this.icono = icono;
        this.titulo = titulo;
        this.descripcion = descripcion;
    }

    public String getIcono() {
        return icono;
    }

    public void setIcono(String icono) {
        this.icono = icono;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
