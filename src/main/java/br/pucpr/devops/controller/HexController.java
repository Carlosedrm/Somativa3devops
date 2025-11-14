package br.pucpr.devops.controller;

import br.pucpr.devops.service.HexService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hex")
public class HexController {

    private final HexService service;

    @Autowired
    public HexController(HexService service) {
        this.service = service;
    }

    @GetMapping("/codificar")
    public String codificar(@RequestParam String texto) {
        return service.codificarHex(texto);
    }

    @GetMapping("/decodificar")
    public String decodificar(@RequestParam String hex) {
        return service.decodificarHex(hex);
    }

    @GetMapping("/validar")
    public boolean validar(@RequestParam String hex) {
        return service.isHexValido(hex);
    }
}