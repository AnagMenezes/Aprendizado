package TesteSoftware.JUnit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
public class PessoaTest {
    /// Teste 1 - 1.1 e 1.2
    @Test
    public void DeveAceitarNomeComSobrenome() throws Exception {
        Pessoa p = new Pessoa("Ana Menezes", 19);
        assertEquals("Ana Menezes", p.getNome());
    }
    @Test
    public void NaodeveAceitarNomeSemSobrenome() {
        Exception mensagem = assertThrows(Exception.class, () -> {
            new Pessoa("Gabriella", 19);
        });
        System.out.println(mensagem.getMessage());
        assertEquals("Deve ser informado o sobrenome", mensagem.getMessage());
    }

    /// Teste 2 - 2.1 e 2.2
    @Test
    public void NomeEsobrenomeJuntosDevemObterTamanhoValido() throws Exception {
        Pessoa p = new Pessoa("Ana Bi", 19);
        assertEquals("Ana Bi", p.getNome());
    }
    @Test
        public void NomeEsobrenomeJuntosDevemObterTamanhoInvalido() {
            Exception mensagem = assertThrows(Exception.class, () -> {
                new Pessoa("Ana G", 19);
            });
            System.out.println(mensagem.getMessage());
            assertEquals("Nome e sobrenome devem possuir mais do que 5 caracteres", mensagem.getMessage());
        }

    /// Teste 3 - 3.1 e 3.2
    @Test
    public void NomeComCaracteresValidos() throws Exception {
        Pessoa p = new Pessoa("Ana Gabriella Menezes", 19);
        assertEquals("Ana Gabriella Menezes", p.getNome());
    }
    /// BUG 1
    @Test
    public void DevePermitirCaracterEspecialNoSobrenomeDevidoAo1Bug() throws Exception {
        Pessoa p = new Pessoa("Ana G@briella", 19);
        assertEquals("Ana G@briella", p.getNome());
    }
    @Test
    public void FuncionamentoCorretoQuandoCaracterEspecialEstiverNoPrimeiroNome() {
        Exception erro = assertThrows(Exception.class, () -> {
            new Pessoa("An@ Gabriella", 19);
        });
        System.out.println(erro.getMessage());
        assertEquals("Caracter inválido encontrado!", erro.getMessage());
    }

    /// Teste 4 - 4.1 e 4.2
    @Test
    public void NaoDeveAceitarIdadeNegativa() {
        Exception mensagem = assertThrows(Exception.class, () -> {
            new Pessoa("Ana Silva", -1);
        });
        System.out.println(mensagem.getMessage());
        assertEquals("Idade não pode ser negativa", mensagem.getMessage());
    }
    @Test
    public void NaoDeveAceitarIdadeSuperiorCem() {
        Exception mensagem = assertThrows(Exception.class, () -> {
            new Pessoa("Ana Menezes", 101);
        });
        System.out.println(mensagem.getMessage());
        assertEquals("Idade não pode ser maior que 100", mensagem.getMessage());
    }
    @Test
    public void DeveAceitarIdadeIgualCem() throws Exception{
            Pessoa p = new Pessoa("Ana Lis", 100);
            assertEquals(100, p.getIdade());
    }
    @Test
    public void DeveAceitarIdadeIgualZero() throws Exception{
        Pessoa p = new Pessoa("Ana Gabi", 0);
        assertEquals(0, p.getIdade());
    }
    /// BUG 2?
    /// erro devido ao tipo de classe, (public)
    @Test
    public void Bug2IdadeNegativaAceitaPorFaltaSeguranca() throws Exception {
        Pessoa p = new Pessoa("Ana Gabriella Menezes da Silva", 19);
        p.idade = -19;
        System.out.println("Idade modificada diretamente: " + p.getIdade());
        assertEquals(-19, p.getIdade());
    }
}







