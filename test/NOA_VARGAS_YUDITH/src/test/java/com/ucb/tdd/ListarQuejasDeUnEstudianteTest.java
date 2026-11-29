package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class ListarQuejasDeUnEstudianteTest {

    @Test
    public void listarQuejasDeUnEstudiante() throws Exception{

        //REQ: Un estudiante solo debe ver sus propias quejas

        //1. Preparacion de la prueba
        QuejaService service = new QuejaService();
        service.crearQueja(1, "Proyector", "El aula 5 no tiene proyector");
        service.crearQueja(1, "Wifi", "No hay internet en la biblioteca");
        service.crearQueja(2, "Baños", "Los baños del bloque A estan cerrados");

        //2. Logica de la prueba
        int cantidad = service.listarPorEstudiante(1).size();

        //3. Verificacion o Assert
        assertEquals(2,cantidad);
    }
}
