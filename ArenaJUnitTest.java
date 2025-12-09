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

import static org.junit.jupiter.api.Assertions.*;

class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena("Blue", 100.0, 50.0);
    }

    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Blue", arena.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, arena.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, arena.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Arena", arena.getBuildingType(), "Initial building type is incorrect.");
    }

    @Test
    void testSetSize() {
        arena.setSize(200.0, 80.0);
        assertEquals(200.0, arena.getLength(), 0.001);
        assertEquals(80.0, arena.getWidth(), 0.001);
    }

    @Test
    void testSetColor() {
        arena.setColor("Red");
        assertEquals("Red", arena.getColor());
    }


    @Test
    void testSetBuildingType() {
        arena.setBuildingType("Performance Hall");
        assertEquals("Performance Hall", arena.getBuildingType());
    }

      
    @Test
    void testToString() {
        String output = arena.toString();
        assertTrue(output.contains("Blue"));
        assertTrue(output.contains("100.0"));
        assertTrue(output.contains("50.0"));
        assertTrue(output.contains("Arena"));
    }

    
    
}
