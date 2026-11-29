package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CrearQuejaCorrectamenteTest {

    @Test
    public void crearQuejaCorrectamente() throws Exception{

        //REQ: Al crear una queja, se debe guardar con el titulo ingresado

        //1. Preparacion de la prueba
        QuejaService service = new QuejaService();

        //2. Logica de la prueba
        Queja queja = service.crearQueja(1, "Proyector", "El aula 5 no tiene proyector");

        //3. Verificacion o Assert
        assertEquals("Proyector",queja.getTitulo());
    }
}
