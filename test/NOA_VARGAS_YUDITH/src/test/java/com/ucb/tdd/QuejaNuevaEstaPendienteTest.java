package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class QuejaNuevaEstaPendienteTest {

    @Test
    public void quejaNuevaEstaPendiente() throws Exception{

        //REQ: Toda queja nueva debe quedar con estado PENDIENTE

        //1. Preparacion de la prueba
        QuejaService service = new QuejaService();

        //2. Logica de la prueba
        Queja queja = service.crearQueja(1, "Proyector", "El aula 5 no tiene proyector");

        //3. Verificacion o Assert
        assertEquals("PENDIENTE",queja.getEstado());
    }
}
