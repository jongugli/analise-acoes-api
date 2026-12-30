package com.financeiro.analise_acoes_api;

public class CriteriosGraham {
    static boolean atendePl(double pl){
        return pl > 0 && pl < 15;
    }
}
