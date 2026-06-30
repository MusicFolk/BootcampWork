package main.java.org.example.menu;

import org.example.model.*;
import org.example.shelter.Shelter;

import java.util.Scanner;

public class ConsoleMenu {
    private final Shelter<Animal> shelter;
    private final Scanner scanner =  new Scanner(System.in);
    public ConsoleMenu(Shelter<Animal> shelter) {
        this.shelter = shelter;
    }

    public void start(){
        // Show menu in a loop
        // Read user input
        // Call correct 'Shelter' methods based on selected option
        while(true){
            printMenu();
            String line = scanner.nextLine();

            switch (line){
                case "1" -> {

                    System.out.print("Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Age: ");
                    int age = Integer.parseInt(scanner.nextLine());

                    System.out.print("Species (dog/cat/bird): ");
                    String species = scanner.nextLine();

                    Animal animal = switch (species.toLowerCase()) {
                        case "dog"  -> new Dog(new AnimalId(), name, age);
                        case "cat"  -> new Cat(new AnimalId(), name, age);
                        case "bird" -> new Bird(new AnimalId(), name, age);
                        default     -> null;
                    };

                    if (animal != null) {
                        shelter.addAnimal(animal);   // <-- the wire
                        System.out.println("Added: " + animal);
                    } else {
                        System.out.println("Unknown species");
                    }
                }
                case "2" ->
                {
                    for (Animal a : shelter.getAllAnimals()) {
                        System.out.println(a);
                    }
                }
                case "3" -> {
                    System.out.print("Species: ");
                    String species = scanner.nextLine();
                    for (Animal a : shelter.findBySpecies(species)) {
                        System.out.println(a);
                    }
                }
                case "4" -> {
                    for (Animal a : shelter.findAvailableAnimals()) {
                        System.out.println(a);
                    }
                }
                case "5" -> {
                    System.out.print("Animal id: ");
                    String id = scanner.nextLine();
                    shelter.markAsAdopted(id);
                }
                case "6" -> {
                    System.out.println("""
                            Available filters:
                            1. Name
                            2. Age
                            """);
                }
                case "0" -> System.exit(0);
                default -> System.out.println("Invalid option. Select from available menu options.");

            }
        }
    }

    private void printMenu(){
        System.out.println("""
                1. Add animal
                2. List all animals
                3. Find animals by species
                4. List available animals
                5. Mark animal as adopted
                6. Filter animals
                0. Exit
                """);
    }
}
