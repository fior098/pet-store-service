package com.example.catsapp_local.service;

import com.example.catsapp_local.dto.CatDTO;
import com.example.catsapp_local.entity.Cat;
import com.example.catsapp_local.mapper.CatMapper;
import com.example.catsapp_local.repository.CatRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CatService {

    private final CatRepository catRepository;
    private final CatMapper catMapper;

    @Autowired
    public CatService(CatRepository catRepository, CatMapper catMapper) {
        this.catRepository = catRepository;
        this.catMapper = catMapper;
    }

    public CatDTO saveCat(CatDTO catDTO) {
        Cat cat = catMapper.toEntity(catDTO);
        Cat savedCat = catRepository.save(cat);
        return catMapper.toDTO(savedCat);
    }

    public void deleteCat(Long id) {
        if (!catRepository.existsById(id)) {
            throw new EntityNotFoundException("Питомец с ID " + id + " не найден");
        }
        catRepository.deleteById(id);
    }

    public CatDTO getCatById(Long id) {
        Cat cat = catRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Питомец с ID " + id + " не найден"));
        return catMapper.toDTO(cat);
    }

    public List<CatDTO> getCats(int page, int size, String color, String name) {
        return catRepository.findCatsWithFilters(color, name, PageRequest.of(page, size))
                .stream()
                .map(catMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<CatDTO> getAllCats() {
        return catRepository.findAll()
                .stream()
                .map(catMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<CatDTO> getPetsByOwnerId(Long ownerId) {
        return catRepository.findByOwnerId(ownerId)
                .stream()
                .map(catMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<CatDTO> getPetFriends(Long petId) {
        return catRepository.findFriendsByPetId(petId)
                .stream()
                .map(catMapper::toDTO)
                .collect(Collectors.toList());
    }
}