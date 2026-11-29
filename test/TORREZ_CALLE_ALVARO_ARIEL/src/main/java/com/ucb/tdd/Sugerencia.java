package com.ucb.tdd;

public class Sugerencia {

    private int id;
    private int idEstudiante;
    private String categoria;
    private String texto;
    private String respuesta;

    public Sugerencia(int id, int idEstudiante, String categoria, String texto) {
        this.id = id;
        this.idEstudiante = idEstudiante;
        this.categoria = categoria;
        this.texto = texto;
    }

    public int getId() {
        return id;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getTexto() {
        return texto;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }
}
