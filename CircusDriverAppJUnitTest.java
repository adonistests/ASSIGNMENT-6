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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class CircusDriverAppJUnitTest {

    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    @Test
    void testAddDog() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);

        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Dog);
        assertEquals("Shila", animals.get(0).getName());
    }

    @Test
    void testAddBird() {
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
        circus.addAnimal(bird);

        assertEquals(1, circus.getAnimals().size());
        assertEquals("Tweety", circus.getAnimals().get(0).getName());
    }

    @Test
    void testDisplayAnimals() {
        circus.addAnimal(new Dog("Rex", 5, "German Shepherd", "Black"));
        circus.addAnimal(new Bird("Sky", 1, "Parrot", "Green"));

        assertEquals(2, circus.getAnimals().size());
    }

    @Test
    void testSortAnimalsByAge() {
        circus.addAnimal(new Dog("A", 5, "x", "y"));
        circus.addAnimal(new Dog("B", 2, "x", "y"));

        circus.sortAnimalsByAge();

        assertEquals("B", circus.getAnimals().get(0).getName());
    }

    @Test
    void testSortAnimalsByName() {
        circus.addAnimal(new Dog("Charlie", 2, "x", "y"));
        circus.addAnimal(new Dog("Alpha", 3, "x", "y"));

        circus.sortAnimalsByName();

        assertEquals("Alpha", circus.getAnimals().get(0).getName());
    }

    @Test
    void testSearchAnimalByName() {
        Dog dog = new Dog("Lulu", 4, "Poodle", "White");
        circus.addAnimal(dog);

        Animal result = circus.searchAnimalByName("Lulu");
        assertNotNull(result);
        assertEquals("Lulu", result.getName());
    }

    @Test
    void testAddAndDisplayTickets() {
    	circus.addTicket(new Ticket("Monday", 10.0, 10)); 
    	circus.addTicket(new Ticket("Sunday", 40.0, 30)); 

        assertEquals(2, circus.getTickets().size());
    }
}



