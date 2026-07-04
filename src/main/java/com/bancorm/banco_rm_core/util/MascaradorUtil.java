package com.bancorm.banco_rm_core.util;

public class MascaradorUtil {

    public static String marcararConta (String conta){

        if (conta == null || conta.isBlank()){
            return conta;
        }

        int tamanho = conta.length();

        if (tamanho <= 3){
            return conta;
        }

        String parteMascarada = "*".repeat(tamanho-3);
        String ultimosDigitos = conta.substring(tamanho-3);

        return parteMascarada + ultimosDigitos;
    }
}
