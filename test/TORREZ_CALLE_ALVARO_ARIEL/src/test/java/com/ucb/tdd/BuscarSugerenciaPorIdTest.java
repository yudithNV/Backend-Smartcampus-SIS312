package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class BuscarSugerenciaPorIdTest {

    @Test
    public void buscarSugerenciaPorId() throws Exception{

        //REQ: Al buscar una sugerencia por su id, se debe retornar esa sugerencia

        //1. Preparacion de la prueba
        SugerenciaService service = new SugerenciaService();
        Sugerencia creada = service.crearSugerencia(1, "CLASES", "Grabar las clases virtuales");

        //2. Logica de la prueba
        Sugerencia encontrada = service.buscarPorId(creada.getId());

        //3. Verificacion o Assert
        assertEquals("Grabar las clases virtuales",encontrada.getTexto());
    }
}
