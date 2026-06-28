package TesteSoftware.JUnit;

public class Calculadora {

        // Método que funciona perfeitamente
        public int somar(int a, int b) {
            return a + b;
        }

        // Método com um BUG proposital para testarmos a falha
        public int subtrair(int a, int b) {
            // Erro: deveria ser (a - b), mas colocamos + por acidente
            return a + b;
        }
    }

