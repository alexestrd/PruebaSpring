package com.mifel.PruebaMifel.service;

import com.mifel.PruebaMifel.model.Item;

import java.util.List;

public interface ItemService {
    List<Item> ListarItems();

    List<Item> buscarxCategoria(String categoria);

    List<Item> buscarxNombre(String nombre);

    List<Item> buscarxCategoriaYNombre(String categoria, String nombre);
}
