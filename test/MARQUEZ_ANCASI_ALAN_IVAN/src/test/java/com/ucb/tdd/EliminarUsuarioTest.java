package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class EliminarUsuarioTest {

    @Test
    public void eliminarUsuario() throws Exception{

        //REQ: Al eliminar un usuario, ya no debe existir en el sistema

        //1. Preparacion de la prueba
        UsuarioService service = new UsuarioService();
        Usuario admin = service.crearUsuario("Admin", "admin@ucb.edu.bo", "ADMINISTRADOR");
        Usuario ana = service.crearUsuario("Ana Perez", "ana@ucb.edu.bo", "ESTUDIANTE");

        //2. Logica de la prueba
        service.eliminarUsuario(ana.getId(), admin.getId());

        //3. Verificacion o Assert
        assertEquals(1,service.cantidadUsuarios());
    }
}
