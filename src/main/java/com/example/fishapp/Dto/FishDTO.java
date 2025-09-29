package com.example.fishapp.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class FishDTO {

    private Long id; // optional for create, required for update

    @NotBlank(message = "Name cannot be blank")
    private String name;

    @NotBlank(message = "Species cannot be blank")
    private String species;

    @Positive(message = "Length must be positive")
    private double length;

    @Positive(message = "Weight must be positive")
    private double weight;

    public FishDTO() {}

    public FishDTO(Long id, String name, String species, double length, double weight) {
        this.id = id;
        this.name = name;
        this.species = species;
        this.length = length;
        this.weight = weight;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }

    public double getLength() { return length; }
    public void setLength(double length) { this.length = length; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
}
