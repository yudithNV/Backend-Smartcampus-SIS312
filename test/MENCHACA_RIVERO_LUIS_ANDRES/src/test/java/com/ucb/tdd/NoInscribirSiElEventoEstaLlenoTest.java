package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoInscribirSiElEventoEstaLlenoTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noInscribirSiElEventoEstaLleno() throws Exception{

        //REQ: Si el evento llego a su capacidad maxima, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        EventoService service = new EventoService();
        Evento evento = service.crearEvento("Taller de Java", 1, 1);
        service.inscribir(evento.getId(), 10);

        exception.expect(Exception.class);
        //2. Logica de la prueba
        service.inscribir(evento.getId(), 11);

        //3. Verificacion o Assert
        assertEquals(2,evento.getInscritos().size());
    }
}
