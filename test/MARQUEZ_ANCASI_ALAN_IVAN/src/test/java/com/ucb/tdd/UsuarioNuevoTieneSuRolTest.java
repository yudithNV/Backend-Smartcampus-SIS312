package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class UsuarioNuevoTieneSuRolTest {

    @Test
    public void usuarioNuevoTieneSuRol() throws Exception{

        //REQ: Al crear un usuario, se debe guardar el rol asignado

        //1. Preparacion de la prueba
        UsuarioService service = new UsuarioService();

        //2. Logica de la prueba
        Usuario usuario = service.crearUsuario("Luis Rojas", "luis@ucb.edu.bo", "PUBLICADOR");

        //3. Verificacion o Assert
        assertEquals("PUBLICADOR",usuario.getRol());
    }
}
