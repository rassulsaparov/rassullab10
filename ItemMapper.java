package com.example.demo.mapper;

import com.example.demo.dto.ItemDto;
import com.example.demo.entity.Item;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CountryMapper.class})
public interface ItemMapper {

    @Mapping(target = "manufacturer", source = "manufacturer")
    ItemDto toDto(Item entity);

    @Mapping(target = "manufacturer", source = "manufacturer")
    Item toEntity(ItemDto dto);

    List<ItemDto> toDtoList(List<Item> items);
}
