package org.example.testeunitario;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FilmeTest {

    /**
     * Como cinema
     * Eu quero bloquear a entrada para menores de idade
     * Para seguir a classificação indicativa
     *
     * Faixa etária for igual a 18
     * permitir apenas 18+
     *
     * Faixa etária a L
     * permitir todas as idades
     *
     */


    @Test
    @DisplayName("Deve permitir a entrada no filme caso a idade esteja de acordo com a faixa etária")
    public void verificarIdade(){
        int idade = 19;
        String classificacao = "18+";

        FaixaEtaria faixaEtaria = new FaixaEtaria();

        boolean entrada = faixaEtaria.verificarIdade(idade, classificacao);

        assertEquals(entrada, true,
                () -> "Idade deve ser maior que" + classificacao);

        System.out.println("Sua idade está na faixa etária adequada para o filme");

    }
}
