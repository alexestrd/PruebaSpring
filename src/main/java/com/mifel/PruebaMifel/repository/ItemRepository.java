package com.mifel.PruebaMifel.repository;

import com.mifel.PruebaMifel.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Integer> {
    List<Item> findByCategoria(String categoria);
    List<Item> findByNombre(String nombre);
    List<Item> findByCategoriaAndNombre( String nombre,String categoria);
    List<Item> findAll();
}
