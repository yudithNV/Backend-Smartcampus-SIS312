package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class EditarNombreDelEventoTest {

    @Test
    public void editarNombreDelEvento() throws Exception{

        //REQ: El autor del evento puede cambiar su nombre

        //1. Preparacion de la prueba
        EventoService service = new EventoService();
        Evento evento = service.crearEvento("Feria de Ciencias", 1, 50);

        //2. Logica de la prueba
        service.editarEvento(evento.getId(), "Feria de Ciencias 2026", 1);

        //3. Verificacion o Assert
        assertEquals("Feria de Ciencias 2026",service.buscarPorId(evento.getId()).getNombre());
    }
}
