package br.pucpr.devops.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class HexControllerApiIT {

    @Autowired
    private MockMvc mockMvc;
    private static final String BASE = "/api/hex";

    @Test
    void deveCodificarTextoParaHex() throws Exception {
        mockMvc.perform(get(BASE + "/codificar")
                        .param("texto", "abc"))
                .andExpect(status().isOk())
                .andExpect(content().string("616263"));
    }

    @Test
    void deveCodificarTextoComEspacos() throws Exception {
        mockMvc.perform(get(BASE + "/codificar")
                        .param("texto", "a b"))
                .andExpect(status().isOk())
                .andExpect(content().string("612062"));
    }

    @Test
    void deveDecodificarHexParaTexto() throws Exception {
        mockMvc.perform(get(BASE + "/decodificar")
                        .param("hex", "616263"))
                .andExpect(status().isOk())
                .andExpect(content().string("abc"));
    }

    @Test
    void deveDecodificarHexComEspacos() throws Exception {
        mockMvc.perform(get(BASE + "/decodificar")
                        .param("hex", "612062"))
                .andExpect(status().isOk())
                .andExpect(content().string("a b"));
    }

    @Test
    void deveValidarHexValido() throws Exception {
        mockMvc.perform(get(BASE + "/validar")
                        .param("hex", "616263"))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    @Test
    void deveValidarHexInvalido() throws Exception {
        mockMvc.perform(get(BASE + "/validar")
                        .param("hex", "xyz"))
                .andExpect(status().isOk())
                .andExpect(content().string("false"));
    }

    @Test
    void deveValidarHexComComprimentoImpar() throws Exception {
        mockMvc.perform(get(BASE + "/validar")
                        .param("hex", "123"))
                .andExpect(status().isOk())
                .andExpect(content().string("false"));
    }
}