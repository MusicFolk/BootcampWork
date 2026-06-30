package org.example.menu;

import org.example.utilities.HistoryTracker;
import org.example.utilities.Utility;
import org.example.model.*;
import org.example.shelter.Shelter;
import lombok.RequiredArgsConstructor;

import java.util.Scanner;

@RequiredArgsConstructor
public class ConsoleMenu {
    private final Shelter<Animal> shelter;
    private final Utility<Animal> utility = new Utility<>();
    private final HistoryTracker history = new HistoryTracker();
    private final Scanner scanner = new Scanner(System.in);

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

                    System.out.print("Species (dog/cat/bird/hamster): ");
                    String species = scanner.nextLine();

                    Animal animal = switch (species.toLowerCase()) {
                        case "dog"  -> new Dog(new AnimalId(), name, age);
                        case "cat"  -> new Cat(new AnimalId(), name, age);
                        case "bird" -> new Bird(new AnimalId(), name, age);
                        case "hamster" -> new Hamster(new AnimalId(), name, age);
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
                    Animal adopted = shelter.getAnimalById(id);
                    if (adopted != null) {
                        shelter.markAsAdopted(id);
                        System.out.println("Enter adopters name:");
                        String name = scanner.nextLine();
                        history.addHistory(adopted, name);
                    } else {
                        System.out.println("Animal not found");
                    }
                }
                case "6" -> {
                    boolean exit = false;
                    while(exit == false){
                        System.out.println("""
                                1. Average age of animals
                                2. Find oldest animal
                                3. Display count of animals by species
                                0. Back to main menu
                                """);
                        String in = scanner.nextLine();
                        switch (in){
                            case "1" -> {
                                System.out.println("Average age: " + utility.calculateAverageAge(shelter.getAllAnimals()));
                                exit = true;
                            }
                            case "2" ->{
                                Animal oldest = utility.oldestAnimalAge(shelter.getAllAnimals());
                                System.out.println(oldest.getName() + " is a "+ oldest.getSpecies()+" and is " + oldest.getAge() + " years old.");
                                exit = true;
                            }
                            case "3" -> {
                                utility.speciesCount(shelter.getAllAnimals());
                                exit = true;
                            }
                            case "0" -> exit = true;
                            default -> System.out.println("Invalid option. Select from available menu options.");
                        }
                    }
                }
                case "7" -> {
                    history.getHistory();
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
                6. Utilities
                7. Adoption history
                0. Exit
                """);
    }
}
