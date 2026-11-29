package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class NoticiaNuevaEsBorradorTest {

    @Test
    public void noticiaNuevaEsBorrador() throws Exception{

        //REQ: Toda noticia nueva debe quedar con estado BORRADOR

        //1. Preparacion de la prueba
        NoticiaService service = new NoticiaService();

        //2. Logica de la prueba
        Noticia noticia = service.crearNoticia("Inicio de clases", "Las clases inician el lunes", 1);

        //3. Verificacion o Assert
        assertEquals("BORRADOR",noticia.getEstado());
    }
}
