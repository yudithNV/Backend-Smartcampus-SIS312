package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoRevisarUnaQuejaDosVecesTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noRevisarUnaQuejaDosVeces() throws Exception{

        //REQ: Si la queja ya fue revisada, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        QuejaService service = new QuejaService();
        Queja queja = service.crearQueja(1, "Proyector", "El aula 5 no tiene proyector");
        service.ponerEnRevision(queja.getId());

        exception.expect(Exception.class);
        //2. Logica de la prueba
        service.ponerEnRevision(queja.getId());

        //3. Verificacion o Assert
        assertEquals("EN_REVISION",queja.getEstado());
    }
}
