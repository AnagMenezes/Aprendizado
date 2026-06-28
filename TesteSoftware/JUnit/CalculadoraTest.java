package TesteSoftware.JUnit;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {
    @org.junit.jupiter.api.Test
    public void deveriaSomarDoisNumerosComSucesso() {
        Calculadora calc = new Calculadora();

        int resultado = calc.somar(10, 5);

        assertEquals(15, resultado);
    }

    @org.junit.jupiter.api.Test
    public void deveriaSubtrairDoisNumerosComSucesso() {
        Calculadora calc = new Calculadora();

        int resultado = calc.subtrair(10, 4);

        assertEquals(6, resultado);
    }
}

