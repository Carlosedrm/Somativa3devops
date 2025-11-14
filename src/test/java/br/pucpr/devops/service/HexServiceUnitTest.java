package br.pucpr.devops.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HexServiceUnitTest {

    private final HexService hexService = new HexService();

    @Test
    void deveCodificarTextoSimples() {
        String resultado = hexService.codificarHex("abc");
        assertEquals("616263", resultado);
    }

    @Test
    void deveCodificarTextoComEspacos() {
        String resultado = hexService.codificarHex("a b");
        assertEquals("612062", resultado);
    }

    @Test
    void deveCodificarTextoVazio() {
        String resultado = hexService.codificarHex("");
        assertEquals("", resultado);
    }

    @Test
    void deveDecodificarHexSimples() {
        String resultado = hexService.decodificarHex("616263");
        assertEquals("abc", resultado);
    }

    @Test
    void deveDecodificarHexComEspacos() {
        String resultado = hexService.decodificarHex("612062");
        assertEquals("a b", resultado);
    }

    @Test
    void deveValidarHexValido() {
        boolean resultado = hexService.isHexValido("616263");
        assertTrue(resultado);
    }

    @Test
    void deveValidarHexInvalido() {
        boolean resultado = hexService.isHexValido("xyz");
        assertFalse(resultado);
    }

    @Test
    void deveValidarHexComComprimentoImpar() {
        boolean resultado = hexService.isHexValido("123");
        assertFalse(resultado);
    }

    @Test
    void deveLancarExcecaoQuandoEntradaNula() {
        assertThrows(IllegalArgumentException.class, () -> {
            hexService.codificarHex(null);
        });
    }

    @Test
    void deveLancarExcecaoQuandoHexComCaracteresInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> {
            hexService.decodificarHex("xyzt");
        });
    }

    @Test
    void deveLancarExcecaoQuandoHexComprimentoImpar() {
        assertThrows(IllegalArgumentException.class, () -> {
            hexService.decodificarHex("123");
        });
    }
}