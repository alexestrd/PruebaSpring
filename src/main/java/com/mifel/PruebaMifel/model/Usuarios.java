package com.mifel.PruebaMifel.model;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "TBUsuarios")
public class Usuarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idUsuario")
    private Integer idUsuario;

    @Column(length = 100, nullable = false)
    private String nombre;

    @Column(length = 100, nullable = false,name = "apellidoP")
    private String apellidoP;

    @Column(length = 100, nullable = false,name = "apellidoM")
    private String apellidoM;

    @Column(length = 100, nullable = false, unique = true)
    private String correo;

    @Column(length = 100, nullable = false)
    private String contrasena;

    @Column(length = 100, nullable = false,name = "idRol")
    private Integer idRol;

    @Column(nullable = false)
    private Boolean estatus;

    @Column(name = "fechaCreacion", nullable = false)
    private LocalDateTime fechaCreacion;

}
