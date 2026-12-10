
package com.borisovia.lab2.entity;

public class Teacher {

    private int id;
    private String name;
    private int experienceYears;

    public Teacher(int id, String name, int experienceYears) {
        this.id = id;
        this.name = name;
        this.experienceYears = experienceYears;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    @Override
    public String toString() {
        return "Teacher{id=" + id
                + ", name='" + name + '\''
                + ", experienceYears=" + experienceYears
                + '}';
    }
}
