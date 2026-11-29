package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class PublicarNoticiaTest {

    @Test
    public void publicarNoticia() throws Exception{

        //REQ: Al publicar una noticia, su estado debe cambiar a PUBLICADO

        //1. Preparacion de la prueba
        NoticiaService service = new NoticiaService();
        Noticia noticia = service.crearNoticia("Inicio de clases", "Las clases inician el lunes", 1);

        //2. Logica de la prueba
        service.publicarNoticia(noticia.getId(), 1);

        //3. Verificacion o Assert
        assertEquals("PUBLICADO",noticia.getEstado());
    }
}
