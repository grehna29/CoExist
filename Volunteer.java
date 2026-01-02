package com.example.coexist.Shelter;

public class Volunteer {
    private String name;
    private int age;
    private String role;

    public Volunteer(String name, int age, String role) {
        this.name = name;
        this.age = age;
        this.role = role;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getRole() { return role; }

    @Override
    public String toString() {
        return String.format("👤 %s (Age: %d) — Role: %s", name, age, role);
    }
}
