package com.oops.studentmanagement;

public class GraduateStudent extends Student {
	private String degree;
	
	public GraduateStudent(String name, int id, double marks, String degree) {
		super(name,id,marks);
		this.degree=degree;
	}
	
	public String getDegree() {
		return degree;
	}
	
	public void setDegree(String degree) {
		this.degree=degree;
	}
	
	@Override
	public void displayInfo() {
		super.displayInfo();
		System.out.println("Degree:"+degree);
	}
	@Override
	public char calculateGrade() {
		double marks=getMarks();
		if(marks>=93)return 'A';
		else if(marks>=80) return 'B';
		else if(marks>=65) return 'C';
		else return 'D';
	}

}
