package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CrearEventoCorrectamenteTest {

    @Test
    public void crearEventoCorrectamente() throws Exception{

        //REQ: Al crear un evento, se debe guardar con el nombre ingresado

        //1. Preparacion de la prueba
        EventoService service = new EventoService();

        //2. Logica de la prueba
        Evento evento = service.crearEvento("Feria de Ciencias", 1, 50);

        //3. Verificacion o Assert
        assertEquals("Feria de Ciencias",evento.getNombre());
    }
}
