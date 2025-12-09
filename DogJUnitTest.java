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
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DogJUnitTest {

    private Dog dog;

    @BeforeEach
    void setUp() {
        dog = new Dog("Buddy", 5, "Labrador", "Brown");
    }

    @Test
    void testGetAge() {
        assertEquals(5, dog.getAge());
    }

    @Test
    void testEqualsSameFields() {
        Dog anotherDog = new Dog("Buddy", 5, "Labrador", "Brown");
        assertEquals(dog, anotherDog);
    }

}
