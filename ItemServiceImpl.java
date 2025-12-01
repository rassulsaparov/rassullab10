package com.example.demo.service;

import com.example.demo.dto.ItemDto;
import com.example.demo.entity.Country;
import com.example.demo.entity.Item;
import com.example.demo.mapper.ItemMapper;
import com.example.demo.repository.CountryRepository;
import com.example.demo.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final CountryRepository countryRepository;
    private final ItemMapper itemMapper;

    @Override
    public List<ItemDto> getAllItems() {
        return itemMapper.toDtoList(itemRepository.findAll());
    }

    @Override
    public ItemDto getItem(Long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found: " + id));
        return itemMapper.toDto(item);
    }

    @Override
    public ItemDto createItem(ItemDto dto) {
        Country manufacturer = countryRepository.findById(dto.getManufacturer().getId())
                .orElseThrow(() -> new RuntimeException("Manufacturer not found"));

        Item item = itemMapper.toEntity(dto);
        item.setManufacturer(manufacturer);

        return itemMapper.toDto(itemRepository.save(item));
    }

    @Override
    public ItemDto updateItem(ItemDto dto) {
        Item item = itemRepository.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException("Item not found: " + dto.getId()));

        item.setName(dto.getName());
        item.setPrice(dto.getPrice());
        item.setQuantity(dto.getQuantity());

        Country manufacturer = countryRepository.findById(dto.getManufacturer().getId())
                .orElseThrow(() -> new RuntimeException("Manufacturer not found"));

        item.setManufacturer(manufacturer);

        return itemMapper.toDto(itemRepository.save(item));
    }

    @Override
    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }
}
