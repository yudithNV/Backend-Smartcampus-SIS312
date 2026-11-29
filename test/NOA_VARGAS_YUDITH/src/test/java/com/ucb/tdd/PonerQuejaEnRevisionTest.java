package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class PonerQuejaEnRevisionTest {

    @Test
    public void ponerQuejaEnRevision() throws Exception{

        //REQ: Al revisar una queja pendiente, su estado debe cambiar a EN_REVISION

        //1. Preparacion de la prueba
        QuejaService service = new QuejaService();
        Queja queja = service.crearQueja(1, "Proyector", "El aula 5 no tiene proyector");

        //2. Logica de la prueba
        service.ponerEnRevision(queja.getId());

        //3. Verificacion o Assert
        assertEquals("EN_REVISION",queja.getEstado());
    }
}
