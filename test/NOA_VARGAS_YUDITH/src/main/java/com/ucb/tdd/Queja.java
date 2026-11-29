package com.ucb.tdd;

public class Queja {

    private int id;
    private int idEstudiante;
    private String titulo;
    private String descripcion;
    private String estado;
    private String respuesta;

    public Queja(int id, int idEstudiante, String titulo, String descripcion) {
        this.id = id;
        this.idEstudiante = idEstudiante;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = "PENDIENTE";
    }

    public int getId() {
        return id;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }
}
