package com.mifel.PruebaMifel.model;

import lombok.Generated;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

@Getter
@Setter
@Entity
@Table(name = "TBRoles")
public class Roles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idRol")
    private Integer idRol;

    @Column(length = 100, nullable = false, unique = true)
    private String nombre;

    @Column(length = 255)
    private String descripcion;
}
