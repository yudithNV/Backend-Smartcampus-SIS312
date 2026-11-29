package com.ucb.tdd;

import java.util.ArrayList;
import java.util.List;

public class QuejaService {

    private List<Queja> quejas = new ArrayList<>();
    private int siguienteId = 1;

    public Queja crearQueja(int idEstudiante, String titulo, String descripcion) throws Exception {

        if (titulo == null || titulo.equals("")) {
            throw new Exception("El titulo es obligatorio");
        }
        if (descripcion == null || descripcion.equals("")) {
            throw new Exception("La descripcion es obligatoria");
        }
        Queja queja = new Queja(siguienteId, idEstudiante, titulo, descripcion);
        siguienteId++;
        quejas.add(queja);
        return queja;
    }

    public Queja buscarPorId(int id) throws Exception {

        for (Queja queja : quejas) {
            if (queja.getId() == id) {
                return queja;
            }
        }
        throw new Exception("Queja no encontrada");
    }

    public List<Queja> listarPorEstudiante(int idEstudiante) {

        List<Queja> resultado = new ArrayList<>();
        for (Queja queja : quejas) {
            if (queja.getIdEstudiante() == idEstudiante) {
                resultado.add(queja);
            }
        }
        return resultado;
    }

    public Queja ponerEnRevision(int id) throws Exception {

        Queja queja = buscarPorId(id);
        if (!queja.getEstado().equals("PENDIENTE")) {
            throw new Exception("La queja ya fue revisada");
        }
        queja.setEstado("EN_REVISION");
        return queja;
    }

    public Queja responder(int id, String respuesta) throws Exception {

        Queja queja = buscarPorId(id);
        if (respuesta == null || respuesta.equals("")) {
            throw new Exception("La respuesta es obligatoria");
        }
        queja.setRespuesta(respuesta);
        queja.setEstado("RESUELTO");
        return queja;
    }

    public int cantidadQuejas() {
        return quejas.size();
    }
}
