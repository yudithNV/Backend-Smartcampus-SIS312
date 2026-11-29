package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CancelarInscripcionTest {

    @Test
    public void cancelarInscripcion() throws Exception{

        //REQ: Al cancelar la inscripcion, el estudiante debe salir de la lista de inscritos

        //1. Preparacion de la prueba
        EventoService service = new EventoService();
        Evento evento = service.crearEvento("Feria de Ciencias", 1, 50);
        service.inscribir(evento.getId(), 10);

        //2. Logica de la prueba
        service.cancelarInscripcion(evento.getId(), 10);

        //3. Verificacion o Assert
        assertEquals(0,evento.getInscritos().size());
    }
}
