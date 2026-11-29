package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class EditarContenidoDeNoticiaTest {

    @Test
    public void editarContenidoDeNoticia() throws Exception{

        //REQ: El autor puede cambiar el contenido de su noticia

        //1. Preparacion de la prueba
        NoticiaService service = new NoticiaService();
        Noticia noticia = service.crearNoticia("Inicio de clases", "Las clases inician el lunes", 1);

        //2. Logica de la prueba
        service.editarNoticia(noticia.getId(), "Inicio de clases", "Las clases inician el martes", 1);

        //3. Verificacion o Assert
        assertEquals("Las clases inician el martes",noticia.getContenido());
    }
}
