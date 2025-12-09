/*
 * Class: CMSC203 
 * Instructor:
 * Description: (Give a brief description for each Class)
 * Due: 12/08/2025
 * Platform/compiler:
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Adonis Lizama
*/
import java.util.ArrayList;
import java.util.List;

public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;
    private List<Ticket> tickets;

    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();
        tickets = new ArrayList<>();
    }
    
    public List<Animal> getAnimals() {
        return animals;
    }
    public List<Person> getPersons() {
        return persons;
    }

    public List<Building> getBuildings() {
        return buildings;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }
    
    public void addBuilding(Building b) { 
    	buildings.add(b); 
    }

    public void displayAllBuildings() {
        for (Building b : buildings) 
        	System.out.println(b);
    }

    public void addPerson(Person p) { 
    	persons.add(p); 
    }

    public void displayAllPersons() {
        for (Person p : persons) 
        	System.out.println(p);
    }

    public void addAnimal(Animal a) { 
    	animals.add(a); 
    }

    public void displayAllAnimals() {
        for (Animal a : animals) 
        	System.out.println(a);
    }

    public void sortAnimalsByAge() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int min = i;
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getAge() < animals.get(min).getAge())
                    min = j;
            }
            Animal temp = animals.get(i);
            animals.set(i, animals.get(min));
            animals.set(min, temp);
        }
    }
    
    public void sortAnimalsByName() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int min = i;
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getName().compareToIgnoreCase(
                    animals.get(min).getName()) < 0)
                    min = j;
            }
            Animal temp = animals.get(i);
            animals.set(i, animals.get(min));
            animals.set(min, temp);
        }
    }
    
    public Animal searchAnimalByName(String name) {
        for (Animal a : animals) {
            if (a.getName().equalsIgnoreCase(name)) {
                System.out.println("Found: " + a);
                return a;
            }
        }
        System.out.println("Animal not found.");
        return null;
    }
    
    
    public void addTicket(Ticket t) { 
    	tickets.add(t); 
    }
    
   

    // Generate ticket
    public Ticket generateTicket(String dayOfWeek, double basePrice, int age) {
        Ticket ticket = new Ticket(dayOfWeek, basePrice, age);  // Pass dayOfWeek, basePrice, age to Ticket constructor
        addTicket(ticket);
        return ticket;
    }
}
