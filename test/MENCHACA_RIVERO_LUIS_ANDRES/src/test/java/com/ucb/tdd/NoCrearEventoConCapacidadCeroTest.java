package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoCrearEventoConCapacidadCeroTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noCrearEventoConCapacidadCero() throws Exception{

        //REQ: Si la capacidad es cero, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        EventoService service = new EventoService();

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Evento evento = service.crearEvento("Feria de Ciencias", 1, 0);

        //3. Verificacion o Assert
        assertEquals(0,evento.getCapacidad());
    }
}
