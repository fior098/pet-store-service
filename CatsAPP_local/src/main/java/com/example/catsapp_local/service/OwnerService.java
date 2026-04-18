package com.example.catsapp_local.service;

import com.example.catsapp_local.dto.OwnerDTO;
import com.example.catsapp_local.entity.Owner;
import com.example.catsapp_local.Exception.EntityNotFoundException;
import com.example.catsapp_local.mapper.OwnerMapper;
import com.example.catsapp_local.repository.OwnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class OwnerService {

    private final OwnerRepository ownerRepository;
    private final OwnerMapper ownerMapper;

    @Autowired
    public OwnerService(OwnerRepository ownerRepository, OwnerMapper ownerMapper) {
        this.ownerRepository = ownerRepository;
        this.ownerMapper = ownerMapper;
    }

    public OwnerDTO saveOwner(OwnerDTO ownerDTO) {
        Owner owner = ownerMapper.toEntity(ownerDTO);
        Owner savedOwner = ownerRepository.save(owner);
        return ownerMapper.toDTO(savedOwner);
    }

    public void deleteOwnerById(Long id) {
        Optional<Owner> ownerOptional = ownerRepository.findById(id);
        if (ownerOptional.isEmpty()) {
            throw new EntityNotFoundException("Владелец с ID " + id + " не найден");
        }
        ownerRepository.deleteById(id);
    }

    public OwnerDTO getOwnerById(Long id) {
        Optional<Owner> ownerOptional = ownerRepository.findById(id);
        if (ownerOptional.isEmpty()) {
            throw new EntityNotFoundException("Владелец с ID " + id + " не найден");
        }
        return ownerMapper.toDTO(ownerOptional.get());
    }

    public List<OwnerDTO> getAllOwners() {
        return ownerRepository.findAll().stream()
                .map(ownerMapper::toDTO)
                .collect(Collectors.toList());
    }
}