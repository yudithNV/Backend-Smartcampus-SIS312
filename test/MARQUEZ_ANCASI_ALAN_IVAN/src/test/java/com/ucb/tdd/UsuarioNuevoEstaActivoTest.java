package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class UsuarioNuevoEstaActivoTest {

    @Test
    public void usuarioNuevoEstaActivo() throws Exception{

        //REQ: Todo usuario nuevo debe quedar con estado ACTIVO

        //1. Preparacion de la prueba
        UsuarioService service = new UsuarioService();

        //2. Logica de la prueba
        Usuario usuario = service.crearUsuario("Ana Perez", "ana@ucb.edu.bo", "ESTUDIANTE");

        //3. Verificacion o Assert
        assertEquals("ACTIVO",usuario.getEstado());
    }
}
