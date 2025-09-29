package com.example.fishapp.service;

import com.example.fishapp.model.Fish;
import com.example.fishapp.repository.FishRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class FishServiceTest {

    private FishRepository repository;
    private FishService fishService;

    @BeforeEach
    void setUp() {
        repository = Mockito.mock(FishRepository.class);
        fishService = new FishService(repository);
    }

    @Test
    void testGetAllFish() {
        Fish fish1 = new Fish("Torsk", "Gadus morhua", 50, 2.0);
        Fish fish2 = new Fish("Laks", "Salmo salar", 80, 5.0);

        when(repository.findAll()).thenReturn(Arrays.asList(fish1, fish2));

        List<Fish> result = fishService.getAllFish();

        assertEquals(2, result.size());
        assertEquals("Torsk", result.get(0).getName());
        assertEquals("Gadus morhua", result.get(0).getSpecies());
        verify(repository, times(1)).findAll();
    }

    @Test
    void testAddFish() {
        Fish fish = new Fish("Ørret", "Salmo trutta", 40, 1.5);
        when(repository.save(any(Fish.class))).thenReturn(fish);

        Fish saved = fishService.addFish(fish);

        assertNotNull(saved);
        assertEquals("Ørret", saved.getName());
        assertEquals("Salmo trutta", saved.getSpecies());
        verify(repository, times(1)).save(fish);
    }

    @Test
    void testUpdateFish() {
        Fish existing = new Fish("Sei", "Pollachius virens", 55, 2.2);
        existing.setId(1L);

        Fish updated = new Fish("Makrell", "Scomber scombrus", 40, 0.8);

        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(any(Fish.class))).thenReturn(updated);

        Fish result = fishService.updateFish(1L, updated);

        assertEquals("Makrell", result.getName());
        assertEquals("Scomber scombrus", result.getSpecies());
        assertEquals(40, result.getLength());
        assertEquals(0.8, result.getWeight());
    }

    @Test
    void testDeleteFish() {
        Long id = 1L;
        fishService.deleteFish(id);
        verify(repository, times(1)).deleteById(id);
    }
}
