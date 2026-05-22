package org.example.testeunitario;

public class FaixaEtaria {
    private final int maiorIdade = 18;


    public boolean verificarIdade(int idade, String classificacao){
        if (classificacao.equalsIgnoreCase("18+")){
            return idade >= maiorIdade;
        }else {
            return true;
        }
    }
}
