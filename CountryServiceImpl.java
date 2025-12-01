package com.example.demo.service;

import com.example.demo.dto.CountryDto;
import com.example.demo.entity.Country;
import com.example.demo.mapper.CountryMapper;
import com.example.demo.repository.CountryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CountryServiceImpl implements CountryService {

    private final CountryRepository countryRepository;
    private final CountryMapper countryMapper;

    @Override
    public List<CountryDto> getAllCountries() {
        return countryMapper.toDtoList(countryRepository.findAll());
    }

    @Override
    public CountryDto getCountry(Long id) {
        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Country not found: " + id));
        return countryMapper.toDto(country);
    }

    @Override
    public CountryDto createCountry(CountryDto dto) {
        Country saved = countryRepository.save(countryMapper.toEntity(dto));
        return countryMapper.toDto(saved);
    }

    @Override
    public CountryDto updateCountry(CountryDto dto) {
        Country entity = countryRepository.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException("Country not found: " + dto.getId()));

        entity.setName(dto.getName());
        entity.setCode(dto.getCode());

        return countryMapper.toDto(countryRepository.save(entity));
    }

    @Override
    public void deleteCountry(Long id) {
        countryRepository.deleteById(id);
    }
}
