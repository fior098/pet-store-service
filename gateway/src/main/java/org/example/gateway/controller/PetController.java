package org.example.gateway.controller;

import org.example.gateway.dto.PetDTO;
import org.example.gateway.service.PetGatewayService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pets")
public class PetController {
    private final PetGatewayService petGatewayService;

    public PetController(PetGatewayService petGatewayService) {
        this.petGatewayService = petGatewayService;
    }

    @PostMapping
    public ResponseEntity<String> addPet(@RequestBody PetDTO petDTO) {
        petGatewayService.sendPetRequest(petDTO);
        return ResponseEntity.ok("Pet request sent");
    }

    @GetMapping
    public ResponseEntity<List<PetDTO>> getAllPets() {
        List<PetDTO> pets = petGatewayService.getAllPets();
        return ResponseEntity.ok(pets);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updatePet(@PathVariable Long id, @RequestBody PetDTO petDTO) {
        petGatewayService.updatePet(id, petDTO);
        return ResponseEntity.ok("Pet updated");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePet(@PathVariable Long id) {
        petGatewayService.deletePet(id);
        return ResponseEntity.ok("Pet deleted");
    }
}