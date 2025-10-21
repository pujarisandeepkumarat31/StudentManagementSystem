package com.oops.studentmanagement;
import java.util.*;
public class StudentManagementApp {

	public static void main(String[] args) {
		ArrayList<Evaluatable> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. Add Graduate Student");
            System.out.println("3. Display All Students");
            System.out.println("4. Show Total Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter marks: ");
                    double marks = sc.nextDouble();
                    students.add(new Student(name, id, marks));
                    System.out.println("✅ Student added successfully!");
                }
                case 2 -> {
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter marks: ");
                    double marks = sc.nextDouble();
                    System.out.print("Enter degree: ");
                    String degree = sc.next();
                    students.add(new GraduateStudent(name, id, marks, degree));
                    System.out.println("✅ Graduate student added successfully!");
                }
                case 3 -> {
                    System.out.println("\n=== Student List ===");
                    for (Evaluatable e : students) {
                        if (e instanceof Student s) {
                            s.displayInfo();
                            System.out.println("Grade: " + e.calculateGrade());
                            System.out.println("--------------------------");
                        }
                    }
                }
                case 4 -> System.out.println("Total Students: " + Student.getStudentCount());
                case 5 -> System.out.println("Exiting... Thank you!");
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        sc.close();
	}

}
