package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class EditarCorreoDeUsuarioTest {

    @Test
    public void editarCorreoDeUsuario() throws Exception{

        //REQ: Al editar un usuario, se debe actualizar su correo

        //1. Preparacion de la prueba
        UsuarioService service = new UsuarioService();
        Usuario usuario = service.crearUsuario("Ana Perez", "ana@ucb.edu.bo", "ESTUDIANTE");

        //2. Logica de la prueba
        service.editarUsuario(usuario.getId(), "Ana Perez", "ana.perez@ucb.edu.bo");

        //3. Verificacion o Assert
        assertEquals("ana.perez@ucb.edu.bo",service.buscarPorId(usuario.getId()).getCorreo());
    }
}
