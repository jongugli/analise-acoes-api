package com.financeiro.analise_acoes_api;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class StatusControllerTest {
    @Test
    void deveInformarQueApiEstaNoAr(){
        // 1. crie um StatusController com new
        // 2. chame status() e guarde o resultado em uma String
        // 3. compare: assertEquals(esperado, resultado)

        StatusController statusController = new StatusController();
        String resultado = statusController.status();

        assertEquals("Hello World !", resultado);
    }
}
