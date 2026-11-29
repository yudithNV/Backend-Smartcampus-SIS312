package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoCrearEventoSinNombreTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noCrearEventoSinNombre() throws Exception{

        //REQ: Si el nombre del evento esta vacio, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        EventoService service = new EventoService();

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Evento evento = service.crearEvento("", 1, 50);

        //3. Verificacion o Assert
        assertEquals("",evento.getNombre());
    }
}
