package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CrearNoticiaCorrectamenteTest {

    @Test
    public void crearNoticiaCorrectamente() throws Exception{

        //REQ: Al crear una noticia, se debe guardar con el titulo ingresado

        //1. Preparacion de la prueba
        NoticiaService service = new NoticiaService();

        //2. Logica de la prueba
        Noticia noticia = service.crearNoticia("Inicio de clases", "Las clases inician el lunes", 1);

        //3. Verificacion o Assert
        assertEquals("Inicio de clases",noticia.getTitulo());
    }
}
