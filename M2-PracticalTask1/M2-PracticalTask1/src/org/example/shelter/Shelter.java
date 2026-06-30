package org.example.shelter;

import org.example.model.AdoptionStatus;
import org.example.model.Animal;

import java.util.ArrayList;
import java.util.List;

public class Shelter <T extends Animal>{
    private final List<T> animals = new ArrayList<>();

    public void addAnimal(T animal){
        animals.add(animal);
    }

    public List<T> getAllAnimals(){
        return animals;
    }

    public Animal getAnimalById(String id){
        for(T animal : animals){
            if(animal.getId().toString().equals(id)) return animal;
        }
        return null;
    }

    public List<T> findBySpecies(String species){
        List<T> result = new ArrayList<>();
        for(T animal : animals){
            if(animal.getSpecies().equals(species))
                result.add(animal);
        }
        return result;
    }

    public List<T> findAvailableAnimals(){
        List<T> result = new ArrayList<>();
        for(T animal : animals){
            if(animal.getAdoptionStatus().equals(AdoptionStatus.AVAILABLE)) result.add(animal);
        }
        return result;
    }

    public void markAsAdopted(String id){
        for(T animal : animals){
            if(animal.getId().toString().equals(id)) animal.markAsAdopted();
        }
    }
}
