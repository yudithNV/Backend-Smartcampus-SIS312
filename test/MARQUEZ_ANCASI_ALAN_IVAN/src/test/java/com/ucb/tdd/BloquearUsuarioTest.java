package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class BloquearUsuarioTest {

    @Test
    public void bloquearUsuario() throws Exception{

        //REQ: El administrador puede cambiar el estado de un usuario a BLOQUEADO

        //1. Preparacion de la prueba
        UsuarioService service = new UsuarioService();
        Usuario admin = service.crearUsuario("Admin", "admin@ucb.edu.bo", "ADMINISTRADOR");
        Usuario ana = service.crearUsuario("Ana Perez", "ana@ucb.edu.bo", "ESTUDIANTE");

        //2. Logica de la prueba
        Usuario bloqueado = service.cambiarEstado(ana.getId(), "BLOQUEADO", admin.getId());

        //3. Verificacion o Assert
        assertEquals("BLOQUEADO",bloqueado.getEstado());
    }
}
