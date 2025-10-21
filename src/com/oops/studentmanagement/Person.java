package com.oops.studentmanagement;

public abstract class Person {
	private String name;
	private int id;
	
	public static final String SCHOOL_NAME = "ABC Institute";
	
	public Person(String name,int id) {
		this.name=name;
		this.id=id;
	}
	public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }
    public abstract void displayInfo();

}
