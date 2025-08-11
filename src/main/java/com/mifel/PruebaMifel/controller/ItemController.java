package com.mifel.PruebaMifel.controller;

import com.mifel.PruebaMifel.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.mifel.PruebaMifel.model.Item;
import com.mifel.PruebaMifel.dto.FiltroItems;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @GetMapping
    public List<Item> getItemsFiltrados(@RequestBody(required = false) FiltroItems filtro) {
        if (filtro == null) {
            return itemService.ListarItems();
        }
        if (filtro.getNombre() != null && !filtro.getNombre().isEmpty() &&
                filtro.getCategoria() != null && !filtro.getCategoria().isEmpty()) {
            System.out.println("Buscando por nombre " + filtro.getNombre() + " y categoria " + filtro.getCategoria());
            return itemService.buscarxCategoriaYNombre(filtro.getNombre(), filtro.getCategoria());

        } else if (filtro.getNombre() != null && !filtro.getNombre().isEmpty()) {
            return itemService.buscarxNombre(filtro.getNombre());

        } else if (filtro.getCategoria() != null && !filtro.getCategoria().isEmpty()) {

            return itemService.buscarxCategoria(filtro.getCategoria());

        } else {
            return itemService.ListarItems();
        }
    }
}
