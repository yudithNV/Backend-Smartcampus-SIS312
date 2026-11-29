package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class ListarSoloNoticiasPublicadasTest {

    @Test
    public void listarSoloNoticiasPublicadas() throws Exception{

        //REQ: La lista de publicadas no debe incluir los borradores

        //1. Preparacion de la prueba
        NoticiaService service = new NoticiaService();
        Noticia noticia1 = service.crearNoticia("Inicio de clases", "Las clases inician el lunes", 1);
        service.crearNoticia("Feriado", "El viernes no hay clases", 1);

        //2. Logica de la prueba
        service.publicarNoticia(noticia1.getId(), 1);

        //3. Verificacion o Assert
        assertEquals(1,service.listarPublicadas().size());
    }
}
