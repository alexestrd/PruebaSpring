package com.mifel.PruebaMifel.service.impl;

import com.mifel.PruebaMifel.repository.ItemRepository;
import com.mifel.PruebaMifel.service.ItemService;
import com.mifel.PruebaMifel.model.Item;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    public ItemServiceImpl(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public List<Item> ListarItems() {
        return itemRepository.findAll();
    }

    @Override
    public List<Item> buscarxCategoria(String categoria) {
        return itemRepository.findByCategoria(categoria);
    }

    @Override
    public List<Item> buscarxNombre(String nombre) {
        return itemRepository.findByNombre(nombre);
    }

    @Override
    public List<Item> buscarxCategoriaYNombre(String categoria, String nombre) {
        return itemRepository.findByCategoriaAndNombre(nombre,categoria);
    }
}
