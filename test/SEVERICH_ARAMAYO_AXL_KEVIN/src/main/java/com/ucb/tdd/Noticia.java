package com.ucb.tdd;

public class Noticia {

    private int id;
    private String titulo;
    private String contenido;
    private int idAutor;
    private String estado;

    public Noticia(int id, String titulo, String contenido, int idAutor) {
        this.id = id;
        this.titulo = titulo;
        this.contenido = contenido;
        this.idAutor = idAutor;
        this.estado = "BORRADOR";
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public int getIdAutor() {
        return idAutor;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
