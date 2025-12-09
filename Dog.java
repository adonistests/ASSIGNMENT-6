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

public class Dog implements Animal, Cloneable {
    // Instance variables
    private String name;
    private int age;
    protected String species;
    protected String color;

    // Constructor
    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
    public void move() {
        System.out.println(name + " runs around.");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " barks.");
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
    public Dog clone() {
        return new Dog(name, age, species, color);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Dog)) return false;
        Dog d = (Dog) o;
        return age == d.age &&
               name.equals(d.name) &&
               species.equals(d.species) &&
               color.equals(d.color);
    }

    @Override
    public String toString() {
        return String.format("Dog[name=%s, age=%d, species=%s, color=%s]",
                name, age, species, color);
    }
    
}    
