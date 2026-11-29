package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoResponderQuejaSinTextoTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noResponderQuejaSinTexto() throws Exception{

        //REQ: Si la respuesta esta vacia, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        QuejaService service = new QuejaService();
        Queja queja = service.crearQueja(1, "Proyector", "El aula 5 no tiene proyector");

        exception.expect(Exception.class);
        //2. Logica de la prueba
        service.responder(queja.getId(), "");

        //3. Verificacion o Assert
        assertEquals("RESUELTO",queja.getEstado());
    }
}
