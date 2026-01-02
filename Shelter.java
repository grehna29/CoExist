package com.example.coexist.Shelter;

import java.util.ArrayList;
import java.util.List;

public class Shelter {
    private String name;
    private String location;
    private List<Volunteer> volunteers;
    private List<Pet> pets;

    // ✅ Constructor initializes both lists
    public Shelter(String name, String location) {
        this.name = name;
        this.location = location;
        this.volunteers = new ArrayList<>();
        this.pets = new ArrayList<>();
    }

    // === Getters ===
    public String getName() { return name; }
    public String getLocation() { return location; }
    public List<Volunteer> getVolunteers() { return volunteers; }
    public List<Pet> getPets() { return pets; }

    // === Volunteer Management ===
    public void addVolunteer(Volunteer v) {
        volunteers.add(v);
    }

    public boolean removeVolunteer(String name) {
        return volunteers.removeIf(v -> v.getName().equalsIgnoreCase(name));
    }

    // === Pet Management ===
    public void addPet(Pet pet) {
        pets.add(pet);
    }

    public void adoptPet(String petName) {
        for (Pet pet : pets) {
            if (pet.getName().equalsIgnoreCase(petName) && !pet.isAdopted()) {
                pet.setAdopted(true);
                return;
            }
        }
    }
}
