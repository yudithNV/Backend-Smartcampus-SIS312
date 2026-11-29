package com.ucb.tdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class ListarMisSugerenciasTest {

    @Test
    public void listarMisSugerencias() throws Exception{

        //REQ: Un estudiante solo debe ver sus propias sugerencias

        //1. Preparacion de la prueba
        SugerenciaService service = new SugerenciaService();
        service.crearSugerencia(1, "CLASES", "Grabar las clases virtuales");
        service.crearSugerencia(1, "OTRO", "Mas actividades culturales");
        service.crearSugerencia(2, "TRAMITES", "Habilitar pagos en linea");

        //2. Logica de la prueba
        int cantidad = service.misSugerencias(1).size();

        //3. Verificacion o Assert
        assertEquals(2,cantidad);
    }
}
