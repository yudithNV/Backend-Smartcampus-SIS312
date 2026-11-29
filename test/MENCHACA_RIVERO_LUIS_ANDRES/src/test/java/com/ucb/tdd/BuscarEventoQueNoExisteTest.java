package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class BuscarEventoQueNoExisteTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void buscarEventoQueNoExiste() throws Exception{

        //REQ: Si el evento no existe, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        EventoService service = new EventoService();

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Evento encontrado = service.buscarPorId(99);

        //3. Verificacion o Assert
        assertEquals(99,encontrado.getId());
    }
}
