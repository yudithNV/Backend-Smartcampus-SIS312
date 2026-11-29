package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class BuscarSugerenciaQueNoExisteTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void buscarSugerenciaQueNoExiste() throws Exception{

        //REQ: Si la sugerencia no existe, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        SugerenciaService service = new SugerenciaService();

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Sugerencia encontrada = service.buscarPorId(99);

        //3. Verificacion o Assert
        assertEquals(99,encontrada.getId());
    }
}
