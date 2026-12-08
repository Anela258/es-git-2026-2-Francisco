package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import model.Aluno;
import model.Biblioteca;
import model.Comunidade;
import model.Livro;

class BibliotecaTest {
    private static final int ID_INEXISTENTE = -1;
    private static final double TOLERANCIA = 0.001;

    private Biblioteca biblioteca;
    private Livro livro;
    private Aluno aluno;

    @BeforeEach
    void criarBiblioteca() {
        biblioteca = new Biblioteca();
        livro = biblioteca.cadastrarLivro("Titulo de teste", "Autora de teste");
        aluno = new Aluno("Aluno de teste");
        biblioteca.adicionarUsuario(aluno);
    }

    @Test
    void emprestarLivroDisponivel() {
        String resultado = biblioteca.emprestar(aluno.getId(), livro.getId());

        assertEquals("Emprestimo realizado.", resultado);
    }

    @Test
    void emprestarComUsuarioInexistente() {
        String resultado = biblioteca.emprestar(ID_INEXISTENTE, livro.getId());

        assertEquals("Usuario nao encontrado.", resultado);
    }

    @Test
    void emprestarComLivroInexistente() {
        String resultado = biblioteca.emprestar(aluno.getId(), ID_INEXISTENTE);

        assertEquals("Livro nao encontrado.", resultado);
    }

    @Test
    void emprestarLivroJaEmprestado() {
        biblioteca.emprestar(aluno.getId(), livro.getId());

        String resultado = biblioteca.emprestar(aluno.getId(), livro.getId());

        assertEquals("Livro indisponivel.", resultado);
    }

    @Test
    void emprestarAtingindoLimiteDaComunidade() {
        Comunidade comunidade = new Comunidade("Comunidade de teste");
        biblioteca.adicionarUsuario(comunidade);
        Livro segundoLivro = biblioteca.cadastrarLivro("Segundo titulo", "Segundo autor");

        biblioteca.emprestar(comunidade.getId(), livro.getId());
        String resultado = biblioteca.emprestar(comunidade.getId(), segundoLivro.getId());

        assertEquals("Limite de emprestimos atingido para o tipo comunidade.", resultado);
    }

    @Test
    void devolverLivroEmprestadoComAtraso() {
        biblioteca.emprestar(aluno.getId(), livro.getId());

        String resultado = biblioteca.devolver(aluno.getId(), livro.getId(), 2);

        assertEquals("Devolucao realizada. Multa: R$ 2.0", resultado);
        assertTrue(livro.isDisponivel());
        assertEquals(2.0, biblioteca.getTotalMultasArrecadadas(), TOLERANCIA);
    }

    @Test
    void devolverComUsuarioInexistente() {
        String resultado = biblioteca.devolver(ID_INEXISTENTE, livro.getId(), 0);

        assertEquals("Usuario nao encontrado.", resultado);
    }

    @Test
    void devolverLivroQueNaoFoiEmprestado() {
        String resultado = biblioteca.devolver(aluno.getId(), livro.getId(), 0);

        assertEquals("Emprestimo nao encontrado.", resultado);
    }
}