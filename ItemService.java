package com.example.demo.service;

import com.example.demo.dto.ItemDto;

import java.util.List;

public interface ItemService {
    List<ItemDto> getAllItems();
    ItemDto getItem(Long id);
    ItemDto createItem(ItemDto dto);
    ItemDto updateItem(ItemDto dto);
    void deleteItem(Long id);
}
