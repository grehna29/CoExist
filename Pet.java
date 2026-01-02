package com.example.coexist.Shelter;

public class Pet {
    private String name;
    private String type;
    private int age;
    private boolean adopted;

    public Pet(String name, String type, int age) {
        this.name = name;
        this.type = type;
        this.age = age;
        this.adopted = false;
    }

    public Pet() {

    }

    // Getters and Setters
    public String getName() { return name; }
    public String getType() { return type; }
    public int getAge() { return age; }
    public boolean isAdopted() { return adopted; }
    public void setAdopted(boolean adopted) { this.adopted = adopted; }
    @Override
    public String toString() {
        String status = adopted ? "✅ Adopted" : "🕓 Available";
        return String.format("🐾 %s (%s, Age %d) - %s", name, type, age, status);
    }

}
