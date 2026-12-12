

public class Zookeeper {

    private String name;
    private int employeeId;
    private int experience;
    private Animal assignedAnimal;

    // Constructor
    public Zookeeper(String name, int employeeId, int experience, Animal assignedAnimal) {
        this.name = name;
        this.employeeId = employeeId;
        this.experience = experience;
        this.assignedAnimal = assignedAnimal;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public int getExperience() {
        return experience;
    }

    public Animal getAssignedAnimal() {
        return assignedAnimal;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public void setAssignedAnimal(Animal assignedAnimal) {
        this.assignedAnimal = assignedAnimal;
    }

    // Methods
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Experience: " + experience + " years");

        if (assignedAnimal != null) {
            System.out.println("Assigned animal: " + assignedAnimal.getName());
        }
    }

    public void feedAnimal() {
        if (assignedAnimal != null) {
            assignedAnimal.feedAnimal();
        }
    }
}
