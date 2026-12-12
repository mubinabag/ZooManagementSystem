
public class Zoo {

    private String zooName;
    private String location;

    private Animal[] animals = new Animal[10];
    private Zookeeper[] zookeepers = new Zookeeper[10];

    private int animalCount = 0;
    private int zookeeperCount = 0;

    // Constructor
    public Zoo(String zooName, String location) {
        this.zooName = zooName;
        this.location = location;
    }

    // Getters
    public String getZooName() {
        return zooName;
    }

    public String getLocation() {
        return location;
    }

    // Setters
    public void setZooName(String zooName) {
        this.zooName = zooName;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    // Add animal
    public void addAnimal(Animal animal) {
        if (animalCount < animals.length) {
            animals[animalCount] = animal;
            animalCount++;
        }
    }

    // Add zookeeper
    public void addZookeeper(Zookeeper zookeeper) {
        if (zookeeperCount < zookeepers.length) {
            zookeepers[zookeeperCount] = zookeeper;
            zookeeperCount++;
        }
    }

    // Display zoo information
    public void displayZooInfo() {
        System.out.println("Zoo: " + zooName);
        System.out.println("Location: " + location);
        System.out.println("Number of animals: " + animalCount);
        System.out.println("Number of zookeepers: " + zookeeperCount);
    }

    // Display all animals
    public void showAnimals() {
        for (int i = 0; i < animalCount; i++) {
            animals[i].displayInfo();
            System.out.println();
        }
    }

    // Display all zookeepers
    public void showZookeepers() {
        for (int i = 0; i < zookeeperCount; i++) {
            zookeepers[i].displayInfo();
            System.out.println();
        }
    }
}
