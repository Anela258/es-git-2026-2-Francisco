package model;

import static org.junit.jupiter.api.Assertions.assertFalse;

import static org.junit.jupiter.api.Assertions.assertNotEquals;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LivroTest {

    @Test
    void livroNovoEstaDisponivel() {
        Livro livro = new Livro("Titulo de teste", "Autora de teste");

        assertTrue(livro.isDisponivel());
    }

    @Test
    void livroFicaIndisponivelAoEmprestar() {
        Livro livro = new Livro("Titulo de teste", "Autora de teste");

        livro.emprestar();

        assertFalse(livro.isDisponivel());
    }

    @Test
    void livroVoltaADisponivelAoDevolver() {
        Livro livro = new Livro("Titulo de teste", "Autora de teste");

        livro.emprestar();
        livro.devolver();

        assertTrue(livro.isDisponivel());
    }

    @Test
    void livrosEmSequenciaTemIdsDiferentes() {
        Livro livro1 = new Livro("Titulo 1", "Autora 1");
        Livro livro2 = new Livro("Titulo 2", "Autora 2");

        assertNotEquals(livro1.getId(), livro2.getId());
    }
}