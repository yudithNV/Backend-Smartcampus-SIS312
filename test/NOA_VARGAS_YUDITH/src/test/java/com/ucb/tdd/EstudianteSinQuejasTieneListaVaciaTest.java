package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class EstudianteSinQuejasTieneListaVaciaTest {

    @Test
    public void estudianteSinQuejasTieneListaVacia() throws Exception{

        //REQ: Si un estudiante no tiene quejas, su lista debe estar vacia

        //1. Preparacion de la prueba
        QuejaService service = new QuejaService();
        service.crearQueja(1, "Proyector", "El aula 5 no tiene proyector");

        //2. Logica de la prueba
        int cantidad = service.listarPorEstudiante(2).size();

        //3. Verificacion o Assert
        assertEquals(0,cantidad);
    }
}
