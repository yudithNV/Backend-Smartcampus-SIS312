package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoEditarConCorreoDeOtroUsuarioTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noEditarConCorreoDeOtroUsuario() throws Exception{

        //REQ: Si el nuevo correo ya lo usa otro usuario, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        UsuarioService service = new UsuarioService();
        service.crearUsuario("Ana Perez", "ana@ucb.edu.bo", "ESTUDIANTE");
        Usuario luis = service.crearUsuario("Luis Rojas", "luis@ucb.edu.bo", "ESTUDIANTE");

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Usuario editado = service.editarUsuario(luis.getId(), "Luis Rojas", "ana@ucb.edu.bo");

        //3. Verificacion o Assert
        assertEquals("ana@ucb.edu.bo",editado.getCorreo());
    }
}
