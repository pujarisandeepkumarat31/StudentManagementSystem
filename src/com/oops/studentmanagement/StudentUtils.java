package com.oops.studentmanagement;

public final class StudentUtils {
	private StudentUtils() {
		
	}
	public static boolean isValidMarks(double marks) {
		return marks>=0 && marks<=100;
	}

}
