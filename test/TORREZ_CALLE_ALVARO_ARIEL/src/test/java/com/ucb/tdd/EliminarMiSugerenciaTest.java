package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class EliminarMiSugerenciaTest {

    @Test
    public void eliminarMiSugerencia() throws Exception{

        //REQ: Un estudiante puede eliminar su propia sugerencia

        //1. Preparacion de la prueba
        SugerenciaService service = new SugerenciaService();
        Sugerencia sugerencia = service.crearSugerencia(1, "CLASES", "Grabar las clases virtuales");

        //2. Logica de la prueba
        service.eliminarSugerencia(sugerencia.getId(), 1);

        //3. Verificacion o Assert
        assertEquals(0,service.cantidadSugerencias());
    }
}
