package com.example;

import java.util.HashSet;
import java.util.Set;

public class Promotion {
   Set<String> groupes = new HashSet<>();
 
 
 public void addGroup(String g) {
        groupes.add(g);
    }

    public boolean contains(String g) {
        return groupes.contains(g);
    } 
}
