package com.ucb.tdd;

import java.util.ArrayList;
import java.util.List;

public class NoticiaService {

    private List<Noticia> noticias = new ArrayList<>();
    private int siguienteId = 1;

    public Noticia crearNoticia(String titulo, String contenido, int idAutor) throws Exception {

        if (titulo == null || titulo.equals("")) {
            throw new Exception("El titulo es obligatorio");
        }
        Noticia noticia = new Noticia(siguienteId, titulo, contenido, idAutor);
        siguienteId++;
        noticias.add(noticia);
        return noticia;
    }

    public Noticia buscarPorId(int id) throws Exception {

        for (Noticia noticia : noticias) {
            if (noticia.getId() == id) {
                return noticia;
            }
        }
        throw new Exception("Noticia no encontrada");
    }

    public Noticia editarNoticia(int id, String titulo, String contenido, int idUsuario) throws Exception {

        Noticia noticia = buscarPorId(id);
        if (noticia.getIdAutor() != idUsuario) {
            throw new Exception("No tienes permiso para editar esta noticia");
        }
        noticia.setTitulo(titulo);
        noticia.setContenido(contenido);
        return noticia;
    }

    public Noticia publicarNoticia(int id, int idUsuario) throws Exception {

        Noticia noticia = buscarPorId(id);
        if (noticia.getIdAutor() != idUsuario) {
            throw new Exception("No tienes permiso para publicar esta noticia");
        }
        noticia.setEstado("PUBLICADO");
        return noticia;
    }

    public void eliminarNoticia(int id, int idUsuario) throws Exception {

        Noticia noticia = buscarPorId(id);
        if (noticia.getIdAutor() != idUsuario) {
            throw new Exception("No tienes permiso para eliminar esta noticia");
        }
        noticias.remove(noticia);
    }

    public List<Noticia> listarPublicadas() {

        List<Noticia> resultado = new ArrayList<>();
        for (Noticia noticia : noticias) {
            if (noticia.getEstado().equals("PUBLICADO")) {
                resultado.add(noticia);
            }
        }
        return resultado;
    }

    public int cantidadNoticias() {
        return noticias.size();
    }
}
