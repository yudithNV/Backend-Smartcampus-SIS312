package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class BuscarUsuarioQueNoExisteTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void buscarUsuarioQueNoExiste() throws Exception{

        //REQ: Si el usuario no existe, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        UsuarioService service = new UsuarioService();

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Usuario encontrado = service.buscarPorId(99);

        //3. Verificacion o Assert
        assertEquals(99,encontrado.getId());
    }
}
