package com.financeiro.analise_acoes_api;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;


public class CriteriosGrahamTest {
    @Test
    void plAbaixoDe15Atende(){
        assertTrue(CriteriosGraham.atendePl(10));
    }

    @Test
    void plIgualA15NaoAtende(){
        assertFalse(CriteriosGraham.atendePl(15));
    }

    @Test
    void plNegativoNaoAtende(){
        assertFalse(CriteriosGraham.atendePl(-5));
    }
    
}
