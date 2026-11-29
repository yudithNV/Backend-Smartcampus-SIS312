package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class EliminarNoticiaTest {

    @Test
    public void eliminarNoticia() throws Exception{

        //REQ: El autor puede eliminar su noticia

        //1. Preparacion de la prueba
        NoticiaService service = new NoticiaService();
        Noticia noticia = service.crearNoticia("Inicio de clases", "Las clases inician el lunes", 1);

        //2. Logica de la prueba
        service.eliminarNoticia(noticia.getId(), 1);

        //3. Verificacion o Assert
        assertEquals(0,service.cantidadNoticias());
    }
}
