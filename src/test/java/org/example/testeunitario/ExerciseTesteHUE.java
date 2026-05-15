package org.example.testeunitario;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExerciseTesteHUE {

    /**
     * Como cliente da loja
     * quero receber desconto em compras acima de 500
     * para economizar em pedidos maiores
     *
     * Se o valor da compra for maior que 500, aplicar 10% de desconto
     * senão, não
     */

    @Test
    @DisplayName("Deve aplicar desconto quando valor for maior que 500")
    void deveAplicarDescontoAcimaDe500() {
        double valorCompra = 600.0;

        double valorFinal = calcularValorFinal(valorCompra);

        assertEquals(540.0, valorFinal);
    }

    @Test
    @DisplayName("Não deve aplicar desconto quando valor for igual a 500")
    void naoDeveAplicarDescontoIgual500() {
        double valorCompra = 500.0;

        double valorFinal = calcularValorFinal(valorCompra);

        assertEquals(500.0, valorFinal);
    }

    @Test
    @DisplayName("Não deve aplicar desconto quando valor for menor que 500")
    void naoDeveAplicarDescontoAbaixo500() {
        double valorCompra = 499.99;

        double valorFinal = calcularValorFinal(valorCompra);

        assertEquals(499.99, valorFinal);
    }

    private double calcularValorFinal(double valor){
        if(valor > 500){
            return valor * 0.9;
        }

        return valor;
    }
}