package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CrearDosUsuariosAumentaLaCantidadTest {

    @Test
    public void crearDosUsuariosAumentaLaCantidad() throws Exception{

        //REQ: Al crear 2 usuarios, la cantidad de usuarios debe ser 2

        //1. Preparacion de la prueba
        UsuarioService service = new UsuarioService();

        //2. Logica de la prueba
        service.crearUsuario("Ana Perez", "ana@ucb.edu.bo", "ESTUDIANTE");
        service.crearUsuario("Luis Rojas", "luis@ucb.edu.bo", "ESTUDIANTE");

        //3. Verificacion o Assert
        assertEquals(2,service.cantidadUsuarios());
    }
}
