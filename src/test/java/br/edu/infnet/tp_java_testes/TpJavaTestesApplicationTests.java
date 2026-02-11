package br.edu.infnet.tp_java_testes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
class ScientificCalculatorTest {

    private ScientificCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new ScientificCalculator();
    }
    
    @AfterEach
    void tearDown() {
        calculator = null;
    }

   
    @Test
    void deveRetornarSomaDeDoisNumeros() {
        var result = calculator.add(2.0, 3.0);
        assertEquals(5.0, result, "2 + 3 deve ser igual a 5");
    }

    // 3. Aplicando as 4 fases de um teste
    @Test
    void deveRetornarDiferencaDeDoisNumeros() {
        // 1. SETUP 
        double valorA = 10.0;
        double valorB = 4.0;
        double esperado = 6.0;

        // 2. EXECUTION 
        double resultado = calculator.subtract(valorA, valorB);

        // 3. ASSERTION 
        assertEquals(esperado, resultado, "10 - 4 deve ser igual a 6");

        // 4. TEARDOWN 
        valorA = 0;
        valorB = 0;
    }

    // 5. Testando um cenário de sucesso (Happy Path)
    @Test
    void deveRetornarRaizQuadradaDeNumeroPositivo() {
        var result = calculator.squareRoot(25);
        assertEquals(5, result, 0.0001, "Raiz quadrada de 25 deve ser 5");
    }

    // 8. Combinando múltiplas entradas (log e seno)
    @Test
    void deveRetornarLogSinCorretos() {
        assertEquals(0.0, calculator.log(1.0), 0.0001, "Log natural de 1 deve ser 0");

        assertEquals(1.0, calculator.sin(90), 0.0001, "Seno de 90 graus deve ser 1");
    }

    // 6. Testando um cenário patológico (Corner Case)
    @Test
    void deveLancarExcecaoParaRaizQuadradaDeNumeroNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.squareRoot(-25);
        });
    }

    // 7. Cenário de exceção (divisão por zero)
    @Test
    void deveLancarExcecaoDeDivisaoPorZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(10, 0);
        });
    }
    
}