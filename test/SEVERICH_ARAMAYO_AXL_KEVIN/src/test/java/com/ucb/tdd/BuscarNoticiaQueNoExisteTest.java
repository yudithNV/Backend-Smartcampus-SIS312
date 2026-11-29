package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class BuscarNoticiaQueNoExisteTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void buscarNoticiaQueNoExiste() throws Exception{

        //REQ: Si la noticia no existe, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        NoticiaService service = new NoticiaService();

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Noticia encontrada = service.buscarPorId(99);

        //3. Verificacion o Assert
        assertEquals(99,encontrada.getId());
    }
}
