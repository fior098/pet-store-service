package org.example.ownersservice.service;

import org.example.ownersservice.dto.OwnerDTO;
import org.example.ownersservice.exception.NotFoundException;
import org.example.ownersservice.mapper.OwnerMapper;
import org.example.ownersservice.model.Owner;
import org.example.ownersservice.repository.OwnerRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OwnerService {
    private final OwnerRepository ownerRepository;

    public OwnerService(OwnerRepository ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

    public List<OwnerDTO> getAllOwners() {
        return ownerRepository.findAll().stream()
                .map(OwnerMapper::toDTO)
                .collect(Collectors.toList());
    }

    public OwnerDTO getOwnerById(Long id) {
        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Owner not found"));
        return OwnerMapper.toDTO(owner);
    }

    public OwnerDTO createOwner(OwnerDTO dto) {
        Owner owner = OwnerMapper.toEntity(dto);
        owner.setId(null);
        return OwnerMapper.toDTO(ownerRepository.save(owner));
    }

    public void deleteOwner(Long id) {
        if (!ownerRepository.existsById(id)) {
            throw new NotFoundException("Owner not found");
        }
        ownerRepository.deleteById(id);
    }
}
