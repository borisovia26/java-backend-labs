package com.borisovia.lab1.service;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

public class GenderGrouperService {
    private final Hashtable<String, List<String>> groups = new Hashtable<>();

    public void addCharacter(String name, String gender) {
        if (!groups.containsKey(gender)) {
            groups.put(gender, new ArrayList<>());
        }

        groups.get(gender).add(name);
    }

    public Hashtable<String, List<String>> getGroups() {
        return groups;
    }
}
