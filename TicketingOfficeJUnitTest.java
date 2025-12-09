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

public class TicketingOfficeJUnitTest {

    private TicketingOffice office;

    @BeforeEach
    void setUp() {
        office = new TicketingOffice("Green", 40.0, 20.0);
    }

    @Test
    void testConstructor() {
        assertEquals("Green", office.getColor());
        assertEquals(40.0, office.getLength(), 0.001);
        assertEquals(20.0, office.getWidth(), 0.001);
        assertEquals("Ticketing Office", office.getBuildingType());
    }

    @Test
    void testSetSize() {
        office.setSize(60.0, 25.0);
        assertEquals(60.0, office.getLength(), 0.001);
        assertEquals(25.0, office.getWidth(), 0.001);
    }

    @Test
    void testSetColor() {
        office.setColor("Purple");
        assertEquals("Purple", office.getColor());
    }

    @Test
    void testSetBuildingType() {
        office.setBuildingType("Kiosk");
        assertEquals("Kiosk", office.getBuildingType());
    }

    @Test
    void testToString() {
        String out = office.toString();
        assertTrue(out.contains("Green"));
        assertTrue(out.contains("40.0"));
        assertTrue(out.contains("20.0"));
        assertTrue(out.contains("Ticketing Office"));
    }
}
