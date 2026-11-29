package com.ucb.tdd;

import static org.junit.Assert.assertNull;
import org.junit.Test;

public class SugerenciaNuevaNoTieneRespuestaTest {

    @Test
    public void sugerenciaNuevaNoTieneRespuesta() throws Exception{

        //REQ: Una sugerencia nueva todavia no debe tener respuesta

        //1. Preparacion de la prueba
        SugerenciaService service = new SugerenciaService();

        //2. Logica de la prueba
        Sugerencia sugerencia = service.crearSugerencia(1, "CLASES", "Grabar las clases virtuales");

        //3. Verificacion o Assert
        assertNull(sugerencia.getRespuesta());
    }
}
