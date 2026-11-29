package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class EstudianteSinSugerenciasTieneListaVaciaTest {

    @Test
    public void estudianteSinSugerenciasTieneListaVacia() throws Exception{

        //REQ: Si un estudiante no tiene sugerencias, su lista debe estar vacia

        //1. Preparacion de la prueba
        SugerenciaService service = new SugerenciaService();
        service.crearSugerencia(1, "CLASES", "Grabar las clases virtuales");

        //2. Logica de la prueba
        int cantidad = service.misSugerencias(2).size();

        //3. Verificacion o Assert
        assertEquals(0,cantidad);
    }
}
