package com.mifel.PruebaMifel.repository;

import com.mifel.PruebaMifel.model.Roles;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolRepository extends JpaRepository<Roles, Integer> {
    Roles findByNombre(String nombre);
}