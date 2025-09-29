package com.example.fishapp.service;

import com.example.fishapp.model.Fish;
import com.example.fishapp.repository.FishRepository;
import jakarta.persistence.metamodel.SingularAttribute;
import org.springframework.data.jpa.domain.AbstractPersistable;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

@Service
public class FishService {
    private final FishRepository repository;

    public FishService(FishRepository repository) {
        this.repository = repository;
    }

    public List<Fish> getAllFish() {
        return repository.findAll();
    }

    public Fish addFish(Fish fish) {
        return repository.save(fish);
    }

    public void deleteFish(Long id) {
        repository.deleteById(id);
    }


    public Fish updateFish(Long id, Fish fish) {
        Fish existingFishEntry = repository.findById(id).orElseThrow(() ->
                new RuntimeException("Fish with id " + id + " not found")
        );

        existingFishEntry.setName(fish.getName());
        existingFishEntry.setSpecies(fish.getSpecies());
        existingFishEntry.setLength(fish.getLength());
        existingFishEntry.setWeight(fish.getWeight());

        return repository.save(existingFishEntry);
    }
}