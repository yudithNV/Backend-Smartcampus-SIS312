package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class EliminarEventoTest {

    @Test
    public void eliminarEvento() throws Exception{

        //REQ: El autor del evento puede eliminarlo

        //1. Preparacion de la prueba
        EventoService service = new EventoService();
        Evento evento = service.crearEvento("Feria de Ciencias", 1, 50);

        //2. Logica de la prueba
        service.eliminarEvento(evento.getId(), 1);

        //3. Verificacion o Assert
        assertEquals(0,service.cantidadEventos());
    }
}
