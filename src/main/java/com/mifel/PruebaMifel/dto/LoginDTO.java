package com.mifel.PruebaMifel.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginDTO {
    private String correo;
    private String contrasena;

    public LoginDTO() {
    }

    public LoginDTO(String correo, String contrasena) {
        this.correo = correo;
        this.contrasena = contrasena;
    }
}
