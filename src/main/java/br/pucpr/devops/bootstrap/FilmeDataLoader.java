package br.pucpr.devops.bootstrap;

import br.pucpr.devops.model.Filme;
import br.pucpr.devops.repository.FilmeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Profile("!test")
public class FilmeDataLoader implements CommandLineRunner {

    private final FilmeRepository repo;

    public FilmeDataLoader(FilmeRepository repo) {
        this.repo = repo;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (repo.count() == 0) {
            Filme f1 = new Filme();
            f1.setTitulo("O Poderoso Chefão");
            f1.setAno(1972);
            f1.setGenero("Crime");

            Filme f2 = new Filme();
            f2.setTitulo("Pulp Fiction");
            f2.setAno(1994);
            f2.setGenero("Crime");

            Filme f3 = new Filme();
            f3.setTitulo("Matrix");
            f3.setAno(1999);
            f3.setGenero("Ficção Científica");

            Filme f4 = new Filme();
            f4.setTitulo("Interestelar");
            f4.setAno(2014);
            f4.setGenero("Ficção Científica");

            Filme f5 = new Filme();
            f5.setTitulo("Parasita");
            f5.setAno(2019);
            f5.setGenero("Drama");

            repo.saveAll(List.of(f1, f2, f3, f4, f5));
        }
    }
}