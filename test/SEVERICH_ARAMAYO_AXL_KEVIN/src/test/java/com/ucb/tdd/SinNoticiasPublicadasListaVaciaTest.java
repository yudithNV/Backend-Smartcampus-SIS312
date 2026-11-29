package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class SinNoticiasPublicadasListaVaciaTest {

    @Test
    public void sinNoticiasPublicadasListaVacia() throws Exception{

        //REQ: Si ninguna noticia fue publicada, la lista de publicadas debe estar vacia

        //1. Preparacion de la prueba
        NoticiaService service = new NoticiaService();
        service.crearNoticia("Inicio de clases", "Las clases inician el lunes", 1);

        //2. Logica de la prueba
        int cantidad = service.listarPublicadas().size();

        //3. Verificacion o Assert
        assertEquals(0,cantidad);
    }
}
