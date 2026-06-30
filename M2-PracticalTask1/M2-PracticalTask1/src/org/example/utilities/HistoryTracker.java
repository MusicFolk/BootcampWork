package org.example.utilities;

import org.example.model.Animal;

import java.util.ArrayList;
import java.util.List;

public class HistoryTracker {
    public HistoryTracker(){};

    private final List<String> history = new ArrayList<>();

    public void addHistory(Animal animal, String adopterName){
        history.add(animal.getName() + " (" + animal.getSpecies() + ") was adopted by: " + adopterName);
    }
    public void getHistory(){
        for(String s : history) System.out.println(s);
    }
}
