package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoEliminarNoticiaQueNoExisteTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noEliminarNoticiaQueNoExiste() throws Exception{

        //REQ: Si se elimina una noticia que no existe, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        NoticiaService service = new NoticiaService();

        exception.expect(Exception.class);
        //2. Logica de la prueba
        service.eliminarNoticia(99, 1);

        //3. Verificacion o Assert
        assertEquals(0,service.cantidadNoticias());
    }
}
