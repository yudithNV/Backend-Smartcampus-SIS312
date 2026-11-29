package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoEditarNoticiaDeOtroAutorTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noEditarNoticiaDeOtroAutor() throws Exception{

        //REQ: Si un usuario que no es el autor edita la noticia, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        NoticiaService service = new NoticiaService();
        Noticia noticia = service.crearNoticia("Inicio de clases", "Las clases inician el lunes", 1);

        exception.expect(Exception.class);
        //2. Logica de la prueba
        service.editarNoticia(noticia.getId(), "Otro titulo", "Otro contenido", 2);

        //3. Verificacion o Assert
        assertEquals("Otro titulo",noticia.getTitulo());
    }
}
