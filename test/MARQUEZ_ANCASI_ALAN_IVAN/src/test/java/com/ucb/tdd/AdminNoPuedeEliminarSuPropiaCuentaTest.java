package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class AdminNoPuedeEliminarSuPropiaCuentaTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void adminNoPuedeEliminarSuPropiaCuenta() throws Exception{

        //REQ: Si el administrador intenta eliminar su propia cuenta, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        UsuarioService service = new UsuarioService();
        Usuario admin = service.crearUsuario("Admin", "admin@ucb.edu.bo", "ADMINISTRADOR");

        exception.expect(Exception.class);
        //2. Logica de la prueba
        service.eliminarUsuario(admin.getId(), admin.getId());

        //3. Verificacion o Assert
        assertEquals(0,service.cantidadUsuarios());
    }
}
