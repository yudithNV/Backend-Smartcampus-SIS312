package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoCrearSugerenciaSinTextoTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noCrearSugerenciaSinTexto() throws Exception{

        //REQ: Si el texto esta vacio, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        SugerenciaService service = new SugerenciaService();

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Sugerencia sugerencia = service.crearSugerencia(1, "OTRO", "");

        //3. Verificacion o Assert
        assertEquals("",sugerencia.getTexto());
    }
}
