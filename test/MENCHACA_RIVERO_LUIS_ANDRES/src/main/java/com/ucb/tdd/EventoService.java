package com.ucb.tdd;

import java.util.ArrayList;
import java.util.List;

public class EventoService {

    private List<Evento> eventos = new ArrayList<>();
    private int siguienteId = 1;

    public Evento crearEvento(String nombre, int idAutor, int capacidad) throws Exception {

        if (nombre == null || nombre.equals("")) {
            throw new Exception("El nombre del evento es obligatorio");
        }
        if (capacidad <= 0) {
            throw new Exception("La capacidad debe ser mayor a cero");
        }
        Evento evento = new Evento(siguienteId, nombre, idAutor, capacidad);
        siguienteId++;
        eventos.add(evento);
        return evento;
    }

    public Evento buscarPorId(int id) throws Exception {

        for (Evento evento : eventos) {
            if (evento.getId() == id) {
                return evento;
            }
        }
        throw new Exception("Evento no encontrado");
    }

    public Evento editarEvento(int id, String nuevoNombre, int idUsuario) throws Exception {

        Evento evento = buscarPorId(id);
        if (evento.getIdAutor() != idUsuario) {
            throw new Exception("No tienes permiso para editar este evento");
        }
        evento.setNombre(nuevoNombre);
        return evento;
    }

    public void eliminarEvento(int id, int idUsuario) throws Exception {

        Evento evento = buscarPorId(id);
        if (evento.getIdAutor() != idUsuario) {
            throw new Exception("No tienes permiso para eliminar este evento");
        }
        eventos.remove(evento);
    }

    public Evento inscribir(int idEvento, int idEstudiante) throws Exception {

        Evento evento = buscarPorId(idEvento);
        if (evento.getInscritos().contains(idEstudiante)) {
            throw new Exception("Ya estas inscrito en este evento");
        }
        if (evento.getInscritos().size() >= evento.getCapacidad()) {
            throw new Exception("El evento ha alcanzado su capacidad maxima");
        }
        evento.getInscritos().add(idEstudiante);
        return evento;
    }

    public Evento cancelarInscripcion(int idEvento, int idEstudiante) throws Exception {

        Evento evento = buscarPorId(idEvento);
        if (!evento.getInscritos().contains(idEstudiante)) {
            throw new Exception("No estabas inscrito en este evento");
        }
        evento.getInscritos().remove(Integer.valueOf(idEstudiante));
        return evento;
    }

    public int cantidadEventos() {
        return eventos.size();
    }
}
