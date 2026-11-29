package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CrearSugerenciaGuardaLaCategoriaTest {

    @Test
    public void crearSugerenciaGuardaLaCategoria() throws Exception{

        //REQ: Al crear una sugerencia, se debe guardar su categoria

        //1. Preparacion de la prueba
        SugerenciaService service = new SugerenciaService();

        //2. Logica de la prueba
        Sugerencia sugerencia = service.crearSugerencia(1, "TRAMITES", "Habilitar pagos en linea");

        //3. Verificacion o Assert
        assertEquals("TRAMITES",sugerencia.getCategoria());
    }
}
