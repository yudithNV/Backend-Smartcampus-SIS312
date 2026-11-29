package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoCrearNoticiaSinTituloTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noCrearNoticiaSinTitulo() throws Exception{

        //REQ: Si el titulo esta vacio, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        NoticiaService service = new NoticiaService();

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Noticia noticia = service.crearNoticia("", "Las clases inician el lunes", 1);

        //3. Verificacion o Assert
        assertEquals("",noticia.getTitulo());
    }
}
