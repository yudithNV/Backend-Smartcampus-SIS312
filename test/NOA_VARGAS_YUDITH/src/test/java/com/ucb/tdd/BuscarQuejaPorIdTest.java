package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class BuscarQuejaPorIdTest {

    @Test
    public void buscarQuejaPorId() throws Exception{

        //REQ: Al buscar una queja por su id, se debe retornar esa queja

        //1. Preparacion de la prueba
        QuejaService service = new QuejaService();
        Queja creada = service.crearQueja(1, "Proyector", "El aula 5 no tiene proyector");

        //2. Logica de la prueba
        Queja encontrada = service.buscarPorId(creada.getId());

        //3. Verificacion o Assert
        assertEquals("Proyector",encontrada.getTitulo());
    }
}
