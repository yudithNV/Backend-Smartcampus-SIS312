package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoEditarEventoDeOtroAutorTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noEditarEventoDeOtroAutor() throws Exception{

        //REQ: Si un usuario que no es el autor edita el evento, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        EventoService service = new EventoService();
        Evento evento = service.crearEvento("Feria de Ciencias", 1, 50);

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Evento editado = service.editarEvento(evento.getId(), "Otro nombre", 2);

        //3. Verificacion o Assert
        assertEquals("Otro nombre",editado.getNombre());
    }
}
