package edu.handong.csee.java.example.inheritance;

/**
 * The main entry point of the program.
 * It performs the following steps:
 * 1. Creates a new Student instance.
 * 2. Sets the name (inherited from Person).
 * 3. Sets the student ID number.
 * 4. Outputs the object data to the console.
 */

public class InheritanceDemonstrator {

	public static void main(String[] args) {
		 Student s = new Student();
		 s.setName("Warren Peace");
		 s.setStudentNumber(1234);
		 s.writeOutput();
	}

}