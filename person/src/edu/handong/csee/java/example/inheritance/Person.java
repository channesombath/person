package edu.handong.csee.java.example.inheritance;

/**
 * Represents a person with a name.
 * This class serves as the base class (superclass) in an inheritance hierarchy.
 * It provides fundamental attributes and behaviors, such as naming and basic 
 * identity comparison, which can be inherited by more specific classes.
 */
public class Person {
    private String name;

    /**
     * Default constructor.
     * Initializes the person with the placeholder name "No name yet".
     */
    public Person() {
        name = "No name yet";
    }

    /**
     * Parameterized constructor to initialize a person with a specific name.
     * initialName The name to be assigned to this person.
     */
    public Person(String initialName) { 
        name = initialName;
    }

    /**
     * Sets or changes the person's name.
     * @param newName The new string value for the name.
     */
    public void setName(String newName) {
        name = newName;    
    } 

    /**
     * Retrieves the person's name.
     * return The current name of the person.
     */
    public String getName() {
        return name;
    } 

    /**
     * Prints the person's name to the standard output.
     */
    public void writeOutput() {
        System.out.println("Name: " + name);
    } 

    /**
     * Checks if this person has the same name as another Person object.
     * The comparison is case-insensitive.
     * otherPerson The other Person object to compare with.
     * return {@code true} if the names match regardless of case; {@code false} otherwise.
     */
    public boolean hasSameName(Person otherPerson) {
        return this.name.equalsIgnoreCase(otherPerson.name);
    } 
}