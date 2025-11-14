package br.pucpr.devops.repository;

import br.pucpr.devops.model.Filme;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest(properties = "spring.jpa.hibernate.ddl-auto=create-drop")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class FilmeRepositoryDbTest {

    @Autowired
    private FilmeRepository repository;

    private Filme salvar(String titulo, Integer ano, String genero) {
        Filme f = new Filme();
        f.setTitulo(titulo);
        f.setAno(ano);
        f.setGenero(genero);
        return repository.saveAndFlush(f);
    }

    @Test
    void deveSalvarFilme() {
        Filme salvo = salvar("Matrix", 1999, "Ficção Científica");
        assertNotNull(salvo.getId());
        assertEquals("Matrix", salvo.getTitulo());
        assertEquals(1999, salvo.getAno());
        assertEquals("Ficção Científica", salvo.getGenero());
    }

    @Test
    void deveBuscarFilmePorId() {
        Filme salvo = salvar("Interestelar", 2014, "Ficção Científica");
        Optional<Filme> encontrado = repository.findById(salvo.getId());
        assertTrue(encontrado.isPresent());
        assertEquals("Interestelar", encontrado.get().getTitulo());
        assertEquals(2014, encontrado.get().getAno());
    }

    @Test
    void deveListarFilmes() {
        salvar("Pulp Fiction", 1994, "Crime");
        salvar("Parasita", 2019, "Drama");
        List<Filme> filmes = repository.findAll();
        assertTrue(filmes.size() >= 2);
    }

    @Test
    void deveAtualizarFilme() {
        Filme salvo = salvar("Teste", 2000, "Teste");
        salvo.setTitulo("O Poderoso Chefão");
        salvo.setAno(1972);
        salvo.setGenero("Crime");
        Filme atualizado = repository.saveAndFlush(salvo);

        Optional<Filme> reloaded = repository.findById(atualizado.getId());
        assertTrue(reloaded.isPresent());
        assertEquals("O Poderoso Chefão", reloaded.get().getTitulo());
        assertEquals(1972, reloaded.get().getAno());
        assertEquals("Crime", reloaded.get().getGenero());
    }

    @Test
    void deveDeletarFilme() {
        Filme salvo = salvar("Filme Temporário", 2020, "Ação");
        Long id = salvo.getId();

        repository.deleteById(id);
        repository.flush();

        assertFalse(repository.findById(id).isPresent());
    }

    @Test
    void deveRetornarVazioQuandoNaoExiste() {
        assertFalse(repository.findById(999999L).isPresent());
    }
}