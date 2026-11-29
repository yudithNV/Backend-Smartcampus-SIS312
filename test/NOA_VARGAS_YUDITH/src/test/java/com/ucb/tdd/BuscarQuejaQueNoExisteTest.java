package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class BuscarQuejaQueNoExisteTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void buscarQuejaQueNoExiste() throws Exception{

        //REQ: Si la queja no existe, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        QuejaService service = new QuejaService();

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Queja encontrada = service.buscarPorId(99);

        //3. Verificacion o Assert
        assertEquals(99,encontrada.getId());
    }
}
