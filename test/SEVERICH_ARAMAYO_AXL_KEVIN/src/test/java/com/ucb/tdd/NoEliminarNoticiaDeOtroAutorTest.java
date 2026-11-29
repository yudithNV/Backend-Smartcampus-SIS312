package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoEliminarNoticiaDeOtroAutorTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noEliminarNoticiaDeOtroAutor() throws Exception{

        //REQ: Si un usuario que no es el autor elimina la noticia, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        NoticiaService service = new NoticiaService();
        Noticia noticia = service.crearNoticia("Inicio de clases", "Las clases inician el lunes", 1);

        exception.expect(Exception.class);
        //2. Logica de la prueba
        service.eliminarNoticia(noticia.getId(), 2);

        //3. Verificacion o Assert
        assertEquals(1,service.cantidadNoticias());
    }
}
