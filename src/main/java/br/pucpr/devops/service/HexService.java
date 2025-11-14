package br.pucpr.devops.service;

import org.springframework.stereotype.Service;

@Service
public class HexService {

    public String codificarHex(String texto) {
        if (texto == null) {
            throw new IllegalArgumentException("Entrada deve ser uma string");
        }
        
        StringBuilder hex = new StringBuilder();
        for (char c : texto.toCharArray()) {
            hex.append(String.format("%02x", (int) c));
        }
        return hex.toString();
    }

    public String decodificarHex(String hex) {
        if (hex == null) {
            throw new IllegalArgumentException("Entrada deve ser uma string");
        }
        
        hex = hex.replaceAll("\\s", "");
        
        if (hex.length() % 2 != 0) {
            throw new IllegalArgumentException("String hexadecimal deve ter comprimento par");
        }
        
        if (!hex.matches("^[0-9a-fA-F]*$")) {
            throw new IllegalArgumentException("String contém caracteres não hexadecimais");
        }
        
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < hex.length(); i += 2) {
            String str = hex.substring(i, i + 2);
            resultado.append((char) Integer.parseInt(str, 16));
        }
        
        return resultado.toString();
    }

    public boolean isHexValido(String hex) {
        if (hex == null) {
            return false;
        }
        
        hex = hex.replaceAll("\\s", "");
        return hex.matches("^[0-9a-fA-F]*$") && hex.length() % 2 == 0;
    }
}