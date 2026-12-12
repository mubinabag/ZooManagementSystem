
public class Animal {

    private String name;
    private String species;
    private int age;
    private double weight;
    private boolean isHealthy;

    // Constructor
    public Animal(String name, String species, int age, double weight, boolean isHealthy) {
        this.name = name;
        this.species = species;
        this.age = age;
        this.weight = weight;
        this.isHealthy = isHealthy;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getAge() {
        return age;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isHealthy() {
        return isHealthy;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setHealthy(boolean isHealthy) {
        this.isHealthy = isHealthy;
    }

    // Methods
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age);
        System.out.println("Weight: " + weight);
        System.out.println("Healthy: " + isHealthy);
    }

    public void feedAnimal() {
        System.out.println(name + " is eating.");
    }

    public void checkHealth() {
        if (isHealthy) {
            System.out.println(name + " is healthy.");
        } else {
            System.out.println(name + " is sick.");
        }
    }
}

