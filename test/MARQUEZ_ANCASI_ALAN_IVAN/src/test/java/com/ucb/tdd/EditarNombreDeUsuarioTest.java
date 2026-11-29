package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class EditarNombreDeUsuarioTest {

    @Test
    public void editarNombreDeUsuario() throws Exception{

        //REQ: Al editar un usuario, se debe actualizar su nombre

        //1. Preparacion de la prueba
        UsuarioService service = new UsuarioService();
        Usuario usuario = service.crearUsuario("Ana Perez", "ana@ucb.edu.bo", "ESTUDIANTE");

        //2. Logica de la prueba
        service.editarUsuario(usuario.getId(), "Ana Maria Perez", "ana@ucb.edu.bo");

        //3. Verificacion o Assert
        assertEquals("Ana Maria Perez",service.buscarPorId(usuario.getId()).getNombre());
    }
}
