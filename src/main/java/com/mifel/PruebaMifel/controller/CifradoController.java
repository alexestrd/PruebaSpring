package com.mifel.PruebaMifel.controller;

import com.mifel.PruebaMifel.dto.TextoCifradoDTO;
import com.mifel.PruebaMifel.service.CifradoService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cifrado")
public class CifradoController {

    private final CifradoService cifradoService;

    public CifradoController(CifradoService cifradoService) {
        this.cifradoService = cifradoService;
    }

    @RequestMapping("/cifrar")
    public String Cifrado(@RequestBody String texto) {
        if (texto == null) {
            return "El texto a cifrar no puede ser nulo";
        }
        try {
            return cifradoService.cifrar(texto);
        } catch (Exception e) {
            return "Error al cifrar: " + e.getMessage();
        }
    }

    @RequestMapping("/descifrar")
    public String Descifrado(@RequestBody TextoCifradoDTO textoCifrado) {
        if (textoCifrado == null) {
            return "El texto a descifrar no puede ser nulo";   }
        try {
            return cifradoService.descifrar(textoCifrado.getTextoCifrado());
        } catch (Exception e) {
            return "Error al descifrar: " + e.getMessage(); }}
}
