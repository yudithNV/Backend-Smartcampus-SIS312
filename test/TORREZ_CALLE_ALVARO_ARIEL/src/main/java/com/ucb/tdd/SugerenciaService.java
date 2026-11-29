package com.ucb.tdd;

import java.util.ArrayList;
import java.util.List;

public class SugerenciaService {

    private final List<String> CATEGORIAS = List.of("INFRAESTRUCTURA", "TRAMITES", "CLASES", "OTRO");
    private List<Sugerencia> sugerencias = new ArrayList<>();
    private int siguienteId = 1;

    public Sugerencia crearSugerencia(int idEstudiante, String categoria, String texto) throws Exception {

        if (!CATEGORIAS.contains(categoria)) {
            throw new Exception("Categoria invalida: " + categoria);
        }
        if (texto == null || texto.equals("")) {
            throw new Exception("El texto de la sugerencia es obligatorio");
        }
        Sugerencia sugerencia = new Sugerencia(siguienteId, idEstudiante, categoria, texto);
        siguienteId++;
        sugerencias.add(sugerencia);
        return sugerencia;
    }

    public Sugerencia buscarPorId(int id) throws Exception {

        for (Sugerencia sugerencia : sugerencias) {
            if (sugerencia.getId() == id) {
                return sugerencia;
            }
        }
        throw new Exception("Sugerencia no encontrada");
    }

    public List<Sugerencia> misSugerencias(int idEstudiante) {

        List<Sugerencia> resultado = new ArrayList<>();
        for (Sugerencia sugerencia : sugerencias) {
            if (sugerencia.getIdEstudiante() == idEstudiante) {
                resultado.add(sugerencia);
            }
        }
        return resultado;
    }

    public void eliminarSugerencia(int id, int idEstudiante) throws Exception {

        Sugerencia sugerencia = buscarPorId(id);
        if (sugerencia.getIdEstudiante() != idEstudiante) {
            throw new Exception("No tienes permiso para eliminar esta sugerencia");
        }
        sugerencias.remove(sugerencia);
    }

    public Sugerencia responderSugerencia(int id, String respuesta) throws Exception {

        Sugerencia sugerencia = buscarPorId(id);
        if (respuesta == null || respuesta.equals("")) {
            throw new Exception("La respuesta es obligatoria");
        }
        sugerencia.setRespuesta(respuesta);
        return sugerencia;
    }

    public int cantidadSugerencias() {
        return sugerencias.size();
    }
}
