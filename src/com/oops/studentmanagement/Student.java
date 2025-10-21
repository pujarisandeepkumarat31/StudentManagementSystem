package com.oops.studentmanagement;

public class Student extends Person implements Evaluatable {
	private double marks;
	private static int studentCount = 0;
	
	public Student(String name, int id, double marks) {
		super(name,id);
		if (!StudentUtils.isValidMarks(marks)) {
            throw new IllegalArgumentException("Invalid marks! Must be between 0 and 100.");
        }
        this.marks = marks;
        studentCount++;
    }
	
	public double getMarks() {
		return marks;
	}
	public static int getStudentCount() {
        return studentCount;
    }
	
	public void setMarks(double marks) {
        if (StudentUtils.isValidMarks(marks)) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks! Not updated.");
        }
    }
	
	@Override
	public void displayInfo() {
		System.out.println("School: " + SCHOOL_NAME);
		System.out.println("Name:"+getName());
		System.out.println("ID:"+getId());
		System.out.println("Marks:"+marks);
	}
	
	/*public char calculateGrade() {
		if(marks>=90) return 'A';
		else if (marks >= 75) return 'B';
        else if (marks >= 60) return 'C';
        else return 'D';
	}*/
	@Override
	public char calculateGrade() {
        if (marks >= 90) return 'A';
        else if (marks >= 75) return 'B';
        else if (marks >= 60) return 'C';
        else return 'D';
	}
}
