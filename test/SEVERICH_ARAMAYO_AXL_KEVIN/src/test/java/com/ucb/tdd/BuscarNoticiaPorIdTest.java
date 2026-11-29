package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class BuscarNoticiaPorIdTest {

    @Test
    public void buscarNoticiaPorId() throws Exception{

        //REQ: Al buscar una noticia por su id, se debe retornar esa noticia

        //1. Preparacion de la prueba
        NoticiaService service = new NoticiaService();
        Noticia creada = service.crearNoticia("Inicio de clases", "Las clases inician el lunes", 1);

        //2. Logica de la prueba
        Noticia encontrada = service.buscarPorId(creada.getId());

        //3. Verificacion o Assert
        assertEquals("Inicio de clases",encontrada.getTitulo());
    }
}
