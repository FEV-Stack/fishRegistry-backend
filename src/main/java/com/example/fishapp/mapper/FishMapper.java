package com.example.fishapp.mapper;

import com.example.fishapp.Dto.FishDTO;
import com.example.fishapp.model.Fish;

public class FishMapper {

    public static FishDTO toDTO(Fish fish) {
        if (fish == null) return null;

        FishDTO fishDTO = new FishDTO();
        fishDTO.setId(fish.getId());
        fishDTO.setName(fish.getName());
        fishDTO.setSpecies(fish.getSpecies());
        fishDTO.setLength(fish.getLength());
        fishDTO.setWeight(fish.getWeight());
        return fishDTO;
    }

    public static Fish toEntity(FishDTO fishDTO) {
        if (fishDTO == null) return null;

        Fish fish = new Fish();
        fish.setId(fishDTO.getId());
        fish.setName(fishDTO.getName());
        fish.setSpecies(fishDTO.getSpecies());
        fish.setLength(fishDTO.getLength());
        fish.setWeight(fishDTO.getWeight());

        return fish;
    }
}
