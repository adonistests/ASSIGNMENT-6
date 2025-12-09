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
import java.util.Objects;

public class Horse implements Animal {
	
	//instance variables
	private String name;
    private int age;
    private String species;
    private String color;
    
    //constructor
    public Horse(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
    public void move() {
        System.out.println(name + " gallops gracefully.");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " neighs.");
    }

    @Override
    public String getName() { 
    	return name; 
    }

    @Override
    public int getAge() { 
    	return age; 
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) 
        	return true;
        if (!(o instanceof Horse)) 
        	return false;
        Horse h = (Horse) o;
        return age == h.age &&
               name.equals(h.name) &&
               species.equals(h.species) &&
               color.equals(h.color);
    }

    @Override
    public String toString() {
        return String.format("Horse[name=%s, age=%d, species=%s, color=%s]",
                name, age, species, color);
    }
 
}
