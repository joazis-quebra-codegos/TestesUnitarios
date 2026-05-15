package org.example.testeunitario;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ExercicioTesteHU {

    /**
     * Como cliente da loja
     * quero receber desconto em compras acima de 500
     * para economizar em pedidos maiores
     *
     * Se o valor da compra for maior que 500, aplicar 10% de desconto
     * senao, nao
     */

    @Test
    @DisplayName("Teste de desconto cliente (mais de 500)")
    void testDescontoAcima(){
        double valorPago = 500.001;
        int valorMinDesconto = 500;

        assertTrue(valorPago > valorMinDesconto);
    }

    @Test
    @DisplayName("Teste de desconto cliente (igual a 500)")
    void testDescontoIgual(){
        double valorPago = 500.0;
        int valorMinDesconto = 500;

        assertTrue(valorPago > valorMinDesconto);
    }

    @Test
    @DisplayName("Teste de desconto cliente (menos de 500)")
    void testDescontoAbaixo(){
        double valorPago = 499.999;
        int valorMinDesconto = 500;

        assertTrue(valorPago > valorMinDesconto);
    }
}
