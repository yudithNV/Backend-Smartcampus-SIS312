package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CrearUsuarioCorrectamenteTest {

    @Test
    public void crearUsuarioCorrectamente() throws Exception{

        //REQ: Al crear un usuario, se debe guardar con el nombre ingresado

        //1. Preparacion de la prueba
        UsuarioService service = new UsuarioService();

        //2. Logica de la prueba
        Usuario usuario = service.crearUsuario("Ana Perez", "ana@ucb.edu.bo", "ESTUDIANTE");

        //3. Verificacion o Assert
        assertEquals("Ana Perez",usuario.getNombre());
    }
}
