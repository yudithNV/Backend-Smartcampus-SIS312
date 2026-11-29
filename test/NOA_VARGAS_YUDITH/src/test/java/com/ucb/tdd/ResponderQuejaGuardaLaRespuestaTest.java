package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class ResponderQuejaGuardaLaRespuestaTest {

    @Test
    public void responderQuejaGuardaLaRespuesta() throws Exception{

        //REQ: Al responder una queja, se debe guardar la respuesta del administrador

        //1. Preparacion de la prueba
        QuejaService service = new QuejaService();
        Queja queja = service.crearQueja(1, "Proyector", "El aula 5 no tiene proyector");

        //2. Logica de la prueba
        service.responder(queja.getId(), "Se instalo un proyector nuevo");

        //3. Verificacion o Assert
        assertEquals("Se instalo un proyector nuevo",queja.getRespuesta());
    }
}
