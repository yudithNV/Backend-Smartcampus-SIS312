package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoCrearSugerenciaConCategoriaInvalidaTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noCrearSugerenciaConCategoriaInvalida() throws Exception{

        //REQ: Si la categoria no es INFRAESTRUCTURA, TRAMITES, CLASES u OTRO, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        SugerenciaService service = new SugerenciaService();

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Sugerencia sugerencia = service.crearSugerencia(1, "DEPORTES", "Hacer un campeonato");

        //3. Verificacion o Assert
        assertEquals("DEPORTES",sugerencia.getCategoria());
    }
}
