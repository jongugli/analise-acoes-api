package com.financeiro.analise_acoes_api;

public class CriteriosGraham {
    static boolean atendePl(double pl){
        if( pl > 0 && pl < 15){
            return true;
        } else {
            return false;
        }
    }
}
