
public class Main {

    public static void main(String[] args) {

        // Create animals
        Animal lion = new Animal("Leo", "Lion", 5, 190.5, true);
        Animal elephant = new Animal("Ellie", "Elephant", 10, 300.0, true);
        Animal giraffe = new Animal("Gira", "Giraffe", 7, 250.0, false);

        // Create zookeepers
        Zookeeper anna = new Zookeeper("Anna", 101, 3, lion);
        Zookeeper daniel = new Zookeeper("Daniel", 102, 5, elephant);
        Zookeeper michael = new Zookeeper("Michael", 103, 2, giraffe);

        // Create zoo
        Zoo zoo = new Zoo("Astana Zoo", "Astana");

        // Add animals and zookeepers
        zoo.addAnimal(lion);
        zoo.addAnimal(elephant);
        zoo.addAnimal(giraffe);

        zoo.addZookeeper(anna);
        zoo.addZookeeper(daniel);
        zoo.addZookeeper(michael);

        // Display zoo information
        zoo.displayZooInfo();

        // Display animals
        System.out.println("\n--- Animals ---");
        zoo.showAnimals();

        // Display zookeepers
        System.out.println("--- Zookeepers ---");
        zoo.showZookeepers();

        // Feed animals
        System.out.println("--- Feeding ---");
        anna.feedAnimal();
        daniel.feedAnimal();
        michael.feedAnimal();
        // Check animal health
        System.out.println("\n--- Health Check ---");
        lion.checkHealth();
        giraffe.checkHealth();

        // Compare animals by age
        System.out.println("\n--- Animal Comparison ---");

        if (lion.getAge() > elephant.getAge()) {
            System.out.println(lion.getName() + " is older.");
        } else if (lion.getAge() < elephant.getAge()) {
            System.out.println(elephant.getName() + " is older.");
        } else {
            System.out.println("Both animals have the same age.");
        }

        // Compare zookeepers by experience
        System.out.println("\n--- Zookeeper Comparison ---");

        if (anna.getExperience() > daniel.getExperience()) {
            System.out.println(anna.getName() + " has more experience.");
        } else if (anna.getExperience() < daniel.getExperience()) {
            System.out.println(daniel.getName() + " has more experience.");
        } else {
            System.out.println("Both zookeepers have the same experience.");
        }
    }
}
