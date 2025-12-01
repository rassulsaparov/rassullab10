package com.example.demo.controller;

import com.example.demo.dto.ItemDto;
import com.example.demo.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @GetMapping
    public List<ItemDto> getAll() {
        return itemService.getAllItems();
    }

    @GetMapping("/{id}")
    public ItemDto getById(@PathVariable Long id) {
        return itemService.getItem(id);
    }

    @PostMapping
    public ItemDto create(@RequestBody ItemDto dto) {
        return itemService.createItem(dto);
    }

    @PutMapping("/{id}")
    public ItemDto update(@PathVariable Long id, @RequestBody ItemDto dto) {
        dto.setId(id);
        return itemService.updateItem(dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        itemService.deleteItem(id);
    }
}
