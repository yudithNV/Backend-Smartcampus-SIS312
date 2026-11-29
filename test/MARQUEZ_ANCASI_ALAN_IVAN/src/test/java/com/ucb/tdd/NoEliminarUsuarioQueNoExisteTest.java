package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoEliminarUsuarioQueNoExisteTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noEliminarUsuarioQueNoExiste() throws Exception{

        //REQ: Si se elimina un usuario que no existe, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        UsuarioService service = new UsuarioService();
        Usuario admin = service.crearUsuario("Admin", "admin@ucb.edu.bo", "ADMINISTRADOR");

        exception.expect(Exception.class);
        //2. Logica de la prueba
        service.eliminarUsuario(99, admin.getId());

        //3. Verificacion o Assert
        assertEquals(1,service.cantidadUsuarios());
    }
}
