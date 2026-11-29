package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoCrearQuejaSinDescripcionTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noCrearQuejaSinDescripcion() throws Exception{

        //REQ: Si la descripcion esta vacia, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        QuejaService service = new QuejaService();

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Queja queja = service.crearQueja(1, "Proyector", "");

        //3. Verificacion o Assert
        assertEquals("",queja.getDescripcion());
    }
}
