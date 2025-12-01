package com.example.demo.controller;

import com.example.demo.dto.CountryDto;
import com.example.demo.service.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/countries")
@RequiredArgsConstructor
public class CountryController {

    private final CountryService countryService;

    @GetMapping
    public List<CountryDto> getAll() {
        return countryService.getAllCountries();
    }

    @GetMapping("/{id}")
    public CountryDto getById(@PathVariable Long id) {
        return countryService.getCountry(id);
    }

    @PostMapping
    public CountryDto create(@RequestBody CountryDto dto) {
        return countryService.createCountry(dto);
    }

    @PutMapping("/{id}")
    public CountryDto update(@PathVariable Long id, @RequestBody CountryDto dto) {
        dto.setId(id);
        return countryService.updateCountry(dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        countryService.deleteCountry(id);
    }
}
