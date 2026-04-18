
package com.example.catsapp_local.controller;

import com.example.catsapp_local.dto.CatDTO;
import com.example.catsapp_local.service.CatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cats")
public class CatController {

    private final CatService catService;

    @Autowired
    public CatController(CatService catService) {
        this.catService = catService;
    }

    @PostMapping
    public ResponseEntity<CatDTO> createCat(@RequestBody CatDTO catDTO) {
        CatDTO createdCat = catService.saveCat(catDTO);
        return ResponseEntity.ok(createdCat);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCat(@PathVariable Long id) {
        catService.deleteCat(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CatDTO> getCatById(@PathVariable Long id) {
        CatDTO catDTO = catService.getCatById(id);
        return ResponseEntity.ok(catDTO);
    }
    
    @GetMapping
    public ResponseEntity<List<CatDTO>> getCats(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) String name) {
        List<CatDTO> cats = catService.getCats(page, size, color, name);
        return ResponseEntity.ok(cats);
    }


    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<CatDTO>> getCatsByOwnerId(@PathVariable Long ownerId) {
        List<CatDTO> cats = catService.getPetsByOwnerId(ownerId);
        return ResponseEntity.ok(cats);
    }

    @GetMapping("/{petId}/friends")
    public ResponseEntity<List<CatDTO>> getCatFriends(@PathVariable Long petId) {
        List<CatDTO> friends = catService.getPetFriends(petId);
        return ResponseEntity.ok(friends);
    }
}