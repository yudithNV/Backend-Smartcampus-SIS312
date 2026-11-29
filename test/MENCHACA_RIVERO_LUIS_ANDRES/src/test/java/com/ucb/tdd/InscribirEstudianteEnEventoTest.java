package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class InscribirEstudianteEnEventoTest {

    @Test
    public void inscribirEstudianteEnEvento() throws Exception{

        //REQ: Al inscribir a un estudiante, debe aparecer en la lista de inscritos

        //1. Preparacion de la prueba
        EventoService service = new EventoService();
        Evento evento = service.crearEvento("Feria de Ciencias", 1, 50);

        //2. Logica de la prueba
        service.inscribir(evento.getId(), 10);

        //3. Verificacion o Assert
        assertEquals(1,evento.getInscritos().size());
    }
}
