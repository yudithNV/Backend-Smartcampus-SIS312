package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoCancelarSiNoEstabaInscritoTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noCancelarSiNoEstabaInscrito() throws Exception{

        //REQ: Si el estudiante no estaba inscrito, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        EventoService service = new EventoService();
        Evento evento = service.crearEvento("Feria de Ciencias", 1, 50);

        exception.expect(Exception.class);
        //2. Logica de la prueba
        service.cancelarInscripcion(evento.getId(), 10);

        //3. Verificacion o Assert
        assertEquals(0,evento.getInscritos().size());
    }
}
