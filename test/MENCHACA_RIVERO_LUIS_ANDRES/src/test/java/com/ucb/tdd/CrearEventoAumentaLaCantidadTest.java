package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CrearEventoAumentaLaCantidadTest {

    @Test
    public void crearEventoAumentaLaCantidad() throws Exception{

        //REQ: Al crear 2 eventos, la cantidad de eventos debe ser 2

        //1. Preparacion de la prueba
        EventoService service = new EventoService();

        //2. Logica de la prueba
        service.crearEvento("Feria de Ciencias", 1, 50);
        service.crearEvento("Hackathon", 1, 30);

        //3. Verificacion o Assert
        assertEquals(2,service.cantidadEventos());
    }
}
