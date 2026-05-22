package org.example.testeunitario;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExerciseTest {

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
    void deveAplicarAcimaDe500() {
        DescontoService deveService = new DescontoService();
        double resultado = 0;
        double vlCompra = 501;
        resultado = deveService.aplicarDesconto(vlCompra);
        boolean condicional = resultado > 450.09;
        assertEquals(true, condicional,
                () -> "O valor do pedido deve ser maior que R$500,00 \n" +
                "Valor da compra foi:" + vlCompra);
        System.out.printf("Desconto aprovado, valor dacompra foi: %.2f\n" +
                "Valor de compra com desconto %.2f", vlCompra, resultado);
    }
}