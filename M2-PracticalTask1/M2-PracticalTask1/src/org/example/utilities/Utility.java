package org.example.utilities;

import org.example.model.Animal;

import java.util.ArrayList;
import java.util.List;

public class Utility <T extends Animal>{
    public Utility(){};

    private List<T> animals = new ArrayList<>();

    public static double calculateAverageAge(List<Animal> animals){
        double averageAge = 0;
        for(Animal animal : animals){
            averageAge += animal.getAge();
        }
        return averageAge / animals.size();
    }
    public static Animal oldestAnimalAge(List<Animal> animals) {
        int max = 0;
        Animal oldest = null;
        for (Animal animal : animals) {
            if (animal.getAge() > max) {
                max = animal.getAge();
                oldest = animal;
            }
        }
        return oldest;
    }
    public static void speciesCount (List<Animal> animals){
        int k=0;
        for(Animal animal : animals){
            if(animal.getSpecies().equals("Dog")){
                k++;
            }
        }
        System.out.println("Dogs: " + k);
        k=0;
        for(Animal animal : animals){
            if(animal.getSpecies().equals("Cat")){
                k++;
            }
        }
        System.out.println("Cats: " + k);
        k=0;
        for(Animal animal : animals){
            if(animal.getSpecies().equals("Bird")){
                k++;
            }
        }
        System.out.println("Birds: " + k);
        k=0;
        for(Animal animal : animals){
            if(animal.getSpecies().equals("Hamster")){
                k++;
            }
        }
        System.out.println("Hamsters: " + k);
    }
}
