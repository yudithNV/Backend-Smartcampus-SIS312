package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class BuscarUsuarioPorIdTest {

    @Test
    public void buscarUsuarioPorId() throws Exception{

        //REQ: Al buscar un usuario por su id, se debe retornar ese usuario

        //1. Preparacion de la prueba
        UsuarioService service = new UsuarioService();
        Usuario creado = service.crearUsuario("Ana Perez", "ana@ucb.edu.bo", "ESTUDIANTE");

        //2. Logica de la prueba
        Usuario encontrado = service.buscarPorId(creado.getId());

        //3. Verificacion o Assert
        assertEquals("ana@ucb.edu.bo",encontrado.getCorreo());
    }
}
