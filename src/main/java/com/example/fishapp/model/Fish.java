package com.example.fishapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "fish")
public class Fish {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String species;
    private double length;
    private double weight;

    public Fish() {}

    public Fish(String name, String species, double length, double weight) {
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
