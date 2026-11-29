package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoResponderSugerenciaSinTextoTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noResponderSugerenciaSinTexto() throws Exception{

        //REQ: Si la respuesta esta vacia, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        SugerenciaService service = new SugerenciaService();
        Sugerencia sugerencia = service.crearSugerencia(1, "INFRAESTRUCTURA", "Poner mas enchufes en la biblioteca");

        exception.expect(Exception.class);
        //2. Logica de la prueba
        service.responderSugerencia(sugerencia.getId(), "");

        //3. Verificacion o Assert
        assertEquals("",sugerencia.getRespuesta());
    }
}
