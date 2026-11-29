package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoResponderSugerenciaQueNoExisteTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noResponderSugerenciaQueNoExiste() throws Exception{

        //REQ: Si se responde una sugerencia que no existe, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        SugerenciaService service = new SugerenciaService();

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Sugerencia sugerencia = service.responderSugerencia(99, "Gracias por tu idea");

        //3. Verificacion o Assert
        assertEquals("Gracias por tu idea",sugerencia.getRespuesta());
    }
}
