package org.example.petsservice.service;

import org.example.petsservice.dto.PetDTO;
import org.example.petsservice.exception.NotFoundException;
import org.example.petsservice.mapper.PetMapper;
import org.example.petsservice.model.Pet;
import org.example.petsservice.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class PetService {
    private final PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    public List<PetDTO> getAllPets() {
        return petRepository.findAll().stream()
                .map(PetMapper::toDTO)
                .collect(Collectors.toList());
    }

    public PetDTO getPetById(Long id) {
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pet not found"));
        return PetMapper.toDTO(pet);
    }

    public PetDTO createPet(PetDTO dto) {
        Pet pet = PetMapper.toEntity(dto);
        pet.setId(null);
        return PetMapper.toDTO(petRepository.save(pet));
    }

    public void deletePet(Long id) {
        if (!petRepository.existsById(id)) {
            throw new NotFoundException("Pet not found");
        }
        petRepository.deleteById(id);
    }

    public List<PetDTO> getPetsByOwnerId(Long ownerId) {
        return petRepository.findByOwnerId(ownerId).stream()
                .map(PetMapper::toDTO)
                .collect(Collectors.toList());
    }
}
