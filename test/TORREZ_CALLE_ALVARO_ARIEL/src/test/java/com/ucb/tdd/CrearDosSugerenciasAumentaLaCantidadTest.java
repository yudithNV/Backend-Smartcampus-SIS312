package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CrearDosSugerenciasAumentaLaCantidadTest {

    @Test
    public void crearDosSugerenciasAumentaLaCantidad() throws Exception{

        //REQ: Al crear 2 sugerencias, la cantidad de sugerencias debe ser 2

        //1. Preparacion de la prueba
        SugerenciaService service = new SugerenciaService();

        //2. Logica de la prueba
        service.crearSugerencia(1, "INFRAESTRUCTURA", "Poner mas enchufes en la biblioteca");
        service.crearSugerencia(1, "CLASES", "Grabar las clases virtuales");

        //3. Verificacion o Assert
        assertEquals(2,service.cantidadSugerencias());
    }
}
