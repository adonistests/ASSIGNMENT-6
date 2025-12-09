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
public class TicketingOffice implements Building {
    private String color;
    private double length;
    private double width;
    private String buildingType;

    public TicketingOffice(String color, double length, double width) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Ticketing Office";
    }

    @Override
    public void setSize(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double getLength() { 
    	return length; 
    }

    @Override
    public double getWidth() { 
    	return width; 
    }

    @Override
    public void setColor(String color) { 
    	this.color = color; 
    }

    @Override
    public String getColor() { 
    	return color; 
    }

    @Override
    public void setBuildingType(String type) { 
    	this.buildingType = type; 
    }

    @Override
    public String getBuildingType() { 
    	return buildingType; 
    }

    @Override
    public String toString() {
        return String.format(
            "Building Type: %s, Color: %s, Size: %.2f x %.2f",
            getBuildingType(),
            getColor(),
            getLength(),
            getWidth()
        );
    }
}