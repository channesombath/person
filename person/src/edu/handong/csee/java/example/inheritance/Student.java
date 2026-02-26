package edu.handong.csee.java.example.inheritance;

/**
 * Represents a student, extending the {@link Person} class with a student identification number.
 * This class serves as a demonstration of <b>inheritance</b>, where the Student 
 * subclass utilizes the name property from the Person superclass while adding 
 * specific tracking for an academic ID number.

 */
public class Student extends Person {
	
	private int studentNumber;

	/**
	 * Default constructor. Initializes the person's name using the superclass
	 * default constructor and sets the student number to a default of 0.
	 */
	public Student() {
		super();        
		studentNumber = 0; // Indicating no number yet    
	}
	
	/**
	 * Overloaded constructor to set both name and student number upon instantiation.
	 * initialName The name to be passed to the Person superclass.
	 * initialStudentNumber The unique ID number for the student.
	 */
	public Student(String initialName, int initialStudentNumber) {
		super(initialName);        
		studentNumber = initialStudentNumber;    
	}
	
	/**
	 * Resets both the name and the student number to new values.
	 * * @param newName The new name for the student.
	 * @param newStudentNumber The new ID number for the student.
	 */
	public void reset(String newName, int newStudentNumber) {
		setName(newName);        
		studentNumber = newStudentNumber;
	}
	
	/**
	 * Retrieves the student's identification number.
	 * @return the integer studentNumber.
	 */
	public int getStudentNumber() {
		return studentNumber;
	}
	
	/**
	 * Updates the student's identification number.
	 * @param newStudentNumber The new integer ID to assign.
	 */
	public void setStudentNumber(int newStudentNumber) {
		studentNumber = newStudentNumber;
	}
	
	/**
	 * Prints the student's full information to the console.
	 * Accesses the name via the inherited {@code getName()} method.
	 */
	public void writeOutput() {
		System.out.println("Name: " + getName());
		System.out.println("Student Number: " + studentNumber); 
	}
	
	/**
	 * Compares this student to another student for equality.
	 * Two students are considered equal if they have the same name (checked via 
	 * {@code hasSameName}) and the same student number.
	 * otherStudent The student object to compare against.
	 * return true if both the name and student number match; false otherwise.
	 */
	public boolean equals(Student otherStudent) {
		return this.hasSameName(otherStudent) && (this.studentNumber == otherStudent.studentNumber);
	} 

}