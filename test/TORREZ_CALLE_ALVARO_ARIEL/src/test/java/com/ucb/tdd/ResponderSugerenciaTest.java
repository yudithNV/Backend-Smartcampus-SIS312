package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class ResponderSugerenciaTest {

    @Test
    public void responderSugerencia() throws Exception{

        //REQ: Al responder una sugerencia, se debe guardar la respuesta del administrador

        //1. Preparacion de la prueba
        SugerenciaService service = new SugerenciaService();
        Sugerencia sugerencia = service.crearSugerencia(1, "INFRAESTRUCTURA", "Poner mas enchufes en la biblioteca");

        //2. Logica de la prueba
        service.responderSugerencia(sugerencia.getId(), "Se instalaran el proximo mes");

        //3. Verificacion o Assert
        assertEquals("Se instalaran el proximo mes",sugerencia.getRespuesta());
    }
}
