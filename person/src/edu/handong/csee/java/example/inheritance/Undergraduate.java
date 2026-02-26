package edu.handong.csee.java.example.inheritance;

/**
 * Represents an undergraduate student, specializing the {@link Student} class 
 * with an academic year level.
 * This class introduces specific validation for the student's level (1 through 4) 
 * and demonstrates <b>method overriding</b> and <b>constructor chaining</b> 
 * across three levels of inheritance.
 */
public class Undergraduate extends Student {
    
    /** 1 for freshman, 2 for sophomore, 3 for junior, or 4 for senior. */
    private int level;

    /**
     * Default constructor.
     * Initializes the student as a freshman (level 1) using the 
     * {@link Student} default constructor.
     */
    public Undergraduate() { 
        super();        
        level = 1;  
    } 

    /**
     * Parameterized constructor to initialize name, student number, and level.
     * initialName The name passed up to the Person class.
     * initialStudentNumber The ID passed to the Student class.
     * initialLevel The academic year (must be between 1 and 4).
     */
    public Undergraduate(String initialName, int initialStudentNumber, int initialLevel) { 
        super(initialName, initialStudentNumber);        
        setLevel(initialLevel); 
    }

    /**
     * Resets the identity and academic level of the undergraduate.
     * Utilizes the {@code reset} method from the {@link Student} class.
     * newName The updated name.
     * newStudentNumber The updated ID number.
     * newLevel The updated academic level (1-4).
     */
    public void reset(String newName, int newStudentNumber, int newLevel) { 
        reset(newName, newStudentNumber);        
        setLevel(newLevel);
    }

    /**
     * @return The current academic level (1, 2, 3, or 4).
     */
    public int getLevel() {
        return level;    
    } 

    /**
     * Sets the academic level with strict validation.
     * If the input is outside the range 1-4, the program will print an 
     * error message and terminate.
     * newLevel The integer level to be set.
     */
    public void setLevel(int newLevel) {
        if ((1 <= newLevel) && (newLevel <= 4))           
            level = newLevel;
        else {
            System.out.println("Illegal level!");            
            System.exit(0);       
        }    
    } 

    /**
     * Outputs the full details of the undergraduate student.
     * Invokes {@code super.writeOutput()} to display name and ID, 
     * then appends the student level.
     */
    public void writeOutput() { 
        super.writeOutput();        
        System.out.println("StudentLevel: " + level);    
    } 

    /**
     * Compares this undergraduate to another for equality.
     * Equality is defined as having the same name, student number, 
     * and academic level.
     * otherUndergraduate The object to compare against.
     * return {@code true} if all fields match; {@code false} otherwise.
     */
    public boolean equals(Undergraduate otherUndergraduate) { 
        return equals((Student)otherUndergraduate) && (this.level == otherUndergraduate.level);    
    } 
}