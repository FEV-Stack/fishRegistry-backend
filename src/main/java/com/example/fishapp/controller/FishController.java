package com.example.fishapp.controller;

import com.example.fishapp.Dto.FishDTO;
import com.example.fishapp.mapper.FishMapper;
import com.example.fishapp.model.Fish;
import com.example.fishapp.service.FishService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fish")
@CrossOrigin(origins = "http://localhost:3000")
public class FishController {

    private final FishService fishService;

    public FishController(FishService fishService) {
        this.fishService = fishService;
    }

    @PostMapping
    public FishDTO addFish(@Valid @RequestBody FishDTO fishDTO) {
        Fish fish = FishMapper.toEntity(fishDTO);
        Fish savedFish = fishService.addFish(fish);
        return FishMapper.toDTO(savedFish);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFish(@PathVariable Long id) {
        fishService.deleteFish(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<FishDTO> getAllFish() {
        List<Fish> fishList = fishService.getAllFish();
        return fishList.stream().map(FishMapper::toDTO).toList();
    }

    @PutMapping("/{id}")
    public FishDTO updateFish(@PathVariable Long id,@Valid @RequestBody FishDTO fishDTO) {
        Fish fish = FishMapper.toEntity(fishDTO);
        Fish updatedFish = fishService.updateFish(id, fish);
        return FishMapper.toDTO(updatedFish);
    }
}
