package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoEliminarSugerenciaDeOtroEstudianteTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noEliminarSugerenciaDeOtroEstudiante() throws Exception{

        //REQ: Si un estudiante elimina la sugerencia de otro, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        SugerenciaService service = new SugerenciaService();
        Sugerencia sugerencia = service.crearSugerencia(1, "CLASES", "Grabar las clases virtuales");

        exception.expect(Exception.class);
        //2. Logica de la prueba
        service.eliminarSugerencia(sugerencia.getId(), 2);

        //3. Verificacion o Assert
        assertEquals(1,service.cantidadSugerencias());
    }
}
