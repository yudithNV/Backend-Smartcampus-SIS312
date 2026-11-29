package com.ucb.tdd;

import java.util.ArrayList;
import java.util.List;

public class Evento {

    private int id;
    private String nombre;
    private int idAutor;
    private int capacidad;
    private List<Integer> inscritos = new ArrayList<>();

    public Evento(int id, String nombre, int idAutor, int capacidad) {
        this.id = id;
        this.nombre = nombre;
        this.idAutor = idAutor;
        this.capacidad = capacidad;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIdAutor() {
        return idAutor;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public List<Integer> getInscritos() {
        return inscritos;
    }
}
