package com.mifel.PruebaMifel.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Getter
@Setter
public class UserRegister {
    @NotBlank
    @Size(max = 100)
    private String nombre;

    @NotBlank @Size(max = 100)
    private String apellidoP;

    @NotBlank @Size(max = 100)
    private String apellidoM;

    @NotBlank @Email
    @Size(max = 100)
    private String correo;

    @NotBlank @Size(min = 6, max = 100)  // ajusta política
    private String contrasena;

    @NotNull
    private Integer idRol;
}
