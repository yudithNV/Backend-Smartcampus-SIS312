package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class NoCrearUsuarioConCorreoRepetidoTest {

    @Rule
    public ExpectedException exception = ExpectedException.none();

    @Test
    public void noCrearUsuarioConCorreoRepetido() throws Exception{

        //REQ: Si el correo ya existe, se debe lanzar una excepcion

        //1. Preparacion de la prueba
        UsuarioService service = new UsuarioService();
        service.crearUsuario("Ana Perez", "ana@ucb.edu.bo", "ESTUDIANTE");

        exception.expect(Exception.class);
        //2. Logica de la prueba
        Usuario usuario = service.crearUsuario("Ana Lopez", "ana@ucb.edu.bo", "ESTUDIANTE");

        //3. Verificacion o Assert
        assertEquals("Ana Lopez",usuario.getNombre());
    }
}
