package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoCrearQuejaSinTituloTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noCrearQuejaSinTitulo() throws Exception{

        //REQ: Si el titulo esta vacio, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        QuejaService service = new QuejaService();

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Queja queja = service.crearQueja(1, "", "El aula 5 no tiene proyector");

        //3. Verificacion o Assert
        assertEquals("",queja.getTitulo());
    }
}
