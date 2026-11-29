package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoResponderQuejaQueNoExisteTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noResponderQuejaQueNoExiste() throws Exception{

        //REQ: Si se responde una queja que no existe, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        QuejaService service = new QuejaService();

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Queja queja = service.responder(99, "Ya se soluciono");

        //3. Verificacion o Assert
        assertEquals("RESUELTO",queja.getEstado());
    }
}
