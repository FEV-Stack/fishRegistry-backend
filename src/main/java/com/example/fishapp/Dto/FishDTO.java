package com.example.fishapp.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class FishDTO {

    private Long id;

    @NotBlank(message = "Navn må fylles ut")
    private String name;

    @NotBlank(message = "Art må fylles ut")
    private String species;

    @Positive(message = "Lengde må være et positivt tall")
    private double length;

    @Positive(message = "Vekt må være et positivt tall")
    private double weight;

    public FishDTO() {}

    public FishDTO(Long id, String name, String species, double length, double weight) {
        this.id = id;
        this.name = name;
        this.species = species;
        this.length = length;
        this.weight = weight;
    }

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
