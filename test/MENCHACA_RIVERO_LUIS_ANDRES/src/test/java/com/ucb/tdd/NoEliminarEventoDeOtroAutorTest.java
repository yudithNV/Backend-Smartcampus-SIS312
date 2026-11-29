package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoEliminarEventoDeOtroAutorTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noEliminarEventoDeOtroAutor() throws Exception{

        //REQ: Si un usuario que no es el autor elimina el evento, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        EventoService service = new EventoService();
        Evento evento = service.crearEvento("Feria de Ciencias", 1, 50);

        exception.expect(Exception.class);
        //2. Logica de la prueba
        service.eliminarEvento(evento.getId(), 2);

        //3. Verificacion o Assert
        assertEquals(1,service.cantidadEventos());
    }
}
