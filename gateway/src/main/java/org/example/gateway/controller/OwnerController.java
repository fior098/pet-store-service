package org.example.gateway.controller;

import org.example.gateway.dto.OwnerDTO;
import org.example.gateway.service.OwnerGatewayService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/owners")
public class OwnerController {
    private final OwnerGatewayService ownerGatewayService;

    public OwnerController(OwnerGatewayService ownerGatewayService) {
        this.ownerGatewayService = ownerGatewayService;
    }

    @PostMapping
    public ResponseEntity<String> addOwner(@RequestBody OwnerDTO ownerDTO) {
        ownerGatewayService.sendOwnerRequest(ownerDTO);
        return ResponseEntity.ok("Owner request sent");
    }

    @GetMapping
    public ResponseEntity<List<OwnerDTO>> getAllOwners() {
        List<OwnerDTO> owners = ownerGatewayService.getAllOwners();
        return ResponseEntity.ok(owners);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateOwner(@PathVariable Long id, @RequestBody OwnerDTO ownerDTO) {
        ownerGatewayService.updateOwner(id, ownerDTO);
        return ResponseEntity.ok("Owner updated");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOwner(@PathVariable Long id) {
        ownerGatewayService.deleteOwner(id);
        return ResponseEntity.ok("Owner deleted");
    }
}