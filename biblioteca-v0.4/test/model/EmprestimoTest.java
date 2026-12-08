package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import model.Aluno;
import model.Comunidade;
import model.Emprestimo;
import model.Livro;
import model.Professor;
import model.Servidor;

class EmprestimoTest {
    private static final double TOLERANCIA = 0.001;

    @Test
    void alunoPagaUmRealPorDia() {
        Emprestimo emprestimo = new Emprestimo(new Aluno("Aluno"), new Livro("Titulo", "Autora"));

        assertEquals(5.0, emprestimo.calcularMulta(5), TOLERANCIA);
    }



    @Test
    void alunoComZeroDiasDeAtrasoTemMultaZero() {
        Emprestimo emprestimo = new Emprestimo(new Aluno("Aluno"), new Livro("Titulo", "Autora"));

        assertEquals(0.0, emprestimo.calcularMulta(0), TOLERANCIA);
    }

    @Test
    void alunoComUmDiaDeAtrasoPagaUmReal() {
        Emprestimo emprestimo = new Emprestimo(new Aluno("Aluno"), new Livro("Titulo", "Autora"));

        assertEquals(1.0, emprestimo.calcularMulta(1), TOLERANCIA);
    }

    @Test
    void alunoComMenosUmDiaDeAtrasoGeraMultaNegativa() {
        Emprestimo emprestimo = new Emprestimo(new Aluno("Aluno"), new Livro("Titulo", "Autora"));

        // Registra o comportamento atual herdado da v0: atraso negativo produz multa negativa.
        // Deve ser alterado se a regra de negocio passar a rejeitar ou zerar atrasos negativos.
        assertEquals(-1.0, emprestimo.calcularMulta(-1), TOLERANCIA);
    }

    @Test
    void professorComCincoDiasDeAtraso() {
        Emprestimo emprestimo = new Emprestimo(new Professor("Professor"), new Livro("Titulo", "Autora"));

        assertEquals(2.5, emprestimo.calcularMulta(5), TOLERANCIA);
    }

    @Test
    void comunidadeComCincoDiasDeAtraso() {
        Emprestimo emprestimo = new Emprestimo(new Comunidade("Comunidade"), new Livro("Titulo", "Autora"));

        assertEquals(10.0, emprestimo.calcularMulta(5), TOLERANCIA);
    }

    @Test
    void servidorComQuatroDiasDeAtraso() {
        Emprestimo emprestimo = new Emprestimo(new Servidor("Servidor"), new Livro("Titulo", "Autora"));

        assertEquals(3.0, emprestimo.calcularMulta(4), TOLERANCIA);
    }

    @Test
    void encerrarDevolveLivroERetornaMulta() {
        Livro livro = new Livro("Titulo", "Autora");
        Emprestimo emprestimo = new Emprestimo(new Aluno("Aluno"), livro);

        double multa = emprestimo.encerrar(2);

        assertTrue(livro.isDisponivel());
        assertEquals(2.0, multa, TOLERANCIA);
    }
}


