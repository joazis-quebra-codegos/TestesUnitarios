package org.example.testeunitario;

import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
@SpringBootTest
@DisplayName(("Testes de matemática operação simples"))
public class MatematicaSimplesTest {
    MatematicaSimples math;

    @BeforeAll
    static void setup(){
        System.out.println("Escrevendo antes do método");
    }
    @AfterAll
    static void down(){
        System.out.println("Escrevendo depois do método");
    }
    @BeforeEach
    void beforeEachMethod(){
        math = new MatematicaSimples();
        System.out.println("Escrevendo o método antes da linha");
    }
    @AfterEach
    void afterEachMethod(){
        math = new MatematicaSimples();
        System.out.println("Escrevendo depois da linhas");
    }



    @Test
    @DisplayName("Test 6.2 + 2 = 8.2")
    public void testSoma(){
        System.out.println("Teste 6.2 + 2 = 8.2");

        // AAA arrange, act, Assert
        double firstNumber = 6.2;
        double secondNumber = 2.0;
        double expected = 8.2;

        //When/act
        double atual = math.sum(firstNumber, secondNumber);
        //Then
        assertEquals(expected, atual,
                () -> firstNumber + "+" + secondNumber +
                "Valor incorreto!" + expected + "!");


    }

    @Test
    @DisplayName("Test 6.2 - 2 = 4.2")
    public void testSubtracao(){
        System.out.println("Teste 6.2 + 2 = 8.2");

        // AAA arrange, act, Assert
        double firstNumber = 6.2;
        double secondNumber = 2.0;
        double expected = 4.2;

        //When/act
        double atual = math.sub(firstNumber, secondNumber);
        //Then
        assertEquals(expected, atual,
                () -> firstNumber + "+" + secondNumber +
                        "Valor incorreto!" + expected + "!");


    }
}
