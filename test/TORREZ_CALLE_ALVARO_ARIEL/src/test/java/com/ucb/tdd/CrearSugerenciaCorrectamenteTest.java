package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CrearSugerenciaCorrectamenteTest {

    @Test
    public void crearSugerenciaCorrectamente() throws Exception{

        //REQ: Al crear una sugerencia, se debe guardar con el texto ingresado

        //1. Preparacion de la prueba
        SugerenciaService service = new SugerenciaService();

        //2. Logica de la prueba
        Sugerencia sugerencia = service.crearSugerencia(1, "INFRAESTRUCTURA", "Poner mas enchufes en la biblioteca");

        //3. Verificacion o Assert
        assertEquals("Poner mas enchufes en la biblioteca",sugerencia.getTexto());
    }
}
