package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoCrearUsuarioSinNombreTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noCrearUsuarioSinNombre() throws Exception{

        //REQ: Si el nombre esta vacio, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        UsuarioService service = new UsuarioService();

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Usuario usuario = service.crearUsuario("", "ana@ucb.edu.bo", "ESTUDIANTE");

        //3. Verificacion o Assert
        assertEquals("",usuario.getNombre());
    }
}
