package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class BuscarEventoPorIdTest {

    @Test
    public void buscarEventoPorId() throws Exception{

        //REQ: Al buscar un evento por su id, se debe retornar ese evento

        //1. Preparacion de la prueba
        EventoService service = new EventoService();
        Evento creado = service.crearEvento("Feria de Ciencias", 1, 50);

        //2. Logica de la prueba
        Evento encontrado = service.buscarPorId(creado.getId());

        //3. Verificacion o Assert
        assertEquals("Feria de Ciencias",encontrado.getNombre());
    }
}
