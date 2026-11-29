package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CrearDosQuejasAumentaLaCantidadTest {

    @Test
    public void crearDosQuejasAumentaLaCantidad() throws Exception{

        //REQ: Al crear 2 quejas, la cantidad de quejas debe ser 2

        //1. Preparacion de la prueba
        QuejaService service = new QuejaService();

        //2. Logica de la prueba
        service.crearQueja(1, "Proyector", "El aula 5 no tiene proyector");
        service.crearQueja(1, "Wifi", "No hay internet en la biblioteca");

        //3. Verificacion o Assert
        assertEquals(2,service.cantidadQuejas());
    }
}
