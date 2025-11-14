package br.pucpr.devops.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.number.OrderingComparison.greaterThanOrEqualTo;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class FilmeControllerApiIT {

    private static final String BASE = "/filmes";

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper om;

    private Long criarFilmeViaApi(String titulo, Integer ano, String genero) throws Exception {
        var body = om.writeValueAsString(new FilmeDTO(titulo, ano, genero));
        var json = mockMvc.perform(post(BASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andReturn().getResponse().getContentAsString();
        return om.readTree(json).get("id").asLong();
    }

    private record FilmeDTO(String titulo, Integer ano, String genero) {}

    @Test
    void deveRetornarStatus200() throws Exception {
        mockMvc.perform(get(BASE))
                .andExpect(status().isOk());
    }

    @Test
    void deveCriarFilme() throws Exception {
        var body = om.writeValueAsString(new FilmeDTO("Matrix", 1999, "Ficção Científica"));

        mockMvc.perform(post(BASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.titulo").value("Matrix"))
                .andExpect(jsonPath("$.ano").value(1999))
                .andExpect(jsonPath("$.genero").value("Ficção Científica"));
    }

    @Test
    void deveListarFilmesComConteudo() throws Exception {
        criarFilmeViaApi("Interestelar", 2014, "Ficção Científica");
        criarFilmeViaApi("Parasita", 2019, "Drama");

        mockMvc.perform(get(BASE))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", greaterThanOrEqualTo(2)));
    }

    @Test
    void deveBuscarFilmePorId() throws Exception {
        Long id = criarFilmeViaApi("Pulp Fiction", 1994, "Crime");

        mockMvc.perform(get(BASE + "/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.titulo").value("Pulp Fiction"))
                .andExpect(jsonPath("$.ano").value(1994))
                .andExpect(jsonPath("$.genero").value("Crime"));
    }

    @Test
    void deveAtualizarFilme() throws Exception {
        Long id = criarFilmeViaApi("Teste", 2000, "Teste");
        var body = om.writeValueAsString(new FilmeDTO("O Poderoso Chefão", 1972, "Crime"));

        mockMvc.perform(put(BASE + "/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.titulo").value("O Poderoso Chefão"))
                .andExpect(jsonPath("$.ano").value(1972))
                .andExpect(jsonPath("$.genero").value("Crime"));
    }

    @Test
    void deveDeletarFilme() throws Exception {
        Long id = criarFilmeViaApi("Filme Temporário", 2020, "Ação");

        mockMvc.perform(delete(BASE + "/" + id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get(BASE + "/" + id))
                .andExpect(status().isNotFound());
    }

    @Test
    void deveRetornar404QuandoNaoExiste() throws Exception {
        mockMvc.perform(get(BASE + "/999999"))
                .andExpect(status().isNotFound());
    }
}