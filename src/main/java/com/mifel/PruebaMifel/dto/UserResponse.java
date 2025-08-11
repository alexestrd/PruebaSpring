package com.mifel.PruebaMifel.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponse {

    private Integer idUsuario;
    private String nombreCompleto;
    private String correo;
    private String rol;
    private Boolean estatus;

    public UserResponse(Integer idUsuario, String nombreCompleto, String correo, String rol, Boolean estatus) {
        this.idUsuario = idUsuario;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.rol = rol;
        this.estatus = estatus;
    }
}
