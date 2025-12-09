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

public class Bird implements Animal {
	//instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    //constructor
    public Bird(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
    public void move() {
        System.out.println(name + " flies in the sky.");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " chirps.");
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
        if (this == o) return true;
        if (!(o instanceof Bird)) return false;
        Bird b = (Bird) o;
        return age == b.age &&
               name.equals(b.name) &&
               species.equals(b.species) &&
               color.equals(b.color);
    }

    @Override
    public String toString() {
        return String.format("Bird[name=%s, age=%d, species=%s, color=%s]",
                name, age, species, color);
    }
}  
  

